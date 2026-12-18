---
id: 2026-12-18-acv4
type: bug
area: business
status: open
priority: high
created: 2026-12-18
openspec_change: ""
specs: []
related: [2026-12-18-3pnj]
tags: [search, lucene, i18n, analyzer]
---

# Fix Lucene analyzer, tokenization & multi-locale query matching

## Context / Problem

Several search defects stem from Lucene analyzer configuration, stop-word filtering, stemming, and query parsing across locales:

- Searching for partial `"grizzly"` or reversed `"bear grizzly"` fails to find `"Grizzly Bear"`, whereas `"grizzly bear"` succeeds.
- Pasting a full product description does not return the matching product (likely `AND` operator combined with stop words/punctuation).
- Prefix search is inconsistent across locales: `"griz"` (US) and `"モルフォ"` (JP) return 0 results while prefix matching works in DE and SE.
- English stemmer over-stems `"catch"` → `"cat"`, causing false positives when searching for `"cat"`.
- Searching for `"Hornisse"` fails in `de-DE` (missing expected product `"Europäische Hornisse"`).
- Searching for `"a"` returns 95 of 124 products due to single-letter stop-word filtering in the English analyzer.

## Expected Behavior / Acceptance Criteria

- [ ] `"grizzly"` and `"bear grizzly"` return `"Grizzly Bear"` in `en-US`.
- [ ] Pasting a full product description returns the corresponding product.
- [ ] Prefix matching works consistently across `en-US`, `de-DE`, `sv-SE`, and `ja-JP` (including `"griz"` and `"モルフォ"`).
- [ ] Searching for `"cat"` does not falsely match `"catch"` (or document/tune stemming behavior intentionally).
- [ ] Searching for `"Hornisse"` in `de-DE` returns `"Europäische Hornisse"`.
- [ ] Single-letter stop-word behavior (e.g., `"a"`) is handled consistently and documented.
- [ ] Automated regression tests cover all six cases above.

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Merged from legacy `BUSINESS_BACKLOG.md` (`BUS-BUG-15`, `BUS-BUG-16`, `BUS-BUG-17`, `BUS-BUG-18`, `BUS-BUG-22`, `BUS-IMPR-15`).
- **Affected Files / Components:** `implementation/src/main/java/com/xceptance/posters/service/LuceneSearchService.java`, `SearchController.java`
- **OpenSpec (optional):** ...
- **Commits / PRs:** ...
