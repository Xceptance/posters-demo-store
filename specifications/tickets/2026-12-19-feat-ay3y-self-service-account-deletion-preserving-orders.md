---
id: 2026-12-19-ay3y
type: feat
area: business
status: open
priority: medium
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [storefront]
related: [2026-12-19-yl9t, 2026-12-19-bt7r, 2026-12-19-xu2i]
tags: [storefront, customer-account, account-deletion, gdpr, orders, security]
---

# Self-Service Customer Account Deletion (Preserving Historical Order Data)

## Context / Problem

Logged-in storefront customers currently have no self-service way to close and delete their account.

At the same time, placed orders serve as immutable business, fulfillment, and accounting records. Customers must be able to **delete their account in self-service**, **without deleting or changing any data stored on placed orders**.

## Expected Behavior / Acceptance Criteria

- [ ] **Self-Service Deletion Flow in Account Area:** Logged-in customers can initiate account deletion from their storefront account area after reading a clear explanation of what will be deleted (and that past order records remain retained by the store).
- [ ] **Strong Confirmation & Re-Authentication:** Account deletion requires explicit user confirmation and fresh credential verification (current password, plus 2FA if active on the account) along with CSRF protection so accidental clicks or unattended sessions cannot delete an account.
- [ ] **Order Data Remains Completely Unchanged:** Deleting a customer account never deletes, anonymizes, or alters any fields on existing orders (order numbers, timestamps, line items, prices, totals, shipping/billing addresses, customer snapshot fields, or masked payment info remain intact and viewable in Backoffice / guest order lookup).
- [ ] **Clean Removal of Customer Account & Dependent Profile Data:** The customer account, profile, saved addresses, saved payment methods, active carts, and related personal account artifacts (e.g., saved items, wishlists, alerts, reset tokens) are cleanly removed or detached without database/foreign-key errors.
- [ ] **Post-Deletion Session & Re-Registration Behavior:** Deletion immediately ends and invalidates the customer's session, prevents further logins with the deleted account, displays a clear localized confirmation (`en-US`, `de-DE`, `sv-SE`, `ja-JP`), and ensures registering again later with the same email creates a clean fresh account without errors.
- [ ] **Verified by Tests:** Automated tests verify successful deletion, wrong-password/missing-CSRF rejection, complete preservation of existing order records, and inability to log back in or access account pages afterward.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Review the entity relationships between customers, customer profiles/addresses/cards/carts, and orders (and check how Backoffice customer deletion currently handles orders) so you don't accidentally cascade-delete or break order references.
  - Double-check all downstream features that attach to a customer account (saved items/wishlists `2026-12-19-ozjq`, customer groups `2026-12-19-95k2`, coupons `2026-12-19-w75u`, back-in-stock alerts `2026-12-19-upbw`, recovery/2FA state) so deletion cleans up cleanly regardless of which features exist.
  - Keep security logging clean: log the account deletion event safely without logging passwords or sensitive personal data.
