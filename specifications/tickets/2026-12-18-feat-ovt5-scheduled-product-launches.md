---
id: 2026-12-18-ovt5
type: feat
area: business
status: open
priority: medium
created: 2026-12-18
openspec_change: ""
specs: []
related: [2026-12-18-0i6y]
tags: [catalog, backoffice, scheduling, product-launch]
---

# Scheduled product launches

## Context / Problem

Support scheduling a specific date and time for products to go live. Before the launch timestamp, products must not be viewable or purchasable by storefront shoppers, while administrators must be able to configure and preview them.

## Expected Behavior / Acceptance Criteria

- [ ] Product entity/schema persists a nullable `launchDate` timestamp.
- [ ] Unlaunched products are excluded from Lucene search indexes, category listings, and suggestions.
- [ ] Direct storefront URL access to unlaunched product detail pages is restricted/redirected, and backend validation rejects premature cart additions.
- [ ] Backoffice Catalog module adds `launchDate` to product create/edit forms and displays launch status (`Live`, `Scheduled [Date/Time]`, `Draft`) in product tables.
- [ ] Unit and integration tests cover before/at/after launch timestamp behavior.

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Migrated from legacy `BUSINESS_BACKLOG.md` (`BUS-FEAT-12`).
- **Affected Files / Components:** `Product`, `LuceneSearchService`, `CatalogController`, `CartController`, backoffice catalog templates
- **OpenSpec (optional):** ...
- **Commits / PRs:** ...
