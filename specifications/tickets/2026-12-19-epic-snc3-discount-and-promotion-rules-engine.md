---
id: 2026-12-19-snc3
type: epic
area: business
status: open
priority: medium
difficulty: very-hard
created: 2026-12-19
openspec_change: ""
specs: [storefront, shopping-cart, backoffice-layout]
related: [2026-12-19-ot9k, 2026-12-19-54vk, 2026-12-19-nt4v]
tags: [discounts, promotions, coupons, pricing, cart, checkout, backoffice, storefront]
---

# Flexible Discount & Promotion Rules Engine (Storefront & Backoffice)

## Context / Problem

The store currently has no promotion or discount system—every order is priced strictly at catalog unit prices plus standard shipping and tax.

We need a **flexible discount engine** that lets the business define promotional rules for orders and carts—such as **percentage off**, **free shipping**, or a **free item/gift**—alongside rich **eligibility and exclusion rules** specifying when a discount *must not* apply. Because merchandising teams need to manage promotions without code changes, this requires **both storefront evaluation/presentation and Backoffice rule management**.

## Expected Behavior / Acceptance Criteria

- [ ] **Expressive Discount Actions:** Rules can grant benefits such as percentage discounts (on order or qualifying items), fixed-amount discounts, free shipping, or free/bonus items ("free something", e.g., free gift above a threshold or buy-X-get-Y).
- [ ] **Conditions & "Must Not Apply" Exclusion Rules:** Rules support inclusion and explicit exclusion criteria—such as minimum spend/quantity, active date/time windows, included or excluded products/categories, customer/order constraints (e.g., first order, usage caps), and mutual-exclusivity / non-stackable rules.
- [ ] **Predictable Stacking & Priority:** When multiple discounts could apply, deterministic priority/stacking rules resolve conflicts cleanly without negative totals, double-counting, or rounding surprises.
- [ ] **Storefront Cart, Checkout & Order Clarity:** Applied discounts (including free shipping or bonus items) are clearly itemized in the cart, checkout review, order confirmation, and order history—and customers get clear, localized feedback (`en-US`, `de-DE`, `sv-SE`, `ja-JP`) when a promotion/code is ineligible or excluded.
- [ ] **Backoffice Promotion Management:** Authorized Backoffice staff can create, edit, schedule, enable/disable, and review discount rules and their localized customer-facing names/descriptions, with proper permissions, validation, and audit logging.
- [ ] **Order Snapshot Integrity:** Placed orders permanently capture the applied discount lines and totals so later changes or deletions of rules in the Backoffice never alter historical orders.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Start by mapping out the key domain concepts and interactions: *triggers* (automatic cart rules vs. promo codes), *conditions & exclusions* ("must not apply" filters), *actions* (% off, free shipping, free item), and *conflict/stacking resolution*.
  - Pay special attention to financial and inventory edge cases:
    - How discounts interact with **tax calculation** and **currency rounding** across different locales/currencies (e.g., USD/EUR vs. JPY with zero decimals).
    - What happens when a cart is modified mid-checkout (e.g., dropping below a minimum threshold or adding an excluded product) or when a free gift item goes out of stock.
    - Ensuring a customer-facing discount name/label is localized and Backoffice-editable (tying into `2026-12-19-ot9k`).
  - Consider breaking the epic into clean OpenSpec phases—for example: core rule evaluation & domain model, storefront cart/checkout/order integration, and Backoffice authoring UI.
  - **Scope Boundary:** This epic owns the promotion/discount rules engine and storefront cart/checkout/order integration; the Backoffice authoring UI is tracked separately in `2026-12-19-54vk` (using soft references and Review Board checks from `2026-12-19-nt4v`).
