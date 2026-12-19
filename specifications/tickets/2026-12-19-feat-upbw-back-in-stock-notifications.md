---
id: 2026-12-19-upbw
type: feat
area: business
status: open
priority: medium
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [storefront]
related: [2026-12-19-xkj6, 2026-12-19-pazg, 2026-12-19-hujh]
tags: [storefront, inventory, notifications, email, ux, privacy]
---

# Back-in-Stock Notifications for Out-of-Stock Products & Variants

## Context / Problem

Once inventory availability is enforced (`2026-12-19-xkj6`), shoppers landing on an out-of-stock product or variant currently hit a dead end with no way to be informed when the item returns—leading to lost sales.

We want a **"Notify me when back in stock"** feature on the storefront so interested shoppers can subscribe at the exact variant level and automatically receive a notification when stock is replenished.

## Expected Behavior / Acceptance Criteria

- [ ] **Shared Email Foundation (`2026-12-19-hujh`):** Uses the shared storefront email & local dev inbox infrastructure—**if `2026-12-19-hujh` is still open when this ticket is started, it must be implemented as part of this ticket first**.
- [ ] **Variant-Level Notification Opt-In:** When a selected product/variant is out of stock, the product detail page offers a clean, accessible "Notify me when available" signup (pre-filled for logged-in customers, email input for guests), capturing the active locale (`en-US`, `de-DE`, `sv-SE`, `ja-JP`).
- [ ] **Automatic Restock Notification:** When inventory for that SKU transitions from out-of-stock to available, waiting subscribers receive a localized email with product details and a direct link back to the item.
- [ ] **Single-Shot Notification & Deduplication:** Duplicate requests for the same email and SKU don't create duplicate alerts, and once notified, a subscription is marked fulfilled/completed so subsequent stock updates don't spam the customer (while allowing them to sign up again if it later sells out).
- [ ] **Privacy, Opt-Out & Abuse Protection:**
  - Confirmation feedback never reveals whether an email is already subscribed or registered.
  - Protects signup endpoints against automated spam/flooding (rate limiting, email validation, CSRF protection).
  - Emails include a clear opt-out/unsubscribe option, and logged-in customers can view/cancel their active alerts.
- [ ] **Demo-Friendly & Resilient Delivery:** Integrates cleanly with the store's email delivery setup (working locally in demo environments and resiliently if mail fails) without blocking inventory updates.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Builds directly on inventory management (`2026-12-19-xkj6`) and shares the store's email delivery foundation (`2026-12-19-hujh`).
  - Think through edge cases:
    - What if a restock only adds `1` unit and `20` people are waiting—notify all at once vs. batched/capped, and clearly communicate "limited stock, while supplies last"?
    - What happens if an already-in-stock variant is updated—ensure only out-of-stock-to-in-stock transitions trigger alerts.
    - Consider retention/cleanup for old unfulfilled subscriptions (e.g., if a discontinued item never comes back in stock).
