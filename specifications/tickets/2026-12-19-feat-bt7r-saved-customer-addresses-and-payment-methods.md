---
id: 2026-12-19-bt7r
type: feat
area: business
status: open
priority: medium
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [storefront, credit-card-ux, credit-card-validation]
related: []
tags: [storefront, customer-account, addresses, payment-methods, checkout, pci-compliance]
---

# Saved Customer Profile Addresses & Payment Methods (with Deduplication & Limits)

## Context / Problem

Logged-in storefront customers currently have to re-enter their shipping address, billing address, and payment details on every checkout, and cannot manage saved addresses or payment methods in their storefront account area.

We want customers to store and reuse **addresses** and **payment methods** in their profile—both in the account area and during checkout—while ensuring these lists **stay clean and do not pile up indefinitely** with duplicates or unbounded entries over repeated orders.

## Expected Behavior / Acceptance Criteria

- [ ] **Account Area Management:** Logged-in customers can view, add, edit, set defaults for, and delete their saved addresses and saved payment methods in their storefront account area.
- [ ] **Checkout Selection & Save:** During checkout, logged-in customers can select an existing saved shipping/billing address or saved payment method (or enter a new one and optionally save it to their profile) without affecting guest checkout.
- [ ] **No Indefinite Pile-Up (Deduplication & Retention Bounds):** Repeated checkouts with the same address or payment method do not create duplicate entries; sensible per-profile limits and clear reuse/replacement/opt-in rules keep saved lists bounded and tidy.
- [ ] **Security, Privacy & PCI Hygiene:** Customers can only view or modify their own saved entries; stored payment methods follow PCI-safe practices (masked display, never storing or re-displaying CVV, requiring fresh security verification where appropriate).
- [ ] **Order Snapshot Independence:** Editing or deleting a saved address or payment method in a customer's profile never alters previously placed orders.
- [ ] **Localized & Accessible UX:** Labels, validation messages, and controls work across all supported storefront locales (`en-US`, `de-DE`, `sv-SE`, `ja-JP`) and meet accessibility/responsiveness expectations.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Check what customer address and credit card structures already exist in the codebase and Backoffice—some persistence or Backoffice customer-detail functionality may already be present.
  - Think carefully about **how to prevent pile-up**:
    - Normalize and compare entries before saving so identical or whitespace/casing-variant addresses and matching cards reuse/update the existing record instead of inserting duplicates.
    - Decide on explicit per-customer caps (e.g., max saved addresses / max saved cards) and clear UX when a user reaches the limit (or auto-save opt-in vs. auto-pruning least-recently-used non-default entries).
  - Review PCI and security guidelines in `specifications/security/SECURITY_AND_PCI.md` before designing saved-card flows (especially around CVV handling on repeat use and authorization checks on delete/edit endpoints).
