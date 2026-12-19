---
id: 2026-12-19-wq29
type: impr
area: business
status: open
priority: medium
difficulty: easy
created: 2026-12-19
openspec_change: ""
specs: [credit-card-ux, credit-card-validation, storefront]
related: [2026-12-19-bt7r]
tags: [payments, credit-card, ux, validation, checkout, storefront]
---

# Enhance Payment Card Brand Recognition & Strict Card Input Format Restrictions

## Context / Problem

While basic BIN-prefix detection and formatting exist on the checkout credit card form, the card entry experience can still be strengthened and made consistent wherever payment cards are entered (checkout, saved payment methods in the account area, etc.): shoppers benefit from clear visual brand recognition (Amex, Mastercard, Visa, etc.) and strict input restrictions so invalid characters or malformed card/expiry/CVV formats are prevented immediately—both in the browser and on the server.

## Expected Behavior / Acceptance Criteria

- [ ] **Clear Card Brand Recognition:** Entering a card number dynamically identifies major networks (Visa, Mastercard, American Express, and other configured brands) and displays clear visual brand indicators (e.g., brand icon/badge and accepted-card cues), updating screen-reader status politely.
- [ ] **Strict Card Input Restrictions:**
  - Card number input accepts digits only, formats cleanly according to the detected network (e.g., `4-6-5` for Amex, `4-4-4-4` for Visa/Mastercard), and caps length to valid network lengths.
  - Expiry input strictly enforces `MM/YY` numeric formatting and valid date bounds.
  - CVV/security code input accepts digits only and restricts length to match the detected card network (e.g., 4 digits for Amex, 3 for Visa/Mastercard).
- [ ] **Consistent Validation & Edge Cases:** Handles copy/paste (stripping spaces/dashes), browser autofill, unsupported/unknown card prefixes, and server-side validation parity when JavaScript is unavailable or bypassed.
- [ ] **Reusable Across Storefront Card Forms:** Works consistently anywhere a customer enters a card (checkout payment and future saved-card management in the account area).

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Inspect the existing checkout payment form, client-side card helper, and `credit-card-ux` / `credit-card-validation` specs first to see what is already implemented vs. what gaps remain (such as missing brand icons/logos, strict character/CVV filtering, or reuse outside checkout).
  - Keep accessibility in mind: brand recognition should not rely on color or icons alone, and input restrictions should never break paste or password-manager/browser autofill.
