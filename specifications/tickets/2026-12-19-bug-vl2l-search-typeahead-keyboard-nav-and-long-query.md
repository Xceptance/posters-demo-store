---
id: 2026-12-19-vl2l
type: bug
area: business
status: open
priority: medium
difficulty: easy
created: 2026-12-19
openspec_change: ""
specs: [storefront]
related: [2026-12-19-fg6a]
tags: [bug, search, accessibility, keyboard-navigation, ux, storefront]
---

# Search Type-Ahead Lacks Keyboard Navigation & Unbounded Queries Cause Errors/Overflow

## Context / Problem

The storefront header search bar offers live type-ahead suggestions as the user types, but has two UX/reliability bugs:
1. Keyboard users cannot smoothly navigate through the suggestion dropdown using arrow keys (`ArrowDown` / `ArrowUp`), select with `Enter`, or dismiss with `Escape`—making the dropdown frustrating for keyboard and screen-reader users.
2. The search input allows arbitrarily long queries without a reasonable length limit, which can cause server errors or break the search-results heading layout.

## Expected Behavior / Acceptance Criteria

- [ ] **Actual vs. Expected (Keyboard Navigation):**
  - *Actual:* Pressing `ArrowDown`, `ArrowUp`, or `Escape` in the search input does not move highlight/focus through type-ahead suggestions or close the dropdown predictably.
  - *Expected:* Users can open suggestions by typing, move between suggestions with `ArrowDown`/`ArrowUp` (with clear visual highlight and ARIA state), activate a highlighted suggestion with `Enter` (while `Enter` with nothing highlighted submits the normal search), and close the dropdown cleanly with `Escape` or outside click.
- [ ] **Actual vs. Expected (Query Length Bound):**
  - *Actual:* Submitting very long search strings (e.g., 500+ characters) can trigger errors or overflow page headings.
  - *Expected:* Search input and backend search handling enforce a reasonable maximum query length (e.g., 200–500 characters), truncating or validating gracefully without server errors or broken layouts.
- [ ] **Verified by Tests:** Automated UI/integration tests verify keyboard navigation/ARIA behavior and oversized query handling.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Check WAI-ARIA combobox/listbox guidance so keyboard selection, focus management, and screen-reader announcements behave naturally.
  - Test pasting long strings and special characters both in the header search box and directly via URL query parameters.
