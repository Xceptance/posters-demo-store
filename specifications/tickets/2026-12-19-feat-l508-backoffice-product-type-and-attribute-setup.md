---
id: 2026-12-19-l508
type: feat
area: business
status: open
priority: high
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [backoffice-navigation, backoffice-audit-log]
related: [2026-12-19-bswa, 2026-12-19-nt4v, 2026-12-19-ct40, 2026-12-19-y8wk, 2026-12-19-mf3a]
tags: [backoffice, catalog, product-types, attributes, variations, localization]
---

# Backoffice Product Type & Attribute Setup

## Context / Problem

The `/backoffice/catalog/variations` route is currently a placeholder. To replace ad-hoc extensible attributes with consistent product type templates (`2026-12-19-ct40`), catalog administrators need a backoffice interface to define product types, attribute schemas, variation axes, and localized labels/options.

## Expected Behavior / Acceptance Criteria

- [ ] **Product Type CRUD:** Create, edit, duplicate, and remove product type templates under `/backoffice/catalog/variations`, assigning attribute definitions and grouping/ordering them for the product editor (`2026-12-19-mf3a`).
- [ ] **Attribute Definitions:** Create and manage reusable attribute definitions with stable key, data type (text, long text, number, boolean, single enum, multi-select), required/optional flag, basic validation constraints (min/max, pattern), localizable flag, searchable/filterable flags, and variation-axis eligibility (`2026-12-19-y8wk`).
- [ ] **Localized Labels & Option Values:** Attribute display labels, help text, and enum option display values are edited in the active data-locale context (`2026-12-19-bswa`), with fallback indicators for missing translations.
- [ ] **Usage Visibility:** Shows how many products currently use a given product type or attribute before an admin edits or removes it.
- [ ] **Non-Blocking Changes (Soft References):** Modifying, detaching, or deleting an attribute or product type that is still referenced by existing products does not fail with a hard foreign-key error or silently destroy stored product values (`2026-12-19-nt4v`). Existing orphaned values remain preserved/inspectable, and mismatches (such as products referencing a deleted product type or missing a newly required attribute) appear on the Configuration Review Board.
- [ ] **Audit Logging, CSRF & RBAC:** Requires Catalog module access, enforces CSRF protection, and writes audit log entries for schema mutations.
- [ ] **UI Standards:** Follows `.agents/guides/backoffice-ui-patterns.md`.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** `BackofficeModule.CATALOG_VARIATIONS`, product type/attribute entities and repositories, backoffice controllers/templates under `/backoffice/catalog/variations`.
- **Guidance & Suggestions for the Implementer:**
  - Treat attribute keys and enum option codes as immutable (or explicitly migrated) identifiers so localized labels can change safely without breaking URLs, search filters, or imports.
  - Coordinate searchable/filterable flag changes with search configuration (`2026-12-19-unpl`) so stale references degrade gracefully.
- **Out of Scope:**
  - Editing individual product attribute values (covered in `2026-12-19-mf3a`).
