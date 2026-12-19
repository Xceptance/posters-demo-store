---
id: 2026-12-19-roj8
type: feat
area: business
status: open
priority: high
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [backoffice-navigation, backoffice-audit-log]
related: [2026-12-19-bswa, 2026-12-19-nt4v, 2026-12-19-ot9k, 2026-12-19-6au0, 2026-12-19-mf3a]
tags: [backoffice, catalog, categories, localization, seo]
---

# Backoffice Catalog & Category Editing

## Context / Problem

The `/backoffice/catalog/categories` route is currently a placeholder. Merchandisers and catalog editors cannot manage category hierarchies, localized category metadata, storefront visibility, or product assignments from the backoffice.

## Expected Behavior / Acceptance Criteria

- [ ] **Category Tree Management:** Authorized catalog users can browse, create, edit, re-parent, reorder, enable/disable, and delete categories under `/backoffice/catalog/categories`, with safeguards against cyclic parenting (a category cannot become its own descendant).
- [ ] **Data-Locale Editing:** Category display names, descriptions, banner/media references, and SEO fields (URL slug, meta title, meta description) are editable per active data-locale context (`2026-12-19-bswa`), showing inherited defaults and missing translations.
- [ ] **Product Assignments:** Editors can view, add, and remove product assignments for a category (with search/filter and pagination) without leaving the category workflow.
- [ ] **Soft References & Safe Deletion:** Links between categories, parent categories, products, and optional media use soft references (`2026-12-19-nt4v`). Disabling or deleting a category never blocks on or deletes assigned products; orphaned references or missing localized slugs fall back safely and are reported on the Configuration Review Board.
- [ ] **SEO Slug Validation:** Warns or rejects duplicate active slugs within the same locale while leaving draft or inactive categories editable.
- [ ] **Audit Logging & RBAC:** All mutations require Catalog module access, enforce CSRF protection, and write entries to the backoffice audit log with actor, target category, locale context, and change summary.
- [ ] **UI Standards:** Follows `.agents/guides/backoffice-ui-patterns.md` with HTMX inline updates where appropriate.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** `BackofficeModule.CATALOG_CATEGORIES`, new category controller/service/templates under `/backoffice/catalog/categories`, existing category entities/repositories.
- **Guidance & Suggestions for the Implementer:**
  - Coordinate SEO slug format and canonical redirect expectations with `2026-12-19-6au0`.
  - If a category is moved or renamed, trigger or schedule search index refresh once `2026-12-19-unpl` / `2026-12-19-fg6a` is in place.
- **Out of Scope:**
  - Bulk CSV/JSON catalog import/export (handled separately under Catalog Import / Export).
