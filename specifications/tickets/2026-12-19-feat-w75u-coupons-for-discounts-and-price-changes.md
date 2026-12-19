---
id: 2026-12-19-w75u
type: feat
area: business
status: open
priority: medium
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [storefront, shopping-cart, backoffice-layout]
related: [2026-12-19-snc3, 2026-12-19-p0e5, 2026-12-19-ot9k, 2026-12-19-54vk, 2026-12-19-nt4v]
tags: [coupons, promotions, discounts, pricing, cart, checkout, backoffice, storefront]
---

# Coupons to Activate Discounts & Price Changes (One-Time, Time-Limited, Unlimited, Customer-Bound)

## Context / Problem

Shoppers currently have no way to enter coupon codes to unlock special pricing or promotions. While our discount engine (`2026-12-19-snc3`) and dynamic pricebooks (`2026-12-19-p0e5`) define *what* benefits can apply, we need a dedicated **coupon capability** to distribute, validate, track, and redeem coupon codes across both the Storefront and Backoffice.

Coupons must be able to activate **either discounts/promotions or pricebook/price changes**, and support four core lifecycle modes:
- **a) One-time use**
- **b) Time-limited**
- **c) Unlimited**
- **d) Customer-bound**

## Expected Behavior / Acceptance Criteria

- [ ] **Activates Discounts or Price Changes:** Applying a valid coupon in the cart or checkout triggers its linked promotion/discount rule (`2026-12-19-snc3`) and/or attaches its linked promotional pricebook (`2026-12-19-p0e5`), updating line items, shipping, tax, and totals immediately.
- [ ] **Four Coupon Modes (and Sensible Composition):**
  - **One-time use:** Can be redeemed only once; marked redeemed atomically upon order placement so concurrent checkouts cannot reuse the same single-use code.
  - **Time-limited:** Valid only within a configured start and end date/time window.
  - **Unlimited:** Reusable across orders and shoppers while active (with optional configurable caps if needed).
  - **Customer-bound:** Restricted to specific designated customer(s), rejecting redemption cleanly for other accounts or guests.
  - Modes can combine cleanly where appropriate (e.g., a customer-bound coupon that is also one-time use and time-limited).
- [ ] **Storefront Apply / Remove & Live Re-Evaluation:** Customers can apply and remove coupon codes in the cart/checkout, see clear localized feedback (`en-US`, `de-DE`, `sv-SE`, `ja-JP`) on why a code was accepted or rejected (invalid, expired, already used, not eligible for cart/customer), and have eligibility re-checked automatically if the cart or login state changes before placing the order.
- [ ] **Anti-Abuse & Concurrency Safety:** Protects coupon entry against automated brute-force guessing (rate limiting and unpredictable single-use code generation) and guarantees zero double-redemption under concurrent order submissions.
- [ ] **Order Snapshot & Redemption History:** Placed orders permanently capture applied coupon code(s) and resulting discounts/prices, and coupon redemptions are recorded for audit and reporting.
- [ ] **Backoffice Coupon Management:** Authorized Backoffice staff can create, bulk-generate (for one-time codes), configure validity/binding rules, enable/disable, and view coupon redemption history with proper permissions and audit logging.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Coordinate with the discount engine (`2026-12-19-snc3`) and dynamic pricebooks (`2026-12-19-p0e5`) so coupons act as a clean activation trigger rather than duplicating pricing or discount math.
  - Think through key edge cases:
    - Case-insensitivity & whitespace trimming on user-entered codes.
    - Multi-coupon stacking vs. single-coupon-per-cart policy (aligning with `2026-12-19-snc3` stacking/exclusion rules).
    - What happens when a guest enters a customer-bound coupon and then logs in—or when a one-time coupon is applied in two open browser sessions and both submit checkout simultaneously.
    - Ensuring non-predictable codes for high-value/one-time coupons and localized custom display names (`2026-12-19-ot9k`).
  - **Scope Boundary:** This ticket owns the coupon domain model, validation/redemption rules, and storefront cart/checkout integration; the Backoffice coupon management UI is tracked separately in `2026-12-19-54vk` (using soft references and Review Board checks from `2026-12-19-nt4v`).
