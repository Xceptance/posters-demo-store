---
id: 2026-12-19-m04g
type: feat
area: business
status: open
priority: medium
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [storefront]
related: [2026-12-19-yl9t, 2026-12-19-hujh]
tags: [storefront, account, security, password-recovery, forgot-password, email]
---

# Storefront Customer Password Recovery (Forgot / Reset Password)

## Context / Problem

Customers who forget their storefront password currently have no self-service way to recover access to their account. Ticket `2026-12-19-yl9t` covers password hygiene at registration and changing a known password when logged in, explicitly leaving "Forgot Password" recovery out of scope.

We need a secure, user-friendly **storefront password recovery flow** so customers can safely reset a forgotten password without exposing accounts to enumeration or takeover risks.

## Expected Behavior / Acceptance Criteria

- [ ] **Recovery Request from Login:** Customers on the storefront login page can follow a "Forgot Password?" link, submit their email address, and receive a neutral confirmation message that never reveals whether the email exists in the system.
- [ ] **Secure, Time-Limited Single-Use Tokens:** Password reset tokens are unpredictable, expire after a short configurable window, can only be used once, and supersede any previously issued active tokens for that account.
- [ ] **Safe Reset Experience & Password Hygiene:** Following a valid reset link lets the customer set and confirm a new password adhering to the storefront's baseline password hygiene expectations (`2026-12-19-yl9t`), while expired, malformed, or already-used links show a clear, safe error with an easy path to request a new link.
- [ ] **Abuse & Session Hygiene:** Requests are protected against flooding/brute-force abuse (rate limiting/throttling), reset links/tokens are never logged in plain text, and completing a reset invalidates/rotates stale session state cleanly.
- [ ] **Shared Email Foundation (`2026-12-19-hujh`):** Uses the shared storefront email & local dev inbox infrastructure—**if `2026-12-19-hujh` is still open when this ticket is started, it must be implemented as part of this ticket first**.
- [ ] **Demo-Friendly & Production-Ready Delivery:** Works cleanly in local/demo environments (without needing real external email delivery to test/demonstrate, yet without leaking reset links to arbitrary storefront users in production) while staying cleanly pluggable for real email/SMTP delivery.
- [ ] **Localized & Accessible UX:** All views, emails/messages, and errors work across supported storefront locales (`en-US`, `de-DE`, `sv-SE`, `ja-JP`) and meet accessibility standards.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Coordinate with `2026-12-19-yl9t` so password validation rules, error presentation, and accessibility patterns stay consistent across registration, password change, and password reset.
  - Think carefully about how email/message delivery should work in a local demo store vs. a real deployment (e.g., an abstract notification/mail port with a safe local dev/test adapter vs. SMTP).
  - Verify security edge cases: case-insensitive/trimmed email matching, user enumeration resistance (response message and timing/behavior), token reuse attempts, token expiry, and CSRF protection on reset forms.
- **Out of Scope:**
  - Backoffice admin/staff password recovery (handled separately).
