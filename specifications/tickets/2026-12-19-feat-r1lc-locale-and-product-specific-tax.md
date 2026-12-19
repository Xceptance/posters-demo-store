---
id: 2026-12-19-r1lc
type: feat
area: business
status: open
priority: medium
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [storefront, shopping-cart, checkout-presentation]
related: [2026-12-19-p0e5, 2026-12-19-snc3, 2026-12-19-kjd8, 2026-12-19-tt2t]
tags: [tax, vat, localization, pricing, cart, checkout, orders]
---

# Locale- and Product-Specific Tax Calculation & Presentation

## Context / Problem

Tax calculation today relies on a single flat rate across everything, which doesn't reflect real-world e-commerce across multiple regions and product categories.

In reality, tax depends on **where** the customer is buying (country, region/state, and whether prices are shown tax-exclusive as in the US or tax-inclusive/VAT as in Germany, Sweden, or Japan) as well as **what** is being sold (standard goods vs. reduced-rate categories, exempt items, or shipping costs). As the catalog diversifies across verticals, we need **locale- and product-specific tax rules**.

## Expected Behavior / Acceptance Criteria

- [ ] **Locale / Jurisdiction Tax Rules:** Tax calculation adapts to the active site/locale and shipping/billing jurisdiction (e.g., different rules for US vs. DE vs. SE vs. JP, and regional/state differences where relevant).
- [ ] **Product-Specific Tax Classes:** Products (and shipping, where applicable) can be assigned tax categories/rates (e.g., standard, reduced, zero/exempt) rather than sharing one hardcoded rate across the entire catalog.
- [ ] **Accurate Mixed-Cart & Discount Calculation:** Carts containing items with different tax rates—plus shipping and discounts—calculate line-level and total tax accurately without rounding drift, respecting currency precision (including zero-decimal currencies like JPY).
- [ ] **Locale-Appropriate Display:** Cart, checkout, order confirmation, and order history present tax clearly according to regional expectations (e.g., tax-exclusive addition vs. included VAT breakdown, localized labels rather than a single hardcoded percentage).
- [ ] **Order Snapshot Integrity:** Placed orders permanently store the exact tax rates, tax amounts, and breakdown applied at purchase time so future tax rate updates never alter historical orders.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Review existing tax/site structures in the codebase to understand what is currently modeled vs. hardcoded in cart and checkout calculations.
  - Research how tax-inclusive (VAT in DE/SE/JP) vs. tax-exclusive (US sales tax) storefronts compute and display item prices, shipping tax, and order totals—especially when discounts (`2026-12-19-snc3`) or multi-country pricebooks (`2026-12-19-p0e5`) are involved.
  - Test tricky edge cases: mixed-tax-rate carts, promotional discounts apportioned across items with different tax rates, shipping address changes during checkout, and penny/yen rounding consistency between line items and order totals.
