---
id: 2026-12-18-78vf
type: feat
area: business
status: open
priority: medium
created: 2026-12-18
openspec_change: ""
specs: []
related: [2026-12-18-0i6y, 2026-12-18-ljj1, 2026-12-18-vdtf]
tags: [checkout, shipping, backoffice]
---

# Configurable shipping methods (storefront step + backoffice CRUD)

## Context / Problem

Allow administrators to define multiple named shipping options (e.g., Standard, Express, Overnight) with configurable costs and estimated delivery windows, and allow customers to pick a shipping method during checkout.

*Codebase update:* `ShippingMethod`, `SiteShippingMethod`, and XML catalog import already exist. Remaining work covers the storefront checkout selection step, backoffice CRUD management, and wiring selected method/cost into cart and order totals.

## Expected Behavior / Acceptance Criteria

- [ ] Storefront checkout includes a "Select Shipping Method" step (between Shipping Address and Billing/Payment) persisted to session/cart/order.
- [ ] Selected shipping method's cost is reflected in cart and order subtotal/tax/total calculations.
- [ ] Backoffice provides a `Shipping Methods` submodule (under Checkout) with CRUD, enabled/disabled toggle, cost, and estimated delivery days.
- [ ] Method names and descriptions support the existing locale system.
- [ ] Unit, MockMvc, and CSRF tests cover selection, persistence, and backoffice CRUD.

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Migrated from legacy `BUSINESS_BACKLOG.md` (`BUS-FEAT-11`).
- **Affected Files / Components:** `ShippingMethod.java`, `SiteShippingMethod.java`, `CatalogOrder.java`, `CatalogCart.java`, checkout controllers/templates, backoffice module
- **OpenSpec (optional):** ...
- **Commits / PRs:** ...
