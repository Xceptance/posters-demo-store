---
id: 2026-12-19-fg6a
type: impr
area: technical
status: open
priority: medium
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [storefront]
related: []
tags: [storefront, search, lucene, relevance, ux, multi-language]
---

# Natural, Forgiving Storefront Search via Modern Lucene (No LLM Calls)

## Context / Problem

Storefront search currently behaves largely like basic keyword matching: minor typos, partial words, compound words (especially in German/Swedish), multi-word natural queries, or slightly different phrasings often return poor rankings or zero results.

Modern Apache Lucene offers rich IR (information retrieval) capabilities out of the box that can make search feel remarkably smart, forgiving, and natural—almost "AI-like" in user experience—without calling external LLMs or adding paid AI dependencies. We want to investigate what the project's Lucene stack can do and significantly improve search relevance, recall, and UX across all supported languages (`en-US`, `de-DE`, `sv-SE`, `ja-JP`).

## Expected Behavior / Acceptance Criteria

- [ ] **Capability Investigation & Design:** Document what modern Lucene search features are available and worthwhile for this catalog, along with clear relevance goals and trade-offs.
- [ ] **Forgiving & Natural Query Handling:** Users get sensible results despite common typos, partial/prefix inputs, inflection/plural differences, compound words, and multi-term natural phrasing—without introducing false-positive noise on exact matches.
- [ ] **Smarter Relevance Ranking:** Exact and title/core-attribute matches rank naturally above incidental description matches, and multi-word queries reward proximity/coverage meaningfully.
- [ ] **Better Zero-Result Recovery & Suggestions:** Instant suggestions and search results handle near-misses gracefully (e.g., relaxed matching, "did you mean" / spelling suggestions, or synonym expansion where appropriate).
- [ ] **Multi-Language Quality:** Improvements hold up across English, German, Swedish, and Japanese, backed by automated relevance/search-quality tests.
- [ ] **No External AI/LLM Calls:** All improvements run locally and deterministically using Lucene and in-app logic—no external LLM APIs or remote inference calls.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Start by testing realistic customer searches across all 4 locales (typos, singular/plural, German/Swedish compounds, Japanese terms, multi-word intent like "red vintage mountain", SKUs/sizes/finishes) to build a baseline of current failures.
  - Areas of modern Lucene worth exploring include:
    - Field-weighted scoring & similarity tuning (ranking titles/categories/tags higher than long body text).
    - Typo tolerance / fuzzy matching & spellchecking / "did you mean" suggestions.
    - Better tokenization, compound splitting, n-grams/edge n-grams, and language-specific analyzers (including Japanese).
    - Synonyms / domain vocabulary mapping (e.g., related art, color, or style terms) and phrase/proximity boosting.
    - Query relaxation or tiered fallback when strict matching finds too little, plus facet/highlight/suggestion enhancements.
    - Even Lucene's native vector/semantic or hybrid scoring capabilities if explored purely locally without external LLM calls—compare complexity vs. payoff.
  - Keep indexing fast, predictable, and safe against malformed or overly long user queries.
