---
id: 2026-12-18-3pnj
type: feat
area: business
status: open
priority: low
created: 2026-12-18
openspec_change: ""
specs: []
related: [2026-12-18-acv4]
tags: [search, lucene, query-syntax]
---

# Support safe advanced search syntax (phrases, negation)

## Context / Problem

All user search input is currently sanitized via `MultiFieldQueryParser.escape()` before Lucene parsing, which neutralizes query syntax characters (`-`, `"`, `+`, `:`, etc.). As a result, exact phrase matching (`"exact phrase"`) and negation (`-term`) are unavailable to shoppers.

## Expected Behavior / Acceptance Criteria

- [ ] Exact phrase matching (`"exact phrase"`) and term exclusion (`-term`) work safely in storefront search.
- [ ] Malformed syntax or injection attempts fall back gracefully without throwing server errors.
- [ ] Unit/integration tests cover phrases, negation, unbalanced quotes, and special characters.

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Migrated from legacy `BUSINESS_BACKLOG.md` (`BUS-FEAT-5`).
- **Affected Files / Components:** `implementation/src/main/java/com/xceptance/posters/service/LuceneSearchService.java` (line 312)
- **OpenSpec (optional):** ...
- **Commits / PRs:** ...
