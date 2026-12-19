---
id: 2026-12-19-ygrt
type: feat
area: business
status: open
priority: medium
difficulty: easy
created: 2026-12-19
openspec_change: ""
specs: [storefront, order-history-presentation, shopping-cart]
related: [2026-12-19-xu2i, 2026-12-19-xkj6]
tags: [storefront, orders, order-history, shopping-cart, reorder, ux]
---

# Reorder ("Buy Again") from Customer Order History

## Context / Problem

Customers who want to purchase items they ordered previously currently have to search the catalog again and manually re-select each product, size, finish, and quantity.

We want a **"Reorder" / "Buy Again"** action directly in the customer's Order History (and order detail views) so returning shoppers can quickly add past items back into their active cart.

## Expected Behavior / Acceptance Criteria

- [ ] **Reorder Full Order or Individual Items:** Logged-in customers can trigger "Buy Again" / "Reorder" on a past order (adding its items to their active cart) or on individual line items from that order.
- [ ] **Current Catalog & Pricing Resolution:** Reordered items are added at **current** catalog availability and prices in the active locale/currency—never blindly reusing old historical order prices.
- [ ] **Graceful Partial / Unavailable Handling:** If some products or variants from the past order are discontinued, unpriced in the active locale, or out of stock, available items are still added cleanly and the user sees a clear, localized notice explaining which item(s) could not be added (or had quantities adjusted).
- [ ] **Cart Continuity & Clear Feedback:** Reordering adds to (or merges cleanly with) any items already in the cart rather than wiping existing cart items unexpectedly, and redirects or updates UI cleanly with feedback.
- [ ] **Security & Authorization:** Only the authenticated owner of an order can reorder from it, with proper CSRF protection on the action.
- [ ] **Localized & Accessible UX:** Labels, buttons, and notices work across supported storefront locales (`en-US`, `de-DE`, `sv-SE`, `ja-JP`) and meet accessibility expectations.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Notice that historical orders store snapshot SKUs and text independently of live catalog tables—resolve SKUs carefully against the live catalog so discontinued or renamed items fail safely.
  - Decide cleanly how reordering interacts with existing items in the cart (incrementing matching variant quantities up to sensible caps).
  - Coordinates naturally with enhanced order history (`2026-12-19-xu2i`) and inventory checks (`2026-12-19-xkj6`).
