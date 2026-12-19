---
id: 2026-12-19-p0e5
type: epic
area: business
status: open
priority: high
difficulty: very-hard
created: 2026-12-19
openspec_change: ""
specs: [storefront, shopping-cart]
related: [2026-12-19-snc3, 2026-12-19-ot9k, 2026-12-19-pvxb, 2026-12-19-nt4v]
tags: [pricing, pricebooks, promotions, storefront, cart, orders, localization]
---

# Multi-Country, Time-Bounded, Tiered & Dynamic Pricebooks

## Context / Problem

Pricing today is tied to a single flat price table per site without support for overlapping promotional pricebooks, quantity tiers, sale visualizations, or rule-based cart/order pricebook selection.

We want to introduce or refine a **pricebook system** where each country/site has its own pricebooks per SKU and currency, always backed by a guaranteed **default pricebook**, while supporting temporary campaign/sale pricebooks, per-item quantity breaks, storefront sale presentation, and dynamic pricebook assignment on carts and orders.

## Expected Behavior / Acceptance Criteria

- [ ] **Country, SKU & Currency Scope with Default Fallback:** Each country/site maintains its own pricebooks per SKU and currency, with one designated **default pricebook** used whenever an active secondary pricebook does not define a price for a given SKU.
- [ ] **Time-Bounded Campaign / Sale Pricebooks:** Additional pricebooks can be activated for a defined timeframe (e.g., seasonal sales) without duplicating the entire catalog—unlisted SKUs fall back to the default pricebook.
- [ ] **Quantity-Tiered Pricing:** Any pricebook can define quantity thresholds per item (e.g., a lower unit price kicking in at quantity 3 or more).
- [ ] **Dynamic Pricebook Attachment:** The store engine can dynamically attach eligible pricebooks to carts and orders based on runtime criteria (such as customer profile/segment, customer lifetime revenue, applied coupon, cart size/total, or extensible criteria).
- [ ] **Storefront Sale Visualization & Custom Message:** Per pricebook, the storefront can optionally visualize promotional pricing (e.g., regular vs. sale price) and display a localized custom pricebook message.
- [ ] **Order Snapshot Integrity:** Placed orders lock in the resolved prices and applied pricebooks so future pricebook edits or expirations never alter historical orders.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Clarify precedence when multiple pricebooks could apply simultaneously (e.g., priority/stacking rules vs. best-price wins) and how pricebooks interact with the discount engine (`2026-12-19-snc3`).
  - Consider how minimum/starting prices ("from $X") on product tiles, search, and filters reflect active or dynamic pricebooks and currency formatting (including zero-decimal currencies like JPY).
  - Think about future Backoffice authoring needs for managing pricebooks, timeframes, quantity tiers, and localized messages (`2026-12-19-ot9k`).
  - **Scope Boundary:** This epic owns the pricebook data model, resolution engine, and storefront/cart/order integration; the Backoffice authoring UI is tracked separately in `2026-12-19-pvxb` (using soft references and Review Board checks from `2026-12-19-nt4v`).
