---
id: 2026-12-19-uv7s
type: bug
area: business
status: open
priority: medium
difficulty: easy
created: 2026-12-19
openspec_change: ""
specs: [storefront, checkout-presentation, credit-card-ux]
related: [2026-12-19-bt7r]
tags: [bug, checkout, navigation, ux, security, storefront]
---

# Checkout Back-Navigation Loses Entered Address State & Review Page Lacks Edit Paths

## Context / Problem

During the multi-step storefront checkout (Shipping Address → Billing Address → Payment → Review & Place Order), shoppers often go back to check or fix an earlier step:
- Returning to the shipping or billing address step does not pre-fill the previously entered address details stored on the active cart, forcing the customer to retype everything.
- Returning to payment or reviewing the order on the final "Review & Place Order" page provides no clear "Edit" links back to Shipping, Billing, or Payment (and back-navigation around payment details needs careful PCI-safe handling—never exposing raw CVV or unmasked card numbers).

## Expected Behavior / Acceptance Criteria

- [ ] **Actual vs. Expected (Form State Preservation):**
  - *Actual:* Navigating back to Shipping Address or Billing Address during checkout displays blank address fields (apart from logged-in name defaults) even though an address was already submitted.
  - *Expected:* Re-visiting Shipping Address or Billing Address pre-populates the address already stored on the current checkout cart so shoppers can review or adjust it without retyping.
- [ ] **Review Page Edit & Step Navigation:** The Review & Place Order page clearly shows shipping address, billing address, and masked payment method with working "Edit" / Back paths to each earlier step (and step indicator links behave consistently).
- [ ] **PCI-Safe Payment Re-Visit:** Revisiting the Payment step never pre-fills or exposes a previously entered CVV or unmasked full card number, while clearly showing if a masked card is already on file or letting the shopper re-enter payment details cleanly.
- [ ] **Verified by Tests:** Automated tests verify forward/backward navigation across checkout steps, preserved address fields, and PCI-safe card masking on back-navigation.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Walk through the entire checkout flow forward and backward (both via browser Back button and in-page links), and also test editing the cart mid-checkout to verify checkout state stays coherent rather than breaking or resetting silently.
  - Check `specifications/security/SECURITY_AND_PCI.md` and `specs/credit-card-ux` for masking and CVV retention rules.
