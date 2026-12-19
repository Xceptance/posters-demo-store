---
id: 2026-12-19-mf3a
type: feat
area: business
status: open
priority: high
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [backoffice-navigation, backoffice-audit-log]
related: [2026-12-19-bswa, 2026-12-19-nt4v, 2026-12-19-y8wk, 2026-12-19-ct40, 2026-12-19-s2ru, 2026-12-19-6au0, 2026-12-19-roj8, 2026-12-19-l508]
tags: [backoffice, catalog, products, variations, bundles, sets, localization]
---

# Backoffice Product Editing

## Context / Problem

The `/backoffice/catalog/products` route is currently a placeholder. Catalog teams need a complete backoffice product list and editor to maintain product copy, structure, attributes, media, visibility, and launch schedules across storefront locales.

## Expected Behavior / Acceptance Criteria

- [ ] **Searchable Product List:** `/backoffice/catalog/products` supports HTMX search (SKU, ID, name), filters (product structure, product type, category, online/offline status, missing localization in active locale), sorting, and pagination.
- [ ] **Product Structure Support:** Supports creating and editing single-SKU products, variation masters and their variants, bundles, and sets (`2026-12-19-y8wk`), including adding/removing variants or bundle/set member SKUs.
- [ ] **Data-Locale Editing:** Product titles, short/long descriptions, localized attribute values, media alt text, and SEO metadata (slug, meta title, meta description) are edited in the active data-locale context (`2026-12-19-bswa`), displaying inherited fallbacks and missing-translation markers.
- [ ] **Product Type Attributes:** Renders input fields dynamically from the product's assigned product type template (`2026-12-19-ct40` / `2026-12-19-l508`) with validation feedback.
- [ ] **Availability & Launch Scheduling:** Editors can toggle online/offline status (globally and optionally per locale) and set scheduled launch / "coming soon" dates (`2026-12-19-s2ru`).
- [ ] **Soft References & Review Board Integration:** Category links, product type assignment, media references, tax class bindings, and bundle/set member SKUs use soft references (`2026-12-19-nt4v`). If a referenced category, attribute, media item, or member SKU is missing, the editor displays a warning and still allows saving; missing prices, missing product types, or broken member links are reported on the Configuration Review Board.
- [ ] **Audit Logging, CSRF & RBAC:** Requires Catalog module access, protects all state changes with CSRF tokens, and records structured audit log entries including actor, SKU/product ID, and locale context.
- [ ] **UI Standards:** Follows `.agents/guides/backoffice-ui-patterns.md`.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** `BackofficeModule.CATALOG_PRODUCTS`, new product controller/service/templates under `/backoffice/catalog/products`, product/SKU entities and repositories.
- **Guidance & Suggestions for the Implementer:**
  - Keep read-only summary links from the product editor to the product's pricing (`2026-12-19-pvxb`) and inventory (`2026-12-19-0v2e`) records so merchandisers can jump straight to them without duplicating full pricing/stock forms here.
  - Validate that deleting or archiving a product does not break historical orders (`2026-12-19-kx5w`) or deadlock promotions/slots referencing its SKU.
- **Out of Scope:**
  - Bulk product import/export and full pricebook/inventory editors (covered in dedicated tickets).
