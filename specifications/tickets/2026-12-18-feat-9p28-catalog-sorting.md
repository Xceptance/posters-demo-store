---
id: 2026-12-18-9p28
type: feat
area: business
status: open
priority: medium
created: 2026-12-18
openspec_change: ""
specs: []
related: []
tags: [catalog, search, sorting, storefront]
---

# Catalog sorting

## Context / Problem

Shoppers cannot sort category or search product listings (e.g., by price low-to-high, price high-to-low, name A–Z, or relevance).

## Expected Behavior / Acceptance Criteria

- [ ] Provide a sort control on category and search results pages.
- [ ] Support common sort orders (price ascending/descending, name A–Z, and default/relevance).
- [ ] Selected sort order persists across pagination and filter changes via URL query parameters.

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Migrated from legacy `BUSINESS_BACKLOG.md` (`BUS-FEAT-4`).
- **Affected Files / Components:** `CatalogController.java`, `SearchController.java`, listing templates
- **OpenSpec (optional):** ...
- **Commits / PRs:** ...
