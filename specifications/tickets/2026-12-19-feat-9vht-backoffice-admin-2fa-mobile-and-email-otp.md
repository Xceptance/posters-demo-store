---
id: 2026-12-19-9vht
type: feat
area: business
status: open
priority: high
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [backoffice-users, backoffice-roles, backoffice-audit-log]
related: [2026-12-19-ma0i, 2026-12-19-hujh, 2026-12-19-o7j8, 2026-12-19-0ef4]
tags: [backoffice, security, 2fa, mfa, otp, totp, email, authentication]
---

# Backoffice Admin Two-Factor Authentication (Mobile OTP & Email OTP)

## Context / Problem

Backoffice administrator accounts currently authenticate with username and password alone. Because these accounts control catalog, pricing, customer data, orders, and API credentials, we need two-factor authentication (2FA) supporting both **mobile authenticator app (TOTP)** and **email one-time password (OTP)**.

## Expected Behavior / Acceptance Criteria

- [ ] **Mobile Authenticator (TOTP) Enrollment:** Logged-in admins can enroll a TOTP app from their own profile/security screen using a QR code plus manual secret fallback, verify a code before activation, rotate/disable with re-verification, and generate single-use backup/recovery codes (stored hashed, shown once).
- [ ] **Email OTP Support:** Admins can verify login using a short-lived, single-use OTP sent to their registered email address via the shared email infrastructure (`2026-12-19-hujh`). **If `2026-12-19-hujh` is still open when this ticket is started, implement it first.**
- [ ] **Configurable Enforcement Policy:** In `Security > Settings`, System Admins can set the backoffice 2FA policy to `optional`, `required for selected roles`, or `mandatory for all admins`, and choose whether Email OTP is allowed as a default/fallback method.
- [ ] **Non-Bypassable Two-Step Login:** After password verification, users requiring 2FA (or users under a mandatory policy who must enroll) enter a restricted pending-2FA state and cannot access any `/backoffice/**` module route until the second factor succeeds (or required enrollment completes).
- [ ] **Brute-Force & Token Protection:** Email OTPs are short-lived, single-use, invalidate prior codes, enforce resend cooldowns, and rate-limit verification attempts. Secrets, OTP codes, and recovery codes are never logged in plain text or exposed in unauthenticated responses.
- [ ] **Admin Reset & Lockout Safeguards:** System Admins can reset another admin's 2FA enrollment with confirmation and audit logging, while preventing accidental removal of the last usable System Admin access path.
- [ ] **Audit Logging, CSRF & UI Standards:** Logs enrollment, disable, recovery-code use, admin resets, policy changes, and failed/locked 2FA attempts to the audit log. Enforces CSRF tokens and follows `.agents/guides/backoffice-ui-patterns.md`.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** `SecurityConfig`, `AdminUser`, `AdminUserPrincipal`, `AdminUserService`, `AdminUserController`, `templates/backoffice/login.html`, `Security > Settings`, shared email service (`2026-12-19-hujh`).
- **Guidance & Suggestions for the Implementer:**
  - Keep backoffice 2FA enrollment state and session handling strictly separate from storefront customer 2FA (`2026-12-19-ma0i`), even though both can share TOTP/OTP helper utilities and email delivery.
  - Document clearly how initial/seeded demo admin accounts behave when 2FA is enabled by default (for example optional out of the box, or using the local dev inbox for Email OTP during local testing).
- **Out of Scope:**
  - Storefront customer 2FA (`2026-12-19-ma0i`) and hardware FIDO2/WebAuthn security keys.
