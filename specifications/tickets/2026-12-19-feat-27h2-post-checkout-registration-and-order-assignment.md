---
id: 2026-12-19-27h2
type: feat
area: business
status: open
priority: medium
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [storefront, order-confirmation-presentation]
related: [2026-12-19-yl9t, 2026-12-19-xu2i, 2026-12-19-bt7r]
tags: [storefront, checkout, registration, orders, guest-checkout, customer-account]
---

# Post-Checkout Account Registration with Automatic Order Assignment

## Context / Problem

Guest shoppers often prefer checking out quickly without creating an account up front, only realizing afterward—on the order confirmation page—that they would like an account to track their order or reuse their details next time.

Today, if a guest registers after placing an order, they have to retype their personal details and the order they just placed is not properly linked to their new customer account. We want a smooth **post-checkout registration flow** that lets guest shoppers create an account right after checkout and cleanly assigns the just-placed order to that new account.

## Expected Behavior / Acceptance Criteria

- [ ] **Post-Checkout Registration Prompt:** When an unauthenticated guest completes checkout, the order confirmation page presents a clear, optional "Create an Account" prompt (not shown if already logged in).
- [ ] **Frictionless Pre-Filled Form:** Non-sensitive customer details from the placed order (such as name and email) pre-fill the registration form where available, leaving the shopper to choose and confirm a password (following storefront password hygiene expectations, `2026-12-19-yl9t`).
- [ ] **Proper Order Assignment:** Completing registration links the newly placed guest order cleanly to the new customer account so it immediately appears in their Order History (`2026-12-19-xu2i`) without altering the immutable order snapshot.
- [ ] **Security & Ownership Verification:** Only the active checkout session (or verified order context) can claim the just-placed order—registering with an arbitrary email must never allow hijacking another shopper's historical orders.
- [ ] **Edge-Case & Existing-Account Handling:**
  - If an account with that email already exists, registration fails gracefully with clear guidance (e.g., prompting the user to sign in instead) without leaking sensitive account details or automatically exposing unverified guest orders.
  - Refreshing or revisiting the confirmation page after registering does not duplicate accounts or fail unexpectedly.
- [ ] **Accessible & Multi-Locale UX:** Works seamlessly across supported storefront locales (`en-US`, `de-DE`, `sv-SE`, `ja-JP`) with proper CSRF protection, session hygiene, and accessible error/success feedback.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Review how guest orders, customer links, and order-history lookups currently work in the domain model—note that orders capture snapshot customer info separately from customer account links, so make sure order assignment updates the right relationship cleanly without breaking snapshot independence.
  - Ensure guest checkout captures a real customer email (aligning with `2026-12-19-pazg` and `2026-12-19-xu2i`) so pre-fill and assignment work naturally.
  - Decide whether the customer's checkout shipping/billing address should also be saved to their new profile by default or via an explicit opt-in checkbox (aligning with `2026-12-19-bt7r`).
