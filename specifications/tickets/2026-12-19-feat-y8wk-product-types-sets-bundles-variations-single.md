---
id: 2026-12-19-y8wk
type: feat
area: business
status: open
priority: medium
difficulty: very-hard
created: 2026-12-19
openspec_change: ""
specs: [storefront]
related: [2026-12-19-ct40, 2026-12-19-tt2t]
tags: [catalog, product-types, attributes, bundles, sets, variations, storefront, cart, inventory]
---

# Support Distinct Product Structures: Single-SKU, Variations, Bundles, and Sets

## Context / Problem

Right now, the catalog effectively treats products through a single variation-oriented flow. In real e-commerce—especially as the store expands beyond simple posters—merchants sell products in fundamentally different structural ways:

1. **Single-SKU Products:** Simple, standalone items with no selectable variations.
2. **Variation Products:** Master products with configurable options (e.g., size, color, finish) that resolve to specific purchasable SKUs.
3. **Product Bundles:** Pre-packaged combinations sold together as a single purchasable offer (often with a dedicated bundle price) whose components still affect stock/fulfillment.
4. **Product Sets:** Curated groupings displayed together on a product page (such as "Shop the Look" or a gift/room collection) where shoppers can inspect the included items, choose options if applicable, and add individual items or the full set to their cart.

This goes **hand in hand with the product-type attribute concept (`2026-12-19-ct40`)**: product structure and attribute templates work together to determine which attributes are descriptive vs. variant-defining, how items are validated, and how heterogeneous items (even from different product verticals) combine into bundles and sets.

## Expected Behavior / Acceptance Criteria

- [ ] **Unified Product Structure & Attribute Alignment:** Single-SKU products, variation products, bundles, and sets integrate cleanly with product-type attribute templates (`2026-12-19-ct40`) so each type has clear rules for descriptive vs. variation attributes.
- [ ] **Single-SKU Experience:** Standalone products display their attributes cleanly and add to cart directly without awkward empty variation selectors.
- [ ] **Variation Experience:** Master/variant products allow selecting valid option combinations driven by their attribute template, show accurate variant pricing/availability, and prevent purchasing invalid combinations.
- [ ] **Bundle Experience:** Bundles display what is included (even when components come from different product types), are purchased as a unified bundle item with bundle pricing, and reflect component availability/inventory cleanly.
- [ ] **Set Experience:** Sets showcase their constituent products on one page—allowing shoppers to pick per-item options where a member is a variation product—and add the set or individual items to the cart cleanly.
- [ ] **Cart, Checkout & Order Snapshots:** Cart calculations, order confirmation, and order history accurately represent each product type (including bundle/set details where relevant) even if the catalog changes later.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Design this alongside `2026-12-19-ct40` (product-type attribute templates): clarify how an attribute template interacts with a structural product kind (e.g., a bundle or set may have its own descriptive attributes while its members carry their own templates and variation axes).
  - Think carefully through the key e-commerce edge cases for **bundles** and **sets**:
    - How is a bundle priced (fixed bundle price vs. calculated sum) and taxed?
    - What happens when a component inside a bundle or set goes out of stock, or when a set includes variation products where the shopper must choose a size/color per item?
    - In the cart and order snapshot, is a bundle one line item (listing its components) while a set adds individual component line items—or something else?
    - Can a bundle or set contain another bundle/set, or should nesting be explicitly disallowed to avoid cycles?
  - Consider how search, category tiles ("from $X" pricing), and product detail pages should present each type cleanly.
