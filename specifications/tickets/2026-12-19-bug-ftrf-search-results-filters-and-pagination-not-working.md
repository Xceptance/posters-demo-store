---
id: 2026-12-19-ftrf
type: bug
area: business
status: open
priority: medium
difficulty: easy
created: 2026-12-19
openspec_change: ""
specs: [storefront]
related: [2026-12-19-nhgq]
tags: [bug, search, filters, pagination, storefront]
---

# Search Results Page Renders Filter Sidebar Without Working Filters or Pagination

## Context / Problem

The storefront search results page displays the filter sidebar alongside matching products, giving shoppers the impression they can refine search results by price, finish, or size—and browse large result sets page by page. In reality, interacting with the filters does not filter search results properly, and search results have no pagination at all.

## Expected Behavior / Acceptance Criteria

- [ ] **Actual vs. Expected:**
  - *Actual:* Filter sidebar controls on the search results page don't filter search matches accurately, and all matches (up to a hard cap) render in a single unpaginated list.
  - *Expected:* Applying price/attribute filters on the search results page narrows the matching search results accurately, updates counts/URL state, and paginates results consistently with category browsing.
- [ ] **Empty-Filter & Zero-Match States:** When filtering search results leaves zero matches, a helpful empty state is shown while keeping the filter controls accessible so the user can adjust or clear filters (instead of trapping them).
- [ ] **Verified by Tests:** Automated tests verify searching + filtering + paginating together and clearing filters.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Compare how category browsing handles the filter sidebar, product grid fragment, and pagination URLs vs. how the search results page currently renders them.
  - Think about what happens to filter facets/price bounds when a search yields zero results vs. many results.
