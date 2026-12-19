---
id: 2026-12-19-ma0i
type: feat
area: business
status: open
priority: medium
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [storefront]
related: [2026-12-19-yl9t, 2026-12-19-m04g, 2026-12-19-hujh]
tags: [storefront, security, 2fa, mfa, otp, authentication, account]
---

# Storefront Customer Two-Factor Authentication (Mobile OTP & Email Token)

## Context / Problem

Storefront customer accounts currently rely solely on email and password authentication. To strengthen account security against credential reuse and account takeover, we want **two-factor authentication (2FA)** for storefront customers supporting two methods:

1. **Mobile OTP (Authenticator App):** An optional second factor that individual customers can choose to enable in their account area if they want stronger, app-based verification.
2. **Email Token:** A one-time verification token sent to the customer's email address—which the **merchant can enforce by default** across customers (or leave optional via store configuration), ensuring baseline 2FA protection even when a customer has not configured a mobile authenticator.

## Expected Behavior / Acceptance Criteria

- [ ] **Optional Mobile OTP Enrollment (Customer Choice):** Logged-in customers can opt in to Mobile OTP 2FA from their account security area (via QR code and manual secret fallback), verify setup before activation, disable it safely (e.g., requiring current password/verification), and use single-use recovery/backup codes in case of lost devices.
- [ ] **Merchant-Enforceable Default Email Token 2FA:** Store configuration allows the merchant to enforce Email Token 2FA by default (e.g., for all customers who have not opted into Mobile OTP) or make it optional.
- [ ] **Two-Step Login Challenge:** After valid password verification, customers subject to 2FA (via Mobile OTP or Email Token) must complete the 2FA challenge before gaining an authenticated customer session—direct navigation cannot bypass the pending 2FA step.
- [ ] **Token Security & Brute-Force Protection:** Email tokens are short-lived, single-use, and supersede prior codes; OTP/token verification enforces attempt limits, resend cooldowns, and rate limiting, and never logs secrets or tokens in plain text.
- [ ] **Shared Email Foundation (`2026-12-19-hujh`):** Uses the shared storefront email & local dev inbox infrastructure—**if `2026-12-19-hujh` is still open when this ticket is started, it must be implemented as part of this ticket first**.
- [ ] **Demo-Friendly & Production-Ready Email Delivery:** Email token delivery works smoothly in local/demo environments (without requiring external email infrastructure to evaluate, yet without exposing tokens to unauthenticated users in production) while remaining cleanly pluggable for real email providers.
- [ ] **Accessible, Multi-Locale & Backward-Compatible UX:** All enrollment, challenge, error, and recovery views work across supported storefront locales (`en-US`, `de-DE`, `sv-SE`, `ja-JP`), meet accessibility standards, and document clearly how pre-seeded/automated test accounts interact with default-enforced Email 2FA.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Coordinate with password management (`2026-12-19-yl9t`) and password recovery (`2026-12-19-m04g`) so email delivery abstractions, security logging, and My Account navigation feel cohesive.
  - Think carefully through tricky edge cases:
    - What happens if a customer has *both* merchant-enforced Email 2FA and self-enrolled Mobile OTP (priority, fallback, and lost-device recovery)?
    - Ensuring a partial "password passed, awaiting 2FA" session cannot access `/accountOverview`, `/orderOverview`, `/changePassword`, or checkout-as-customer until the second factor succeeds.
    - Respecting cart continuity across the two-step login flow and handling clock skew on standard TOTP codes.
- **Out of Scope:**
  - Backoffice admin/staff user 2FA (covered separately).
