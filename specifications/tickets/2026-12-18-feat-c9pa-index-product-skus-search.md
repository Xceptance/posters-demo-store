---
id: 2026-12-18-c9pa
type: feat
area: business
status: open
priority: medium
created: 2026-12-18
openspec_change: ""
specs: []
related: []
tags: [search, lucene, sku, catalog]
---

# Index product SKUs for search lookup

## Context / Problem

Product SKU codes (e.g., `P001-GRIBEA-V1M`) are not included in the Lucene search index, preventing support or backoffice users from looking up products by SKU via the storefront search bar.

## Expected Behavior / Acceptance Criteria

- [ ] Master and variant SKU codes are indexed in Lucene without interfering with full-text relevance.
- [ ] Exact SKU search returns the matching product across locales.
- [ ] Automated tests verify indexing and lookup by SKU.

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Migrated from legacy `BUSINESS_BACKLOG.md` (`BUS-FEAT-7`).
- **Affected Files / Components:** `implementation/src/main/java/com/xceptance/posters/service/LuceneSearchService.java`
- **OpenSpec (optional):** ...
- **Commits / PRs:** ...
