---
id: 2026-12-19-pvxb
type: feat
area: business
status: open
priority: high
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [backoffice-navigation, backoffice-audit-log]
related: [2026-12-19-bswa, 2026-12-19-nt4v, 2026-12-19-p0e5, 2026-12-19-r1lc, 2026-12-19-95k2, 2026-12-19-pc8e]
tags: [backoffice, pricing, pricebooks, currencies, localization, catalog]
---

# Backoffice Pricebook Management

## Context / Problem

The `/backoffice/catalog/pricing` route is currently a placeholder. To support multi-country, currency-specific, time-bounded, tiered, and customer-group pricing (`2026-12-19-p0e5`), merchandisers need a backoffice interface to manage pricebooks and inspect effective resolved prices.

## Expected Behavior / Acceptance Criteria

- [ ] **Pricebook CRUD & Hierarchy:** Under `/backoffice/catalog/pricing`, create, edit, activate/deactivate, and delete pricebooks with code/ID, localized display name/description (`2026-12-19-bswa`), currency, optional country/locale scope, validity window (start/end date), priority, and optional parent/fallback pricebook (`2026-12-19-p0e5`). Prevent circular parent inheritance.
- [ ] **Customer Group Targeting:** Bind pricebooks to static or dynamic customer groups (`2026-12-19-95k2`) so eligible shoppers receive targeted pricing.
- [ ] **Price Entry & Tier Editing:** Search SKUs inside a pricebook, add/edit/remove unit prices and quantity/tiered pricing breaks inline (via HTMX), and show whether a SKU inherits its price from a parent pricebook or has an explicit override.
- [ ] **Effective Price Simulator:** Provide a simple lookup tool where staff pick a SKU, locale/currency, optional customer group, and timestamp to see the exact resolved price, which pricebook won, and the fallback chain used.
- [ ] **Soft References & Safe Fallbacks:** References between pricebooks, parent pricebooks, SKUs, locales/currencies, and customer groups use soft references (`2026-12-19-nt4v`). If a customer group references a deleted or inactive pricebook, or a derived pricebook points to a missing parent, resolution falls back cleanly to the active base/default pricebook (never crashing PDP or checkout), and the dangling reference is reported on the Configuration Review Board.
- [ ] **Audit Logging, CSRF & RBAC:** Requires Catalog module access, protects mutations with CSRF tokens, logs pricebook metadata and price changes to the audit log, and follows `.agents/guides/backoffice-ui-patterns.md`.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** `BackofficeModule.CATALOG_PRICING`, pricebook entities/repositories/pricing resolver from `2026-12-19-p0e5`, new controllers/templates under `/backoffice/catalog/pricing`.
- **Guidance & Suggestions for the Implementer:**
  - Make gross vs. net tax basis (`2026-12-19-r1lc`) clearly visible on every pricebook header so editors do not accidentally enter net prices into a tax-inclusive pricebook.
  - Validate that currency decimals match the currency (for example JPY zero decimals vs. USD/EUR two decimals).
- **Out of Scope:**
  - Bulk CSV/JSON pricebook import/export (handled under Catalog Import / Export) and promotional cart discounts (`2026-12-19-54vk`).
