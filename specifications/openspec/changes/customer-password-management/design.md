# Design

## Context

See [proposal.md](proposal.md) for motivation and scope.

Right now:
- `CustomerController` serves `GET/POST /{locale}/register`, `GET/POST /{locale}/login`, `GET /{locale}/accountOverview`, and `POST /{locale}/updateAccount`.
- `Customer.hashPassword` / `Customer.checkPassword` call `org.mindrot.jbcrypt.BCrypt` directly, while `SecurityConfig` exposes a Spring `PasswordEncoder` (`BCryptPasswordEncoder`) used for `AdminUser`.
- `CustomerProfile` holds `password` (copied on creation in `CustomerController`, `DataImportService`, and backoffice `CustomerService`) and `lastPasswordChange`, but nothing updates them afterward. Both `Customer` and `CustomerProfile` use `@Version` optimistic locking.
- `layout/default.html` renders global `${error}` and `${success}` flash alerts at the top of `<main>`.
- `PostersProperties` already binds `posters.*` from `application.yml`.
- An open change (`improve-create-account-ui`) also edits `customer/register.html` (card layout, right-aligned submit button, localized login link).

## Goals / Non-Goals

**Goals:**
- Bind storefront password policy under `posters.security.password.*` in `application.yml` with fail-fast startup validation, keeping the config boundary clean for future DB/backoffice overrides.
- Isolate storefront BCrypt strength from Backoffice `AdminUser` hashing via `@Qualifier("customerPasswordEncoder")`, while routing storefront registration, login verification, and password update through `CustomerPasswordService` (compatible with existing `$2a$` `jBCrypt` hashes).
- Support international UTF-8 passphrases (never harming `de-DE`, `sv-SE`, `ja-JP` conversion) within BCrypt's 72-byte UTF-8 ceiling, with zero silent truncation.
- Prevent login lockouts caused by email case differences (`findByEmailIgnoreCase` / normalized persistence).
- Return structured, plain-language validation failures mapped to form-scoped i18n messages (`passwordErrors` / `passwordSuccess`) without colliding with `layout/default.html` global alerts.
- Keep `register.html` aligned with `improve-create-account-ui`.

**Non-Goals:**
- Changing login UI/rate-limiting/lockout policy, logout, or profile editing (`updateAccount`).
- Adding forgot/reset password, SMTP/email tooling, or backoffice security UI (note: `BUS-FEAT-10` in `BUSINESS_BACKLOG.md` remains a separate recovery gap).
- Adding multi-password history tables or server-side multi-device session revocation registries.
- Moving storefront customer sessions onto Spring Security's `SecurityContext` filter chain (storefront stays on `SessionService` with `HttpServletRequest.changeSessionId()`).

## Decisions

### 1. Property-Driven Config & Startup Validation (`PasswordPolicyProperties`)
Create `@Component @ConfigurationProperties(prefix = "posters.security.password")` (`PasswordPolicyProperties`) in `com.xceptance.posters.config`. Defaults: `minLength=12`, `maxLength=64`, `allowSpaces=true`, `checkCommonPasswords=true`, `checkPersonalInfo=true`, `requireUppercase=false`, `requireLowercase=false`, `requireDigit=false`, `requireSpecial=false`, `bcryptStrength=10`.

