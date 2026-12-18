---
id: 2026-12-18-vdtf
type: impr
area: business
status: open
priority: medium
created: 2026-12-18
openspec_change: ""
specs: []
related: [2026-12-18-ljj1, 2026-12-18-78vf]
tags: [checkout, ux, summary]
---

# Persistent order summary column across all checkout steps

## Context / Problem

The cart/order summary panel (subtotal, shipping, tax, total) currently only appears on the Review & Place Order page (`placeOrder.html`), not on Shipping Address, Billing Address, or Payment steps.

## Expected Behavior / Acceptance Criteria

- [ ] Extract a reusable summary fragment (subtotal → shipping → tax → total).
- [ ] Display the persistent right-hand summary column on Shipping Address, Billing Address, Payment, and Review & Place Order steps.
- [ ] Layout degrades cleanly on smaller/mobile viewports without obscuring form inputs.

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Migrated from legacy `BUSINESS_BACKLOG.md` (`BUS-IMPR-18`).
- **Affected Files / Components:** `implementation/src/main/resources/templates/checkout/placeOrder.html` (lines 48–65), `shippingAddress.html`, `billingAddress.html`, `payment.html`
- **OpenSpec (optional):** ...
- **Commits / PRs:** ...
