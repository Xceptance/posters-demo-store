---
id: 2026-12-18-070p
type: feat
area: business
status: open
priority: medium
created: 2026-12-18
openspec_change: ""
specs: []
related: [2026-12-18-bc0a]
tags: [i18n, ja-jp, checkout, currency, tax]
---

# Japanese checkout address routing & JPY formatting/tax rules

## Context / Problem

Supporting `ja-JP` customers properly requires Japanese address ordering during checkout (Prefecture → City → Block) and Yen-specific UI formatting (no decimal places) alongside backend tax calculation rules appropriate for JPY.

## Expected Behavior / Acceptance Criteria

- [ ] Checkout address forms support Japanese address order and labels (`Prefecture` → `City` → `Block`) when locale is `ja-JP`.
- [ ] JPY amounts render without fractional decimals across catalog, cart, checkout, and confirmation views.
- [ ] Backend tax calculation handles JPY rounding rules accurately and is covered by unit tests.

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Merged and reclassified from legacy `BUSINESS_BACKLOG.md` (`BUS-TASK-1`, `BUS-TASK-2`).
- **Affected Files / Components:** `PriceFormatter.java`, checkout templates, tax calculation service
- **OpenSpec (optional):** ...
- **Commits / PRs:** ...
