---
id: 2026-12-18-03wh
type: impr
area: business
status: open
priority: low
created: 2026-12-18
openspec_change: ""
specs: []
related: []
tags: [storefront, ux, startup]
---

# Storefront startup progress indicator

## Context / Problem

While the server is still initializing/importing catalog data on startup, storefront requests lack a clear progress indicator explaining that startup is in progress (unlike `/backoffice/starting`).

## Expected Behavior / Acceptance Criteria

- [ ] Storefront requests during initialization render a friendly startup progress page/indicator and auto-refresh once ready.
- [ ] Normal storefront traffic incurs negligible overhead once startup completes.

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Migrated from legacy `BUSINESS_BACKLOG.md` (`BUS-IMPR-8`).
- **OpenSpec (optional):** ...
- **Commits / PRs:** ...
