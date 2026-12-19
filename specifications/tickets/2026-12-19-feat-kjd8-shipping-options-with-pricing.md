---
id: 2026-12-19-kjd8
type: feat
area: business
status: open
priority: medium
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [storefront, shopping-cart, checkout-presentation]
related: [2026-12-19-snc3, 2026-12-19-p0e5, 2026-12-19-ot9k]
tags: [shipping, checkout, cart, pricing, storefront, localization]
---

# Configurable Shipping Options with Individual Pricing

## Context / Problem

Currently, the storefront applies a single flat shipping cost with no ability for shoppers to choose between delivery options (such as Standard, Express, Overnight, or Pickup).

We want to support **multiple shipping options**, each with its own **pricing** (per country/site and currency) and localized display details, so customers can pick the delivery speed/cost that fits their order.

## Expected Behavior / Acceptance Criteria

- [ ] **Multiple Shipping Methods per Site/Country:** Shoppers are presented with the shipping options eligible for their active site/locale/destination, including localized names, descriptions/delivery estimates, and individual prices.
- [ ] **Shipping-Specific Pricing:** Each shipping option carries its own price (respecting site currency and locale formatting) and integrates cleanly with pricing/free-shipping rules (e.g., promotions or order-value rules).
- [ ] **Dynamic Total Recalculation:** Selecting or changing a shipping method updates shipping cost, tax (where applicable), and order total accurately across checkout (and cart estimation if shown).
- [ ] **Validation & Sensible Defaults:** A valid default option is pre-selected or required before placing an order, and switching destination/country re-evaluates eligible shipping methods safely.
- [ ] **Order Snapshot Integrity:** Placed orders permanently record the chosen shipping method name/identifier and charged shipping cost so later changes to shipping rates never alter past orders.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Inspect the existing data model and checkout flow first—some shipping-method building blocks may already exist partially and need wiring, refinement, or UI integration.
  - Think through how shipping selection fits into the multi-step checkout UX (e.g., right after shipping address, or within address/summary steps) and how it behaves when a customer navigates back or edits their cart mid-checkout.
  - Consider interactions with discounts/free-shipping promotions (`2026-12-19-snc3`), country pricebooks (`2026-12-19-p0e5`), and tax rules (`2026-12-19-r1lc`), plus future Backoffice administration of shipping options.
