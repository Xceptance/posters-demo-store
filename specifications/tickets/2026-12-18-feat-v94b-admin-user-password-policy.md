---
id: 2026-12-18-v94b
type: feat
area: business
status: open
priority: medium
created: 2026-12-18
openspec_change: ""
specs: []
related: [2026-12-18-0i6y]
tags: [backoffice, security, password-policy]
---

# Enforce password policy on Backoffice AdminUser creation

## Context / Problem

Storefront customer registration and password change now enforce configurable OWASP/NIST-aligned password rules (`posters.security.password.*`), 72-byte UTF-8 safety, offline denylist, and context checks. Backoffice `AdminUser` creation does not yet apply an equivalent password policy.

## Expected Behavior / Acceptance Criteria

- [ ] Backoffice `AdminUser` creation validates passwords against configured password policy rules (reusing existing storefront validator components where appropriate).
- [ ] Clear validation errors are displayed when an admin password violates policy.
- [ ] Existing backoffice admin accounts remain able to log in.
- [ ] Unit and integration tests cover valid and invalid admin passwords (including CSRF protection).

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Follow-up gap from legacy `BUSINESS_BACKLOG.md` (`BUS-FEAT-8`, storefront scope completed).
- **Affected Files / Components:** Backoffice security/admin user controller and templates, `PasswordPolicyProperties`
- **OpenSpec (optional):** Related storefront change `customer-password-management`
- **Commits / PRs:** ...
