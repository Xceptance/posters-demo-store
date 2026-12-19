---
id: 2026-12-19-lxkk
type: feat
area: business
status: open
priority: medium
difficulty: easy
created: 2026-12-19
openspec_change: ""
specs: [storefront, checkout-presentation, checkout-indicator]
related: [2026-12-19-27h2, 2026-12-19-xu2i, 2026-12-19-pazg]
tags: [storefront, checkout, guest-checkout, login, ux]
---

# Checkout Entry Step: Log In Before Ordering or Continue as Guest

## Context / Problem

Currently, clicking Checkout from the cart sends unauthenticated shoppers straight to the shipping address step—never asking whether they already have an account they'd like to sign into, want to register, or prefer to check out as a guest. As a result, returning customers miss saved details/order history, and guest orders fall back to a placeholder email.

Checkout should begin for unauthenticated shoppers by clearly asking whether they want to **log in before ordering** (or create an account) or **proceed as a guest**.

## Expected Behavior / Acceptance Criteria

- [ ] **Checkout Entry Gate (Unauthenticated Only):** When a visitor who is not logged in starts checkout, they are presented with a clear choice: **Log In** (plus optional link/option to register) or **Continue as Guest**.
- [ ] **Automatic Skip for Logged-In Shoppers:** Already authenticated customers bypass the gate automatically and go straight to the first fulfillment/address step.
- [ ] **Seamless Cart & Checkout Continuity on Login:** Signing in at the checkout gate preserves the shopper's active cart items and takes them directly into the next checkout step—not back to the homepage.
- [ ] **Guest Contact Email Capture:** Choosing to continue as a guest captures (and validates) a real guest email address cleanly so downstream confirmation emails (`2026-12-19-pazg`), guest order lookup (`2026-12-19-xu2i`), and post-checkout registration (`2026-12-19-27h2`) work without dummy placeholders.
- [ ] **Clean Navigation & Step Indicator:** The checkout progress indicator, back navigation, and direct-URL access to later checkout steps handle the entry choice consistently (e.g., preventing skipping ahead without a valid guest or logged-in checkout context).
- [ ] **Localized, Responsive & Accessible UX:** Works cleanly across desktop and mobile viewports and all supported locales (`en-US`, `de-DE`, `sv-SE`, `ja-JP`), with proper CSRF protection and accessible form validation.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Look at how the current login flow handles post-login redirects and active session carts, plus how guest order placement currently resolves customer email.
  - Consider how this integrates with two-factor authentication (`2026-12-19-ma0i`) if enabled later: a return-to-checkout redirect should survive a 2FA challenge cleanly too.
  - Decide whether the guest email field sits directly on the guest card of the entry step or at the top of the shipping step—and keep the checkout step indicator intuitive in either case.
