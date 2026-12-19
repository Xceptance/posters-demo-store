---
id: 2026-12-19-m7s0
type: feat
area: business
status: open
priority: low
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [backoffice-navigation, backoffice-audit-log]
related: [2026-12-19-bswa, 2026-12-19-nt4v, 2026-12-19-fshd, 2026-12-19-9vzk, 2026-12-19-mf3a]
tags: [backoffice, recommendations, merchandising, personalization, localization]
---

# Backoffice Product Recommendations Configuration

## Context / Problem

Contextual product recommendations (`2026-12-19-fshd`) and the optional AI shopping assistant (`2026-12-19-9vzk`) need backoffice controls so merchandisers can decide which recommendation blocks appear where, pick strategies, curate pins, exclude unwanted products, and localize section headings.

## Expected Behavior / Acceptance Criteria

- [ ] **Placement Management:** Configure recommendation placements across storefront contexts (homepage, PDP, cart, empty search results, category page) with enable/disable toggle, maximum item count, and display order.
- [ ] **Strategy & Curation Controls:** Select and prioritize recommendation strategies per placement (for example related products, cross-sell, upsell, popular/fallback, manually curated pins) and add/remove pinned product SKUs or target categories.
- [ ] **Exclusion Rules:** Configure global or per-placement exclusions (for example hide out-of-stock products, exclude specific categories/SKUs, avoid duplicating items already in the cart).
- [ ] **Data-Locale Headings & Labels:** Edit recommendation widget headings and optional explanatory copy in the active data-locale context (`2026-12-19-bswa`) with fallback to default locale text.
- [ ] **Soft References & Safe Fallbacks:** Pinned products, source products, and categories use soft references (`2026-12-19-nt4v`). If a pinned product is deleted, offline, or unpriced for the shopper's locale, it is skipped at runtime and backfilled by the fallback strategy (or hidden cleanly if empty). Broken pins are surfaced on the Configuration Review Board.
- [ ] **Optional AI Assistant Toggle:** If `2026-12-19-9vzk` is enabled, provide basic backoffice controls to toggle the AI recommender on/off per locale and adjust safe storefront display parameters (never exposing raw API keys).
- [ ] **Audit Logging, CSRF & RBAC:** Enforces module access, CSRF protection, audit logging for mutations, and `.agents/guides/backoffice-ui-patterns.md`.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** `BackofficeModule` (under Marketing or Catalog), recommendation configuration entities/services from `2026-12-19-fshd`, backoffice controllers/templates.
- **Guidance & Suggestions for the Implementer:**
  - Include a lightweight preview action where editors pick a sample product/category and locale to inspect which items the configured rules currently return.
- **Out of Scope:**
  - External ML training pipelines or storing third-party LLM provider credentials in plain editable fields.
