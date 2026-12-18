---
id: 2026-12-18-c211
type: bug
area: business
status: open
priority: medium
created: 2026-12-18
openspec_change: ""
specs: []
related: [2026-12-18-bgvo, 2026-12-18-dh4v]
tags: [search, i18n, localization]
---

# Localize search results heading & empty state copy

## Context / Problem

On the search results page, `Results for '...' (N posters)` and the empty state body copy (`"We couldn't find anything..."` and `"Continue Shopping"`) are hardcoded in English regardless of locale, even though `labelResultsFor` and `labelNoProductsFound` already exist in all four message bundles (`messages*.properties`).

## Expected Behavior / Acceptance Criteria

- [ ] `#title-search-text` uses localized message keys for `en-US`, `de-DE`, `sv-SE`, and `ja-JP` (including singular/plural poster wording).
- [ ] The empty state message and `"Continue Shopping"` button use localized message keys across all supported locales.
- [ ] Automated MockMvc tests verify non-English rendering for at least `de-DE`, `sv-SE`, and `ja-JP`.

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Merged from legacy `BUSINESS_BACKLOG.md` (`BUS-BUG-19`, `BUS-IMPR-14`).
- **Affected Files / Components:** `implementation/src/main/resources/templates/search/searchResult.html` (lines 21, 58–59), `messages*.properties`
- **OpenSpec (optional):** ...
- **Commits / PRs:** ...
