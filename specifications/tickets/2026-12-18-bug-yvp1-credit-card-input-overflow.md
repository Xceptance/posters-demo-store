---
id: 2026-12-18-yvp1
type: bug
area: business
status: open
priority: low
created: 2026-12-18
openspec_change: ""
specs: []
related: []
tags: [checkout, payment, usability, credit-card]
---

# Prevent credit card number input overflow into adjacent fields

## Context / Problem

During auto-fill or rapid entry (e.g., holding down `1`) in the credit card number field, input can overflow into adjacent fields instead of stopping cleanly at the character limit.

## Expected Behavior / Acceptance Criteria

- [ ] Rapid entry and browser auto-fill stop cleanly at the card number length limit without jumping or overflowing into adjacent inputs.
- [ ] Existing card formatting and CVV `maxlength` handling continue to work across card brands.

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Migrated from legacy `BUSINESS_BACKLOG.md` (`BUS-BUG-21`).
- **Affected Files / Components:** `implementation/src/main/resources/static/js/credit-card.js`, `templates/checkout/payment.html`
- **OpenSpec (optional):** ...
- **Commits / PRs:** ...