Validate bounds fail-fast at startup (`@Validated` / `@PostConstruct`):
- `1 <= minLength <= maxLength <= 72` (never allowing `maxLength` above BCrypt's 72-byte ceiling).
- `4 <= bcryptStrength <= 31` (BCrypt specification range).

Hardcoding constants was rejected because test suites need easy overrides, and building a DB `SecuritySettings` entity was postponed by design. Injecting `PasswordPolicyProperties` keeps a clean seam where a DB-backed provider can later take precedence.

### 2. Isolated Storefront `PasswordEncoder` & Transactional `CustomerPasswordService`
Keep `SecurityConfig.passwordEncoder()` unchanged (default strength `10`) for Backoffice `AdminUser` authentication. Add a separate bean `@Bean("customerPasswordEncoder")` returning `new BCryptPasswordEncoder(policyProperties.getBcryptStrength())` so lowering `bcrypt-strength` in storefront load-test profiles never weakens admin accounts.

Add `CustomerPasswordService` (`encode`, `matches`, `updatePassword`, `createCustomerWithPassword`) injected with `@Qualifier("customerPasswordEncoder")`:
- `@Transactional` write methods atomically update `Customer.password` and `CustomerProfile.password` (protecting against partial writes under `@Version` optimistic locking), set `CustomerProfile.lastPasswordChange = LocalDateTime.now()`, and create a missing `CustomerProfile` if a legacy customer lacks one.
- `Customer.password` is authoritative for `matches(rawPassword, customer.getPassword())`, while `CustomerProfile.password` is kept in sync on every write.
- Callers:
  - `CustomerController` (`register`, `login`, `changePassword`) uses `CustomerPasswordService` (login runs `matches()` only, never `PasswordPolicyValidator`).
  - `DataImportService` and backoffice `CustomerService.createCustomer` normalize email (`trim().toLowerCase(Locale.ROOT)`) and use `CustomerPasswordService` for hashing and `CustomerProfile` sync, **without** running `PasswordPolicyValidator` (seeded `topsecret` data must import and backoffice UI is out of scope).
  - `Customer.checkPassword` remains intact for any legacy unit tests.

### 3. International UTF-8 Policy, 72-Byte Safety & Offline Denylist (`PasswordPolicyValidator`)
`PasswordPolicyValidator` returns an ordered `List<PasswordViolation>` (each with a `ViolationType` enum, message key, and optional format args). `CommonPasswordChecker` loads `classpath:security/common-passwords.txt` once at startup into an unmodifiable lowercase `Set<String>` and fails fast on startup if `checkCommonPasswords` is `true` and the resource is missing or empty. The bundled list MUST include common 12+ character passwords, keyboard walks (e.g., `qwertyuiop12`, `123456789012`, `password1234`), and repeated-character patterns so it remains effective under `min-length: 12`.

Validation checks:
- **Control & whitespace bounds**: Reject Unicode/ASCII control characters (`Character.isISOControl(cp)` — covers `< 0x20`, `0x7F`, and C1 controls) always; reject leading or trailing whitespace (`Character.isWhitespace` at start or end — never silently trim); reject any whitespace (`Character.isWhitespace`) when `!allowSpaces`. Printable UTF-8 letters, digits, symbols, and international characters (`ä/ö/ü/ß`, `å`, Japanese) are **allowed**.
- **Character & UTF-8 byte length**: Enforce `minLength` / `maxLength` against Unicode code-point count (`password.codePointCount(0, password.length())`), **and** enforce `password.getBytes(StandardCharsets.UTF_8).length <= 72` (`UTF8_BYTE_LIMIT_EXCEEDED`) so multi-byte passwords never trigger silent BCrypt 72-byte truncation.
- **Character classes (when enabled)**: Check `requireUppercase` (`Character.isUpperCase`), `requireLowercase` (`Character.isLowerCase`), `requireDigit` (`Character.isDigit`), and `requireSpecial` (`!Character.isLetterOrDigit(cp) && !Character.isWhitespace(cp) && !Character.isISOControl(cp)`).
- **Context check (`checkPersonalInfo`)**: Safely ignore null/blank fields. Split violations into two distinct types for clear customer feedback:
  - `CONTAINS_PERSONAL_INFO`: lowercase substring match against trimmed/lowercased full `email`, email local-part (`length >= 4`), `firstName` (`length >= 4`), or `lastName` (`length >= 4`). Using `>= 4` avoids false-positive rejections on common 3-letter names (`Art`, `Ben`, `May`, `Lee`).
  - `CONTAINS_STORE_NAME`: lowercase substring match against `"posters"`.

Regex-only rules and live HIBP lookups were skipped. Explicit checks give clear per-rule messages, avoid regex backtracking, work offline, and support international shoppers.

### 4. Storefront Endpoints (`CustomerController` & `CustomerRepository`)
Add `findByEmailIgnoreCase(String email)` and `existsByEmailIgnoreCase(String email)` to `CustomerRepository`.
- `POST /{locale}/login`: Trim input `email`, look up via `customerRepository.findByEmailIgnoreCase(trimmedEmail)`, and verify via `customerPasswordService.matches(password, customer.getPassword())`. No policy validation runs on login.
- `POST /{locale}/register`: Normalize `email = email.trim().toLowerCase(Locale.ROOT)`. Check `existsByEmailIgnoreCase(email)`, `password.equals(confirmPassword)` (handling null/blank safely), and `PasswordPolicyValidator`. On any failure (including duplicate email), flash `passwordErrors` (`List<String>`) and `invalidFields` (`Set<String>`, e.g., `"email"`, `"password"`, `"confirmPassword"`), preserve `firstName`, `name`, and `email` (never passwords), and redirect to `/{locale}/register`. On success, delegate transactional persistence to `CustomerPasswordService`, trigger `customerSearchService.indexCustomerAsync(customer.getId())` after persistence, set `customerId` in session, and call `request.changeSessionId()` (preserving `cartId` and `customerId`).
- `POST /{locale}/changePassword`: Redirect to `/{locale}/login` if not logged in or if the session `customerId` no longer exists in DB (clearing stale `customerId` first). Verify `currentPassword` via `CustomerPasswordService.matches`, reject `newPassword.equals(currentPassword)` (`SAME_AS_CURRENT_PASSWORD`), check `newPassword.equals(confirmPassword)`, and validate `newPassword` against `PasswordPolicyValidator`. On failure, flash `passwordErrors` and `invalidFields` (`Set<String>`, e.g., `"currentPassword"`, `"newPassword"`, `"confirmPassword"`), and redirect to `/{locale}/changePassword`. On success, save via `CustomerPasswordService.updatePassword`, call `request.changeSessionId()` to rotate the session without dropping cart or login state, log a structured SLF4J security event (`customerId` + outcome only, never passwords), flash `passwordSuccess`, and redirect to `/{locale}/changePassword`.
- `GET /{locale}/changePassword`: Redirect to `/{locale}/login` if not logged in or if the session `customerId` no longer exists in DB (clearing stale `customerId` first). Expose `customer` and `passwordPolicy` in the model and render `customer/changePassword`.
- `GET /{locale}/register`: Expose `passwordPolicy` in the model so the registration template sets `data-*` attributes from config.
- `GET /{locale}/accountOverview`: Keep its existing `Personal Information` and `Order History` model without adding password fields or `passwordPolicy`.

Using `RedirectAttributes` + PRG (instead of rendering templates directly from POST) matches the rest of `CustomerController` and prevents duplicate POSTs on refresh. Using `passwordErrors` / `passwordSuccess` keeps alerts scoped to the password form without colliding with `layout/default.html`'s global `${error}` / `${success}`.

### 5. UI, WCAG 2.2 AAA Accessibility & Honest Live Policy Checklist
Target **WCAG 2.2 AAA** across `customer/register.html`, `customer/changePassword.html`, and the shared `customer/fragments/accountSidebar.html`:
- **SC 1.4.6 Contrast (Enhanced, `>= 7:1` normal text)**: On `#f8f9fa` and `#ffffff` surfaces, avoid borderline Bootstrap defaults (`#0d6efd`, `#6c757d`, `#dc3545`) and use verified `>= 7:1` tokens: `#2c4a6e` for active sidebar links (~8.6:1 on `#f8f9fa`) and `#ffffff` on `#2c4a6e` primary pills (~9.1:1); `#495057` for muted/helper/checklist text (~7.7:1); `#842029` for error/Logout text on `#f8f9fa` (~9.0:1) and `#58151c` inside `#f8d7da` alert boxes (~9.9:1); `#0f5132` for passed-rule checkmarks/text on `#f8f9fa` (~8.9:1) and `#0a3622` inside `#d1e7dd` alert boxes (~10.3:1).
- **SC 2.5.5 Target Size (`>= 44×44 CSS px`) & SC 2.4.13 Focus Appearance (`>= 3px`)**: Enforce `min-width: 44px; min-height: 44px` on all show/hide toggle buttons, submit buttons, and sidebar links, with `outline: 3px solid #1e3550; outline-offset: 2px;` on `:focus-visible`, and respect `@media (prefers-reduced-motion: reduce)` (SC 2.3.3).
- **Quiet screen-reader updates & error focus (SC 2.4.3 / 3.3.1 / 3.3.2 / 4.1.2)**: Do **not** attach `aria-live="polite"` to the visual checklist container (prevents per-keystroke chatter). Associate the visual checklist with the password input via `aria-describedby`, and update a single debounced (`~400ms`) `visually-hidden` `aria-live="polite"` status region announcing only requirement-count transitions (e.g., *"3 of 5 requirements met"* → *"All password requirements met"*). Render `passwordErrors` (`role="alert"`, `tabindex="-1"`) and move focus to it on page load when present; mark offending inputs via `invalidFields` (`aria-invalid="true"` + alert ID in `aria-describedby`); keep `required` and `aria-required="true"` alongside `novalidate`.
- **Distinguishable toggles & landmarks**: Give every show/hide toggle a field-specific localized `aria-label` (show/hide current, new, or confirm password), `aria-pressed`, and `aria-controls="<inputId>"`. Localize `<title>` on `register.html` and `changePassword.html` (SC 2.4.2).
- `customer/register.html`: Add `novalidate`, `#confirmPassword`, field-specific localized show/hide toggles, `autocomplete="new-password"` + paste enabled (SC 3.3.9), `th:value` retention for `firstName`/`name`/`email`, form-scoped `passwordErrors` (`tabindex="-1"`), `aria-invalid` / `aria-required`, and the vanilla-JS live checklist reading `data-*` rules (code-point length, UTF-8 byte limit via `TextEncoder`, no leading/trailing spaces, space rule, enabled character classes, password match) with an explicit localized note that common-password and personal/store-name checks run on submit. Keep the `card shadow-sm border-0` / `d-flex justify-content-between` layout compatible with `improve-create-account-ui`.
- `customer/fragments/accountSidebar.html` & `customer/accountOverview.html`: Extract the My Account left sidebar into a shared Thymeleaf fragment (`accountSidebar.html`) wrapped in `<nav th:aria-label="#{labelAccountNavigation}">` with `aria-current="page"` on the active item and `aria-hidden="true"` on all decorative Bootstrap icons (`<i class="bi ...">`). Menu items in order: `Dashboard` (`/{locale}/accountOverview`), `Change Password` (`/{locale}/changePassword`, `#nav-change-password`, `bi-shield-lock` icon) directly below `Dashboard`, `Orders` (`/{locale}/orderOverview`), and `Logout` (`/{locale}/logout`). Keep `accountOverview.html`'s main column focused exclusively on the 7/5 `Personal Information` and `Order History` cards.
- `customer/changePassword.html`: Render the same `col-lg-3` sidebar + `col-lg-9` main column layout with a dedicated "Change Your Password" Bootstrap card (`card shadow-sm border-0`, `#change-password-form`, `th:action="@{'/' + ${urlLocale} + '/changePassword'}"`, `method="post"`, `novalidate`). Use standard `form-label` + `input-group` (avoiding Bootstrap 5.3 `form-floating` + `input-group` layout issues) for `#currentPassword` (`autocomplete="current-password"`), `#newPassword` (`autocomplete="new-password"`), and `#confirmNewPassword` (`autocomplete="new-password"`), each with field-specific localized visibility toggles (`>= 44×44px`, `aria-controls`, `aria-pressed`), paste enabled, honest live checklist + debounced `visually-hidden` live summary (with customer context `data-*` metadata), and form-scoped `passwordErrors` (`tabindex="-1"`) / `passwordSuccess` alerts. A dedicated `/changePassword` page linked directly beneath `Dashboard` keeps the Account Overview dashboard uncluttered and matches `orderOverview.html`'s multi-page My Account flow while still requiring zero new dependencies.

#### Visual Reference & Interactive Prototype

- [Interactive HTML Prototype](assets/my-account-mockup.html) (standalone browser-ready prototype supporting all 4 locales, `Dashboard`/`Change Password` navigation, and interactive WCAG 2.2 AAA validation)

![Change Your Password Page](assets/change-password-page.png)

![Change Your Password Validation Errors](assets/change-password-errors.png)

### 6. Localization
Add plain-language, shopper-friendly messages (no ASCII/hex/byte jargon) across all 4 bundles (`messages.properties`, `messages_de_DE.properties`, `messages_sv_SE.properties`, `messages_ja_JP.properties`):
- Standardize current-password label to "Current Password" across all 4 locales (new `changePasswordCurrent` key, avoiding EN/JA mismatch on `changePasswordOld`), and trim trailing whitespace on `registrationPasswordAgain`.
- Add `menuChangePassword` (`"Change Password"`, `"Passwort ändern"`, `"Ändra lösenord"`, `"パスワード変更"`), `labelAccountNavigation`, localized `<title>` keys (`titleChangePassword`, `titleCreateAccount` if missing), `passwordPolicy.*` checklist, note, and debounced live status summary keys (`passwordPolicy.statusSummary`, `passwordPolicy.statusAllMet`), `errorPasswordPolicy.*` keys (covering `TOO_SHORT`, `TOO_LONG`, `UTF8_BYTE_LIMIT`, `CONTROL_CHAR`, `LEADING_OR_TRAILING_SPACE`, `SPACES_NOT_ALLOWED`, `MISSING_UPPERCASE`, `MISSING_LOWERCASE`, `MISSING_DIGIT`, `MISSING_SPECIAL`, `COMMON_PASSWORD`, `CONTAINS_PERSONAL_INFO`, `CONTAINS_STORE_NAME`, `SAME_AS_CURRENT_PASSWORD`), `errorCurrentPasswordIncorrect`, `errorEmailAlreadyInUse`, `successPasswordChanged`, and field-specific localized show/hide toggle `aria-label` keys (e.g., `labelShowCurrentPassword`/`labelHideCurrentPassword`, `labelShowNewPassword`/`labelHideNewPassword`, `labelShowConfirmPassword`/`labelHideConfirmPassword`, `labelShowPassword`/`labelHidePassword`).
- Ensure `MessageFormat` apostrophes (e.g., `errorPasswordMatch` `don''t`) render cleanly when resolved via `MessageSource` or Thymeleaf.

## Risks / Trade-offs

- **Existing tests failing on `/register`** (e.g., `CustomerControllerTest.registerCreatesCustomerProfile` sends `"password123"` with no `confirmPassword`) → Update affected tests to pass compliant passwords and `confirmPassword`, plus add explicit policy-rejection and login-continuity tests.
- **Overlap on `register.html` with `improve-create-account-ui`** → Keep changes inside the card/flex layout expected by that change so merging is painless.
- **BCrypt CPU cost under load tests** (`bcrypt-strength: 10` takes ~60–100ms per hash) → Expose `posters.security.password.bcrypt-strength` on the isolated `customerPasswordEncoder` bean so load-test profiles can dial it down (`4–31`) without weakening backoffice admin hashing.
- **Session rotation scope** → `request.changeSessionId()` prevents session fixation while preserving cart and login state in the active browser session, but because there is no server-side multi-device session registry, independent sessions on other devices are not revoked on password change.
- **Unthrottled `changePassword` & duplicate-email disclosure** → Keeping existing duplicate-email feedback preserves registration UX (now localized), and `changePassword` throttling is deferred alongside login rate-limiting.
- **Account recovery backlog gap** → `BUS-FEAT-10` in `BUSINESS_BACKLOG.md` was invalidated assuming `BUS-FEAT-9` covers recovery, whereas `changePassword` requires knowing `currentPassword`; forgot/reset password remains a separate future capability.
- **WCAG 2.2 AAA scope boundary** → AAA compliance (`>= 7:1` contrast, `>= 44×44px` hit targets, `>= 3px` focus appearance, enhanced authentication, and quiet live feedback) applies to the password management pages (`register.html`, `changePassword.html`) and shared `accountSidebar.html`; pre-existing storefront widgets outside this change (e.g., `text-white-50` on the Order History card) are not modified here.
