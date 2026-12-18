---
id: 2026-12-18-12gb
type: impr
area: business
status: open
priority: medium
created: 2026-12-18
openspec_change: ""
specs: []
related: [2026-12-18-fwxz]
tags: [search, pagination, storefront]
---

# Add pagination to search results

## Context / Problem

The search results page renders all matches up to a hard limit of 100 with no pagination, whereas category browsing pages already support pagination.

## Expected Behavior / Acceptance Criteria

- [ ] Search results paginate consistently with category browsing pages.
- [ ] Page links preserve the active query and filter parameters.
- [ ] The hard limit of 100 results is removed or handled cleanly via pagination.

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Migrated from legacy `BUSINESS_BACKLOG.md` (`BUS-IMPR-9`).
- **Affected Files / Components:** `implementation/src/main/java/com/xceptance/posters/controller/SearchController.java` (lines 71, 92, 111), `templates/search/searchResult.html`
- **OpenSpec (optional):** ...
- **Commits / PRs:** ...
