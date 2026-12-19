---
id: 2026-12-19-a5vm
type: feat
area: business
status: open
priority: medium
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [storefront, checkout-presentation]
related: [2026-12-19-kjd8, 2026-12-19-r1lc, 2026-12-19-bt7r]
tags: [payments, shipping, localization, countries, checkout, storefront]
---

# Support Country-Specific Payment Options and Shipping Options

## Context / Problem

Right now, the checkout flow assumes a single payment method (credit card) and does not adapt available payment or shipping methods to the customer's country.

In international e-commerce, both **payment options** (e.g., Credit Card, SEPA/Invoice/Klarna in parts of Europe, regional options in Japan) and **shipping options** (domestic carriers/express vs. international delivery) depend heavily on the customer's **shipping/billing country**. We need the storefront to support configurable payment and shipping options **per country**.

## Expected Behavior / Acceptance Criteria

- [ ] **Country-Scoped Shipping Options:** Available shipping methods (and their pricing/eligibility) depend on the selected shipping country; changing the country dynamically updates the offered shipping options.
- [ ] **Country-Scoped Payment Options:** The store supports multiple payment options (extensible beyond credit cards) configured per country; shoppers only see payment methods valid for their country/order context.
- [ ] **Checkout Flow Adaptation:** Checkout renders the appropriate form or instructions for the chosen payment method (e.g., card entry when Credit Card is selected, method-specific details for other options) without breaking multi-step navigation.
- [ ] **Server-Side Enforcement:** Checkout submission validates that both the chosen shipping option and payment option are actually allowed for the order's country, rejecting tampered or stale selections gracefully.
- [ ] **Order Snapshot & Localization:** Placed orders record the chosen payment method and shipping method accurately, and all option names/descriptions/errors are localized across supported languages (`en-US`, `de-DE`, `sv-SE`, `ja-JP`).

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Coordinate with `2026-12-19-kjd8` (shipping options with pricing) so shipping methods and country availability form one cohesive model rather than two separate mechanisms.
  - Design payment methods via a clean, extensible abstraction (for demo/non-card methods, consider how payment states like pending/authorized/paid behave in orders without requiring live external PSP credentials).
  - Think through edge cases: what happens if a user picks a shipping/payment method, navigates back, and changes their country? Also consider future Backoffice configuration of per-country rules.
