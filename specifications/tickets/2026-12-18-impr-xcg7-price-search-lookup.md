---
id: 2026-12-18-xcg7
type: impr
area: business
status: open
priority: low
created: 2026-12-18
openspec_change: ""
specs: []
related: []
tags: [search, lucene, price]
---

# Add price search or price-range lookup

## Context / Problem

Product prices are not included in the Lucene index (only name, short description, and long description are indexed). Searching for a price value (e.g., `$17.00` or `17`) only matches if that number appears in a description.

## Expected Behavior / Acceptance Criteria

- [ ] Decide between indexing numeric prices for query matching or providing a dedicated price-range filter in search results.
- [ ] Searching or filtering by price works reliably in the active site currency.
- [ ] Automated tests cover matching and non-matching price queries.

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Migrated from legacy `BUSINESS_BACKLOG.md` (`BUS-IMPR-10`).
- **Affected Files / Components:** `LuceneSearchService.java`, `SearchController.java`
- **OpenSpec (optional):** ...
- **Commits / PRs:** ...
