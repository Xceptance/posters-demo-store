---
id: 2026-12-18-sifb
type: feat
area: business
status: open
priority: medium
created: 2026-12-18
openspec_change: ""
specs: []
related: []
tags: [security, account, password-reset, auth]
---

# Customer forgotten-password reset flow

## Context / Problem

Authenticated customers can change their password via `/{locale}/changePassword`, but that flow requires knowing the current password. Customers who forget their password currently have no self-service recovery flow.

## Expected Behavior / Acceptance Criteria

- [ ] Customers can request a password reset from the login page without revealing whether an email exists.
- [ ] Single-use, time-limited reset tokens are generated and validated safely.
- [ ] Setting a new password enforces `PasswordPolicyValidator`, rotates the session ID, and syncs `Customer` / `CustomerProfile` password hashes.
- [ ] Unit, MockMvc, and CSRF tests cover request, valid/expired/reused tokens, and validation errors.

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Follow-up recovery gap from legacy `BUSINESS_BACKLOG.md` (`BUS-FEAT-10`, previously invalidated under the assumption `/changePassword` covered recovery).
- **Affected Files / Components:** `CustomerController`, `CustomerPasswordService`, customer login/reset templates
- **OpenSpec (optional):** Noted as out-of-scope in `customer-password-management`
- **Commits / PRs:** ...
