---
id: 2026-12-19-pazg
type: feat
area: business
status: open
priority: medium
difficulty: easy
created: 2026-12-19
openspec_change: ""
specs: [storefront, order-confirmation-presentation]
related: [2026-12-19-m04g, 2026-12-19-ma0i, 2026-12-19-hujh]
tags: [storefront, checkout, orders, email, notifications, localization]
---

# Send Order Confirmation by Email

## Context / Problem

When a customer completes checkout today, an order confirmation page is displayed in the browser, but no **order confirmation email** is sent to the customer. Shoppers expect a written receipt/confirmation in their inbox with their order number, purchased items, totals, and delivery details.

## Expected Behavior / Acceptance Criteria

- [ ] **Automatic Confirmation Email on Order Placement:** Placing a valid order triggers an order confirmation email to the customer's email address (covering logged-in customers and guest orders with a valid customer email).
- [ ] **Complete & Accurate Order Receipt:** The email clearly includes the order number, order date, itemized products (name, variant/SKU, quantity, unit price, line total), subtotal, shipping, any discounts, tax, total paid, shipping/billing addresses, and a PCI-safe masked payment summary (never full card numbers or CVV).
- [ ] **Localized Content & Formatting:** Subject, copy, labels, dates, and currency amounts are rendered in the locale used during checkout (`en-US`, `de-DE`, `sv-SE`, `ja-JP`).
- [ ] **Resilient & Non-Blocking Delivery:** Email delivery errors are logged and handled gracefully without breaking checkout completion or rolling back/corrupting a successfully placed order.
- [ ] **Shared Email Foundation (`2026-12-19-hujh`):** Uses the shared storefront email & local dev inbox infrastructure—**if `2026-12-19-hujh` is still open when this ticket is started, it must be implemented as part of this ticket first**.
- [ ] **Demo-Friendly & Production-Ready:** Works smoothly in local/demo environments (without requiring external email infrastructure to run or test) while remaining configurable for real SMTP/email delivery.
- [ ] **Automated Verification:** Tests verify email content accuracy, localization, PCI masking, and graceful behavior when email sending fails.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Notice how guest checkout currently behaves regarding customer email—decide whether guest email capture needs to be addressed or handled gracefully when no real customer email is present.
  - Coordinate with other email-sending features (`2026-12-19-m04g` password recovery, `2026-12-19-ma0i` 2FA email tokens) so the store has one clean, shared email-delivery abstraction and local demo inspection story rather than three separate mechanisms.
  - Consider HTML + plain-text email alternatives, readable layout without external broken asset links, and sending only after the order transaction has committed.
