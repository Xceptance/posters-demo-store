---
id: 2026-12-19-pn3b
type: feat
area: business
status: open
priority: medium
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [storefront, shopping-cart]
related: [2026-12-19-ozjq, 2026-12-19-xkj6]
tags: [storefront, shopping-cart, guest-cart, sessions, security, cleanup]
---

# Persistent Guest Cart Across Visits (with Expiry, Stale-Item Cleanup & Account Isolation)

## Context / Problem

Currently, a guest shopper's cart relies strictly on the active server session—if the browser session expires or the shopper closes their browser and returns the next day without logging in, their cart is lost.

We want **persistent guest carts** so an unauthenticated shopper returning within a configurable retention window (**X days**) still sees their previous cart—while **automatically stripping out unavailable (`N/A`) products** and strictly ensuring that **logged-in customer carts can never be accessed without logging in**.

## Expected Behavior / Acceptance Criteria

- [ ] **Guest Cart Retention for X Days:** When a guest adds items to a cart and returns later without logging in (within a configurable retention period of *X* days), their guest cart is restored seamlessly.
- [ ] **Automatic Removal of Unavailable (`N/A`) Products:** On restoration (or access), any cart items whose products/variants were deleted, disabled, lack a valid price in the active site/currency, or are no longer available are automatically cleaned up (with optional polite notice) so the returning cart never breaks or displays invalid items.
- [ ] **Strict Account-Cart Isolation (Login Required):**
  - Any cart belonging to a registered, logged-in customer account **requires active authentication**—returning without logging in never exposes or restores a logged-in customer's account cart.
  - Logging out or switching accounts never leaks the logged-in account cart back into a guest token/browser.
- [ ] **Clean Guest-to-Account Merge on Login:** If a returning guest with items in their guest cart logs into an account, items are merged/transferred cleanly into their account cart and the guest persistence link is cleared/rotated.
- [ ] **Security, Expiry & Cleanup:** Guest cart persistence uses unpredictable, secure identifiers (never guessable numeric/sequential cart IDs), enforces server-side expiration after *X* days, and supports automated cleanup of expired abandoned guest carts.
- [ ] **Verified by Tests:** Automated tests cover returning guest restoration, expiration after *X* days, automatic cleanup of `N/A` items, login merge, and strict isolation preventing unauthenticated access to account carts.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Inspect how carts and HTTP sessions are currently associated and persisted in the database—check how guest carts vs. logged-in customer carts are differentiated today.
  - Think carefully through security boundaries: never trust a raw database cart ID from a client cookie without an unguessable token and explicit guest-only ownership checks; clear any sensitive checkout state (addresses/payment info) if a guest cart expires or crosses security boundaries.
  - Verify how cart count badges in the header, mini-cart, and currency/locale switches interact with a restored guest cart.
