---
id: 2026-12-18-9135
type: impr
area: business
status: open
priority: medium
created: 2026-12-18
openspec_change: ""
specs: []
related: []
tags: [search, validation, ux, layout]
---

# Enforce search query length limit & truncate heading

## Context / Problem

The header search input has no `maxlength` attribute, allowing excessively long queries (causing layout overflow around ~1,700 characters and HTTP 400 errors around ~7,000 characters). The search results heading also renders the full query text without truncation.

## Expected Behavior / Acceptance Criteria

- [ ] `#header-search-text` enforces a sensible `maxlength` (e.g., 200–500 characters).
- [ ] Long search queries displayed in `#title-search-text` truncate cleanly with ellipsis/wrapping without overflowing the layout.
- [ ] Server-side handling remains safe for direct requests exceeding the UI limit.

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Merged from legacy `BUSINESS_BACKLOG.md` (`BUS-IMPR-16`, `BUS-IMPR-17`).
- **Affected Files / Components:** `implementation/src/main/resources/templates/layout/default.html` (lines 301–302), `implementation/src/main/resources/templates/search/searchResult.html` (line 21)
- **OpenSpec (optional):** ...
- **Commits / PRs:** ...
