---
id: 2026-12-19-ozjq
type: feat
area: business
status: open
priority: medium
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [storefront, shopping-cart]
related: [2026-12-19-pn3b]
tags: [storefront, wishlist, saved-items, gifting, cart, customer-account, sharing]
---

# Personal Saved Items & Shareable External Wishlists

## Context / Problem

Shoppers often browse products they aren't ready to buy immediately—or want to share gift ideas with friends and family. Currently, the only place to hold products is the active shopping cart.

We want to distinguish clearly between two complementary capabilities outside the cart:
1. **Saved Items (Personal):** A private list for the customer to bookmark and remember products (and move items back and forth with the cart—e.g., "Save for later").
2. **Wishlists (External / Shareable):** A shareable list meant for *others* ("please buy me this") so friends or family can open a link, see desired items, and purchase gifts without guessing sizes, colors, or finishes.

## Expected Behavior / Acceptance Criteria

- [ ] **Personal Saved Items:**
  - Customers can save products/variants from product pages, listings, or the cart ("Save for later") into their private Saved Items list and move saved items into the cart or remove them cleanly.
  - Saved items stay private to the owner (requiring login or scoped cleanly to the shopper's persistent profile/session).
- [ ] **Shareable External Wishlists:**
  - Logged-in customers can create/manage wishlist(s) (with title/optional note), add/remove specific products/variants, and toggle sharing via an unguessable share link.
  - Recipients opening a valid share link can view the wishlist items and add them to their own cart **without needing to log in** or access the owner's private account details.
  - Supports clean gift-coordination semantics (e.g., marking items as purchased/fulfilled when bought from the wishlist link, or showing desired vs. fulfilled quantities without leaking buyer/owner PII or shipping addresses).
- [ ] **Graceful Handling of Unavailable Items:** Products or variants that become unavailable or unpriced in the active locale are handled clearly without breaking the Saved Items or Wishlist view.
- [ ] **Privacy, Security & Abuse Protection:** Private lists and unshared wishlists are strictly protected from unauthorized access; share links use unpredictable tokens (never sequential IDs) and owners can revoke/regenerate links at any time.
- [ ] **Localized & Accessible UX:** Works across supported storefront locales (`en-US`, `de-DE`, `sv-SE`, `ja-JP`) and meets responsive/accessibility standards.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Keep **Saved Items** (private personal memory) and **Wishlists** (external shareable gifting) clearly distinct in terminology and UX so users immediately understand what is private vs. shareable.
  - Think through gift-purchase edge cases: when someone buys an item via a shared wishlist link, how does the recipient's checkout stay completely separate from the wishlist owner's private address/account—while optionally letting the buyer ship to their own address (or safely indicating fulfillment status)?
  - Consider splitting implementation into two logical OpenSpec phases if helpful: private Saved Items first, then shareable Wishlists.
