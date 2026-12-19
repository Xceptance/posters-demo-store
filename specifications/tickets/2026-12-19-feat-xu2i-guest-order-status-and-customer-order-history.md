---
id: 2026-12-19-xu2i
type: feat
area: business
status: open
priority: medium
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [storefront, order-history-presentation]
related: [2026-12-19-pazg]
tags: [storefront, orders, order-status, order-history, guest-checkout, security, customer-account]
---

# Guest Order Status Lookup & Enhanced Registered Customer Order History

## Context / Problem

Storefront customers currently have very limited visibility into their orders after checkout:
- **Guest shoppers** have no way to check the status or details of an order once they leave the confirmation page.
- **Registered customers** only see a basic, unpaginated list of past orders without order status/lifecycle visibility, dedicated order detail pages, or consistent account-area navigation.

We want both a secure **guest order status check** in the storefront and a complete, well-structured **order history & order detail experience** for logged-in customers.

## Expected Behavior / Acceptance Criteria

- [ ] **Guest Order Status Lookup:** Unauthenticated/guest shoppers can navigate to an Order Status lookup page (e.g., from storefront navigation/footer or confirmation email) and view an order's current status and summary by providing matching verification details (such as order number plus email address and/or billing/shipping postal code).
- [ ] **Guest Privacy & Anti-Enumeration Protection:** Guest lookup never exposes sensitive data or reveals whether an order number exists when verification fails (using generic mismatch messages, rate limiting/throttling, and PCI-safe masked payment summaries).
- [ ] **Registered Customer Order History:** Logged-in customers get a cohesive My Account order history view with pagination (and helpful filtering/sorting where appropriate), showing order number, date, current status, item count, and total—and linking cleanly into individual order details.
- [ ] **Order Detail & Status Visibility:** Both registered order details and verified guest order status views clearly display current order status/timeline, line items, pricing breakdown (subtotal, shipping, discounts, tax, total), shipping/billing summary, and masked payment info.
- [ ] **Guest Checkout Email Readiness:** Guest checkout captures (or validates) a real customer email rather than relying on a dummy placeholder so guest order lookup and order confirmation emails (`2026-12-19-pazg`) work together cleanly.
- [ ] **Accessible & Multi-Locale UX:** All labels, status names, date/currency formats, and errors work across supported storefront locales (`en-US`, `de-DE`, `sv-SE`, `ja-JP`) and meet responsive/accessibility expectations.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Explore existing order entities and order-history views first—some order status/history building blocks exist in the domain model and Backoffice even though the storefront doesn't surface them yet.
  - Consider security carefully on the guest lookup flow: require at least two matching pieces of information (e.g., order number + email, optionally postal code), enforce rate limiting against brute-force guessing, and verify logged-in customers can never view another customer's order by ID/number.
  - Think about what happens if a guest places an order and later creates an account with the same email (whether historical orders appear automatically or stay separated by design—document the choice clearly).
