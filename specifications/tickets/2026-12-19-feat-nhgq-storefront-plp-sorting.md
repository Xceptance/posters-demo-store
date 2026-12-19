---
id: 2026-12-19-nhgq
type: feat
area: business
status: open
priority: medium
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [storefront]
related: []
tags: [storefront, catalog, search, plp, sorting, ux]
---

# Add Extensible Product Sorting to Storefront Product Listing Pages (PLP)

## Context / Problem

On storefront Product Listing Pages (category/subcategory pages and search results), customers currently have no way to control the order in which products are displayed. When browsing or searching the catalog, shoppers expect to sort results rather than scanning every page in a fixed order.

In addition, sorting should be designed so it is **extensible in the long run**—starting with a core set of sort criteria today while making it straightforward to introduce new sort dimensions later (such as newest arrivals or popularity).

## Expected Behavior / Acceptance Criteria

- [ ] **Initial Sort Options (Always Asc & Desc):**
  - Category / catalog PLPs support sorting by **Name** and **Price**, each available in both **ascending** and **descending** order.
  - Search results also support **Best Match** (relevance) alongside **Name** and **Price**, with ascending and descending support across sort options.
- [ ] **Extensible Sorting Concept:** New sort criteria can be added cleanly in the future without having to rework the listing/UI flow from scratch.
- [ ] **Correct Ordering Across Entire Result Set:** Sorting applies across all matching products *before* pagination is applied—not just reordering items on the visible page.
- [ ] **Works Seamlessly with Filters, Search & Pagination:** Changing the sort order preserves the active query and filters, handles pagination cleanly, and is reflected in the URL so reloads, bookmarks, and browser navigation keep the selected sort.
- [ ] **Consistent, Localized & Accessible UI:** Sort controls and option labels are localized across all supported storefront languages (`en-US`, `de-DE`, `sv-SE`, `ja-JP`), accessible by keyboard/screen reader, and usable on both desktop and mobile viewports.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Explore how category browsing and search results currently render product grids, filters, and pagination so sorting integrates consistently across both.
  - Consider what the sensible default sort order should be for category PLPs vs. search results (e.g., Best Match descending/highest relevance first on search).
  - Think through edge cases: deterministic tie-breaking when products share the same price or name, locale-aware alphabetical ordering (e.g., German, Swedish, and Japanese text), products with multiple variant prices, and invalid/unknown sort parameters in URLs.
