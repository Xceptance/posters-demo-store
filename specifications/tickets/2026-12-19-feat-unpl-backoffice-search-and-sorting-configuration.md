---
id: 2026-12-19-unpl
type: feat
area: business
status: open
priority: medium
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [backoffice-navigation, backoffice-audit-log]
related: [2026-12-19-bswa, 2026-12-19-nt4v, 2026-12-19-fg6a, 2026-12-19-nhgq, 2026-12-19-l508]
tags: [backoffice, search, lucene, sorting, merchandising, localization]
---

# Backoffice Search & Sorting Configuration

## Context / Problem

Storefront search powered by Lucene (`2026-12-19-fg6a`) and configurable product listing page (PLP) sorting (`2026-12-19-nhgq`) need backoffice controls so merchandisers and operators can tune relevance, manage synonyms, control facet/sort options, and monitor or trigger reindexing without code changes.

## Expected Behavior / Acceptance Criteria

- [ ] **Index Status & Reindex Trigger:** Shows Lucene index status per locale (document count, last full/incremental index timestamp, last error if any) and lets authorized admins trigger a full or incremental reindex with live/refreshable status feedback.
- [ ] **Searchable Attributes & Boost Weights:** Configure which product fields and product-type attributes (`2026-12-19-l508`) are searchable, filterable as facets, and how heavily each field is boosted in relevance scoring.
- [ ] **Localized Synonyms & Stop Words:** Manage synonym groups and stop words in the active data-locale context (`2026-12-19-bswa`) with fallback/inheritance clarity.
- [ ] **PLP Sort Options & Defaults:** Enable/disable available sort rules (`2026-12-19-nhgq`), reorder them, edit localized display labels in the active data-locale context, set the global default sort, and define optional per-category default sort overrides.
- [ ] **Soft References & Safe Fallbacks:** References to product attributes, sort rules, and categories use soft references (`2026-12-19-nt4v`). If a referenced attribute or category is removed, search and PLP sorting fall back to default fields/sort order without breaking queries, and the stale config is flagged on the Configuration Review Board.
- [ ] **Audit Logging, CSRF & RBAC:** Enforces module access, CSRF protection, audit logging for config changes and manual reindexes, and `.agents/guides/backoffice-ui-patterns.md`.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** `BackofficeModule` (under Catalog Settings or new Search submodule), Lucene indexing/search services (`2026-12-19-fg6a`), PLP sorting config (`2026-12-19-nhgq`), new backoffice controllers/templates.
- **Guidance & Suggestions for the Implementer:**
  - Make it clear in the UI which changes take effect immediately (for example sort labels) versus which require an index rebuild (for example field boosts or newly searchable attributes).
  - Keep a built-in safety default sort (such as relevance for search, default position/name for PLP) that cannot be left completely empty.
- **Out of Scope:**
  - External search SaaS integrations or LLM-based query rewriting (`2026-12-19-fg6a`).
