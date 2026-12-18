---
id: 2026-12-18-5ysa
type: feat
area: business
status: open
priority: low
created: 2026-12-18
openspec_change: ""
specs: []
related: []
tags: [catalog, storefront, ui, images]
---

# Category hero header image

## Context / Problem

Category browsing pages currently lack a configurable hero header image to visually anchor each category.

## Expected Behavior / Acceptance Criteria

- [ ] Categories support an optional hero header image rendered cleanly at the top of the category page.
- [ ] Categories without a hero image fall back gracefully to the existing heading layout.
- [ ] Image includes accessible `alt` text and responsive sizing.

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Migrated from legacy `BUSINESS_BACKLOG.md` (`BUS-FEAT-2`).
- **Affected Files / Components:** `Category`, `CatalogController.java`, category overview template
- **OpenSpec (optional):** ...
- **Commits / PRs:** ...
