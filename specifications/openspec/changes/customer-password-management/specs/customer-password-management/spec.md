# Customer Password Management Specification

## Purpose

Defines storefront customer password rules, isolated BCrypt hashing and transactional profile synchronization, login continuity, registration password handling, logged-in password updates, and plain-language multi-locale error guidance for the Posters Demo Store. See [design.md](../../design.md#visual-reference--interactive-prototype) for rendered screenshots and the [Interactive Prototype](../../assets/my-account-mockup.html).

## ADDED Requirements

### Requirement: Configurable Password Policy Properties and Startup Validation

The system SHALL configure storefront password rules via `posters.security.password.*` (defaults: `min-length: 12`, `max-length: 64`, `allow-spaces: true`, `check-common-passwords: true`, `check-personal-info: true`, optional character-class flags `false`, `bcrypt-strength: 10`), validate bounds at startup (`1 <= min-length <= max-length <= 72`, `4 <= bcrypt-strength <= 31`), and isolate storefront hashing in `customerPasswordEncoder`.

#### Scenario: Enforce configured minimum and maximum lengths without truncation
- **WHEN** a customer submits an 11-character password under default `min-length: 12`, or 65 characters under default `max-length: 64`
- **THEN** the system rejects it with a localized, plain-language length error
- **AND** never truncates the password silently

#### Scenario: Enforce optional character-class flags only when enabled
- **WHEN** `require-uppercase`, `require-lowercase`, `require-digit`, or `require-special` is `true`
- **AND** a customer submits a password missing that class
- **THEN** the system rejects it with a localized error for the missing character class

#### Scenario: Fail fast on invalid startup policy bounds
- **WHEN** the application starts with `min-length > max-length`, `max-length > 72`, or `bcrypt-strength` outside `4..31`
- **THEN** startup fails fast with a configuration validation error

#### Scenario: Storefront BCrypt strength does not alter backoffice admin encoder
- **WHEN** `posters.security.password.bcrypt-strength` is overridden (for example to `4` in a load-test profile)
- **THEN** storefront `customerPasswordEncoder` uses strength `4`
- **AND** the default `PasswordEncoder` used for backoffice `AdminUser` authentication remains unchanged

---

### Requirement: International UTF-8 Character and Byte-Length Rules

The system SHALL support printable UTF-8 passwords on registration and password update (including accented Latin characters and Japanese characters) up to `max-length` Unicode code points and a maximum of `72` UTF-8 bytes without silent truncation. Control characters (ASCII `< 0x20`, `0x7F`, and Unicode C1 controls) and leading/trailing whitespace SHALL always be rejected. Any whitespace SHALL be rejected when `allow-spaces` is `false`.

#### Scenario: Accept international passphrase with internal spaces when spaces are allowed
- **WHEN** `allow-spaces` is `true` and a customer submits `"correct horse battery"`, `"grüne bäume straße"`, `"blåbär skog väg"`, or `"青いポスター 2026年"` (within `min-length`..`max-length` and `<= 72` UTF-8 bytes)
- **THEN** the system accepts it without requiring uppercase letters, digits, or symbols

#### Scenario: Reject password exceeding 72 UTF-8 bytes without silent truncation
- **WHEN** a customer submits a multi-byte password within `max-length` characters whose UTF-8 encoding exceeds `72` bytes (such as 25 Japanese characters totaling 75 bytes)
- **THEN** the system rejects it with a localized, plain-language length/format guidance error (without technical jargon)
- **AND** never truncates the password before hashing

#### Scenario: Reject leading or trailing whitespace
- **WHEN** a customer submits `" validpassphrase1"` or `"validpassphrase1 "`
- **THEN** the system rejects it with a localized error stating the password cannot start or end with a space

#### Scenario: Reject spaces when spaces are disallowed
- **WHEN** `posters.security.password.allow-spaces` is `false` and a customer submits `"correct horse battery"`
- **THEN** the system rejects it with a localized error stating spaces are not allowed

#### Scenario: Reject control characters
- **WHEN** a customer submits control characters (such as tab, newline, null byte, or C1 control characters)
- **THEN** the system rejects it with a localized plain-language error stating tabs, line breaks, or invisible characters are not allowed

---

### Requirement: Common Password Denylist

When `posters.security.password.check-common-passwords` is `true`, the system SHALL load `classpath:security/common-passwords.txt` at startup (failing fast if missing or empty), cover common 12+ character passwords, keyboard walks, and repeated patterns, and reject passwords matching the bundled offline list (case-insensitive).

#### Scenario: Reject common password from offline denylist
- **WHEN** a customer submits a common password such as `"password1234"`, `"qwertyuiop12"`, or `"123456789012"` in any casing
- **THEN** the system rejects it with a localized, actionable common-password error

#### Scenario: Bypass common password check when disabled
- **WHEN** `posters.security.password.check-common-passwords` is `false`
- **THEN** the common-password denylist check is skipped

#### Scenario: Fail fast when common password list is missing while enabled
- **WHEN** `posters.security.password.check-common-passwords` is `true` and `classpath:security/common-passwords.txt` cannot be loaded or is empty
- **THEN** application startup fails fast with a clear resource error

---

### Requirement: Personal and Context Information Check

When `posters.security.password.check-personal-info` is `true`, the system SHALL reject passwords containing (case-insensitively) the customer's full email, email local-part (`length >= 4`), first name (`length >= 4`), last name (`length >= 4`), or `"posters"`, returning distinct error messages for personal info (`CONTAINS_PERSONAL_INFO`) versus store name (`CONTAINS_STORE_NAME`). Null or blank personal fields SHALL be ignored safely.

#### Scenario: Reject password containing personal info or store name with distinct messages
- **WHEN** `"Alice Wonder"` (`"alice.wonder@example.com"`) submits `"Alice12345678"`
- **THEN** the system rejects it with a localized personal-info error (`CONTAINS_PERSONAL_INFO`)
- **WHEN** the same customer submits `"myPostersPass99"`
- **THEN** the system rejects it with a localized store-name error (`CONTAINS_STORE_NAME`)

#### Scenario: Do not trigger false positives on short 3-letter names
- **WHEN** `"Art Lee"` (`"art@example.com"`) submits `"start morning walk"`
- **THEN** the personal-info check does NOT reject `"art"` or `"lee"` as substrings (because tokens under 4 characters are excluded, while full email `"art@example.com"` is still checked)

#### Scenario: Bypass personal info check when disabled
- **WHEN** `posters.security.password.check-personal-info` is `false`
- **THEN** the personal-info and store-name checks are skipped

---

### Requirement: Storefront Registration Password Management

`GET/POST /{locale}/register` SHALL require matching `password` and `confirmPassword`, validate against the active policy, normalize email (trim and lowercase) before case-insensitive uniqueness checks, save synced BCrypt hashes transactionally on customer and profile with `lastPasswordChange`, rotate the session ID keeping the cart, and preserve non-password inputs with `passwordErrors` and `invalidFields` on failure.

#### Scenario: Successful registration with valid matching password
- **WHEN** a visitor with items in their cart submits valid details with `email` `"  Alice.New@Example.COM  "`, `password` `"valid passphrase 42"`, and matching `confirmPassword`
- **THEN** the email saves as `"alice.new@example.com"`
- **AND** both customer and profile store the synced BCrypt hash with `lastPasswordChange` set atomically
- **AND** the customer is logged in, the HTTP session ID rotates while preserving the cart, and the response redirects

#### Scenario: Reject registration on mismatch, policy violation, or duplicate email while preserving inputs
- **WHEN** a visitor submits a mismatched `confirmPassword`, a policy-violating `password`, or an email matching an existing account regardless of casing
- **THEN** no customer or profile is created
- **AND** the form displays localized form-scoped error(s) (`passwordErrors`, without duplicating global `${error}`) while keeping `firstName`, `name`, and `email` (never echoing passwords)

#### Scenario: Registration form UX supports password managers, WCAG 2.2 AAA accessibility, and quiet live feedback
- **WHEN** a visitor loads `GET /{locale}/register`
- **THEN** the page renders a localized `<title>`, `novalidate` on the form, `required` + `aria-required="true"` on required fields, and `password` / `confirmPassword` inputs using `autocomplete="new-password"` with paste enabled
- **AND** each password field has a field-specific localized show/hide toggle (`aria-label`, `aria-pressed`, `aria-controls`, `>= 44×44px` target)
- **AND** the visual checklist is linked via `aria-describedby` (without `aria-live` on the visual list), paired with a debounced `visually-hidden` `aria-live="polite"` summary and an explicit note that denylist and personal/store-name checks run on submit

---

### Requirement: Logged-In Customer Password Update

Authenticated customers SHALL update their password via `GET/POST /{locale}/changePassword` (linked below `Dashboard` in the shared My Account sidebar, leaving `/{locale}/accountOverview` uncluttered) with CSRF protection. Reusing the current password SHALL be rejected. Valid updates SHALL atomically sync hashes and `lastPasswordChange`, rotate the session ID keeping login and cart, log the outcome securely, and show `passwordSuccess`.

#### Scenario: Unauthenticated or stale-session request to change password redirects to login
- **WHEN** an unauthenticated visitor, or a session referencing a deleted `customerId`, requests `GET /{locale}/changePassword` or posts to `POST /{locale}/changePassword` with a valid CSRF token
- **THEN** no password changes, any stale `customerId` is cleared from session, and the response redirects to `/{locale}/login`

#### Scenario: Reject password update on incorrect current password, reuse, policy failure, or mismatch
- **WHEN** a logged-in customer submits a wrong `currentPassword`, a `newPassword` equal to `currentPassword`, a policy-violating `newPassword`, or a mismatched `confirmPassword`
- **THEN** the stored hashes and `lastPasswordChange` stay unchanged
- **AND** the customer is redirected to `/{locale}/changePassword` with localized form-scoped `passwordErrors` (without colliding with global `${error}`)
- **AND** a structured security log records the failure outcome with customer ID and no password values

#### Scenario: Successful password update rotates session ID, updates timestamps, and preserves cart
- **WHEN** a logged-in customer with an active cart submits the right `currentPassword`, a different valid `newPassword`, and matching `confirmPassword`
- **THEN** both customer and profile password hashes and `lastPasswordChange` update atomically in a transaction
- **AND** the HTTP session ID rotates while keeping the customer login and cart
- **AND** a structured security log records the successful update with customer ID and no password values
- **AND** the customer can log in with the new password and sees a localized form-scoped `passwordSuccess` banner on `/{locale}/changePassword`

#### Scenario: My Account sidebar links directly below Dashboard to the accessible Change Password page
- **WHEN** an authenticated customer loads `GET /{locale}/accountOverview`
- **THEN** the shared My Account sidebar renders inside `<nav aria-label="...">` with `Change Password` directly below `Dashboard` (above `Orders` and `Logout`), `aria-current="page"` on `Dashboard`, `aria-hidden="true"` on decorative icons, and `Personal Information` / `Order History` uncluttered
- **WHEN** the customer navigates to `GET /{locale}/changePassword`
- **THEN** the page renders a localized `<title>`, the My Account sidebar marks `Change Password` with `aria-current="page"`, and the main column renders the Change Password card with `currentPassword` (`autocomplete="current-password"`), `newPassword` (`autocomplete="new-password"`), and `confirmPassword` (`autocomplete="new-password"`), field-specific localized show/hide toggles (`aria-controls`, `aria-pressed`, `>= 44×44px`), paste enabled, and an honest visual checklist paired with a debounced `visually-hidden` `aria-live="polite"` status summary
- **AND** `POST /{locale}/changePassword` accepts valid CSRF tokens and rejects missing or invalid tokens

---

### Requirement: Backward Compatibility and Login Continuity

The password policy SHALL apply only on storefront registration and password update. Storefront login (`POST /{locale}/login`) SHALL trim and look up email case-insensitively and verify via `CustomerPasswordService.matches` without policy checks. `DataImportService` and backoffice `CustomerService.createCustomer` SHALL normalize emails and sync hashes without storefront policy checks, and legacy accounts lacking a profile SHALL get one on update.

#### Scenario: Seeded customer and mixed-case login emails succeed without policy blocking
- **WHEN** a seeded customer (such as `johndoe@example.com` with `topsecret`) or a customer who registered with `"  Alice.New@Example.COM  "` submits `POST /{locale}/login` as `"Alice.New@Example.COM"`
- **THEN** login succeeds via case-insensitive email lookup and `CustomerPasswordService.matches` without running the registration/update policy

#### Scenario: Legacy customer without profile updates password
- **WHEN** an authenticated customer without a `CustomerProfile` completes a valid password update
- **THEN** a `CustomerProfile` is created with the synced password hash and `lastPasswordChange`

---

### Requirement: Multi-Locale Localization and Interpretable Error Messages

All storefront password labels, live checklist text, submit-check notes, toggle `aria-label`s, confirmation banners, and validation errors SHALL use plain, non-technical language localized across `en-US`/`en-GB`, `de-DE`, `sv-SE`, and `ja-JP`. Current-password labels SHALL consistently read as "Current Password" across all locales, and `MessageFormat` apostrophes (such as `don't`) SHALL render cleanly without doubled quotes.

#### Scenario: Localized plain-language validation error and labels rendered in German and Japanese
- **WHEN** a customer submits an invalid password or views registration, account overview, or the change-password page under `de-DE` or `ja-JP`
- **THEN** all labels, `<title>` elements, toggle `aria-label`s, checklist items, live status summaries, and plain-language errors render in the active locale with no raw message keys, no hex/ASCII/byte jargon, and no doubled apostrophes

---

### Requirement: WCAG 2.2 AAA Accessibility

The registration page (`customer/register.html`), the Change Password page (`customer/changePassword.html`), and the shared My Account sidebar (`customer/fragments/accountSidebar.html`) SHALL conform to WCAG 2.2 AAA across contrast (`>= 7:1` normal text), target size (`>= 44×44 CSS px`), focus appearance (`>= 3px` visible focus outline), accessible authentication (paste + password managers, zero cognitive puzzles), error recovery, quiet screen-reader announcements, landmarks, and reduced motion.

#### Scenario: Enhanced contrast, target sizes, focus appearance, and reduced motion
- **WHEN** an automated audit or keyboard user inspects `register.html`, `changePassword.html`, or `accountSidebar.html`
- **THEN** all text on `#f8f9fa` / `#ffffff` surfaces meets `>= 7:1` contrast (using high-contrast tokens such as `#2c4a6e`, `#495057`, `#842029`, `#58151c`, `#0f5132`, `#0a3622`)
- **AND** all toggle buttons, submit buttons, and sidebar links provide at least `44×44 CSS px` hit targets and `>= 3px` `:focus-visible` outlines
- **AND** `@media (prefers-reduced-motion: reduce)` disables CSS transitions

#### Scenario: Focus moves to error summary and offending fields expose aria-invalid after redirect
- **WHEN** a customer submits invalid input on `POST /{locale}/register` or `POST /{locale}/changePassword` and is redirected back with `passwordErrors` and `invalidFields`
- **THEN** the `passwordErrors` alert (`role="alert"`, `tabindex="-1"`) receives keyboard focus on page load
- **AND** each offending `<input>` exposes `aria-invalid="true"` and references the error summary ID in `aria-describedby`

#### Scenario: Quiet screen-reader checklist updates and distinguishable password toggles
- **WHEN** a screen-reader user types into `newPassword` or `password`, or lists form buttons on `changePassword.html`
- **THEN** the visual checklist does NOT fire per-keystroke live-region chatter, while a debounced `visually-hidden` `aria-live="polite"` region announces compact milestone transitions (such as `"3 of 5 requirements met"` or `"All requirements met"`)
- **AND** each show/hide toggle exposes a distinct, localized `aria-label` naming its field, `aria-pressed`, and `aria-controls="<inputId>"`
