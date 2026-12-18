---
id: 2026-12-18-bgvo
type: impr
area: business
status: open
priority: medium
created: 2026-12-18
openspec_change: ""
specs: []
related: [2026-12-18-c211]
tags: [search, ux, empty-state, filters]
---

# Clean up search empty state & hide Filters sidebar on 0 results

## Context / Problem

When a search returns 0 products:
- The heading `"Results for 'X' (0 posters)"` renders redundantly above the `"No products found"` empty state.
- The Filters sidebar is still rendered even though there are no results to filter.

## Expected Behavior / Acceptance Criteria

- [ ] When `products` is empty, the redundant `"Results for 'X' (0 posters)"` heading is hidden (or replaced cleanly).
- [ ] The Filters sidebar is not rendered when there are 0 search results.
- [ ] Empty state renders cleanly centered across desktop and mobile viewports.

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Merged from legacy `BUSINESS_BACKLOG.md` (`BUS-IMPR-11`, `BUS-IMPR-12`).
- **Affected Files / Components:** `implementation/src/main/resources/templates/search/searchResult.html` (lines 12–23, 53–60)
- **OpenSpec (optional):** ...
- **Commits / PRs:** ...
