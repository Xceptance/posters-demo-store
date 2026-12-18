---
id: 2026-12-18-ljj1
type: feat
area: business
status: open
priority: medium
created: 2026-12-18
openspec_change: ""
specs: []
related: [2026-12-18-78vf, 2026-12-18-vdtf]
tags: [checkout, ux, storefront]
---

# Multi-step checkout flow

## Context / Problem

Provide a clear, guided multi-step checkout indicator and progression across shipping address, shipping method, billing address, payment, and review/place order.

## Expected Behavior / Acceptance Criteria

- [ ] A step progress indicator clearly communicates the current, completed, and upcoming checkout steps.
- [ ] Customers can navigate back to earlier steps without losing entered checkout data.
- [ ] Accessible keyboard navigation and ARIA current-step markers are present.

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Migrated from legacy `BUSINESS_BACKLOG.md` (`BUS-FEAT-3`).
- **Affected Files / Components:** `implementation/src/main/resources/templates/checkout/`, `layout/checkoutLayout.html`
- **OpenSpec (optional):** ...
- **Commits / PRs:** ...
