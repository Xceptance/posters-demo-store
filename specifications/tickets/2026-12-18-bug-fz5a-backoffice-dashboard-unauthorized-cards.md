---
id: 2026-12-18-fz5a
type: bug
area: business
status: open
priority: high
created: 2026-12-18
openspec_change: ""
specs: []
related: [2026-12-18-0i6y]
tags: [backoffice, security, rbac, dashboard]
---

# Hide unauthorized module cards on Backoffice dashboard

## Context / Problem

Users logged in with restricted roles (e.g., Customer Admin or Catalog User) see all four module cards (Security, Catalog, Customers, Orders) in the welcome dashboard on landing at `/backoffice/`, even though they only have permission for a subset.

## Expected Behavior / Acceptance Criteria

- [ ] The dashboard only renders module cards the authenticated admin user has permission to access.
- [ ] Users with restricted roles (e.g., Customer Admin, Catalog User) cannot see unauthorized module cards.
- [ ] Users with full admin access still see all module cards.
- [ ] Add MockMvc tests verifying rendered dashboard cards per role.

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Migrated from legacy `BUSINESS_BACKLOG.md` (`BUS-BUG-26`).
- **Affected Files / Components:** `implementation/src/main/resources/templates/backoffice/dashboard.html` (lines 22–65)
- **OpenSpec (optional):** ...
- **Commits / PRs:** ...
