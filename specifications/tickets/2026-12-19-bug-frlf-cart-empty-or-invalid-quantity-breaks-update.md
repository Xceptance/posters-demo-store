---
id: 2026-12-19-frlf
type: bug
area: business
status: done
priority: high
difficulty: easy
created: 2026-12-19
openspec_change: ""
specs: [shopping-cart, storefront]
related: []
tags: [bug, cart, validation, ux, storefront]
---

# Clearing or Entering Invalid Cart Quantity Breaks Quantity Update

## Context / Problem

On the storefront shopping cart page, editing an item's quantity triggers an immediate update when the field changes. If a shopper clears the quantity input completely (or enters `0`, a negative number, or non-numeric input), the server update fails with a bad request / error instead of handling the invalid or empty value gracefully.

## Expected Behavior / Acceptance Criteria

- [x] **Actual vs. Expected:**
  - *Actual:* Clearing the quantity field or submitting non-positive/non-numeric quantities fails the update and leaves the cart UI in a broken or out-of-sync state.
  - *Expected:* Invalid, empty, zero, or negative quantity inputs never cause a server/UI failure—the cart either validates cleanly with a clear localized message and reverts/preserves the valid quantity, or treats `0` consistently (e.g., removing with confirmation or resetting to minimum `1`), matching sensible upper bounds.
- [x] **Browser & Server Parity:** Both client-side input UX and server-side validation handle empty/invalid/extreme quantities safely without crashes or negative cart totals.
- [x] **Verified by Tests:** Automated tests cover clearing the quantity field, `0`, negative numbers, non-numeric input, and large numbers.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Reproduce on the cart page by adding a product, clearing the quantity input, and clicking outside the field (plus testing `0`, `-1`, and `"abc"` directly against the update endpoint).
  - Decide on the cleanest UX rule for `0` vs. empty/invalid values so accidental clears don't unexpectedly wipe items without warning.
