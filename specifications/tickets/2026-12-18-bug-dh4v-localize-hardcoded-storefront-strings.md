---
id: 2026-12-18-dh4v
type: bug
area: business
status: open
priority: medium
created: 2026-12-18
openspec_change: ""
specs: []
related: [2026-12-18-c211]
tags: [i18n, localization, storefront]
---

# Localize hardcoded storefront UI strings

## Context / Problem

Several storefront UI strings remain hardcoded in English or mix languages across locales:
- Category dropdown in navbar mixes English and Swedish: `'Show All ' + ${cat.name}` (e.g., `"Show All Panoramabilder"`).
- PDP displays hardcoded English text in `ja-JP` (and other locales): `"All posters are printed on premium, archival-quality paper with a smooth, matte or glossy finish."`
- Demo store notice, homepage message, and ad banner copy are not fully localized across supported locales.

## Expected Behavior / Acceptance Criteria

- [ ] Navbar category dropdown uses a localized pattern (e.g., `#{buttonShowAllCategory(${cat.name})}`) across all locales.
- [ ] PDP paper/quality notice is moved to `messages*.properties` and translated for `en-US`, `de-DE`, `sv-SE`, and `ja-JP`.
- [ ] Demo store notice, homepage welcome message, and ad banner text are localized across all supported locales.

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Merged from legacy `BUSINESS_BACKLOG.md` (`BUS-BUG-20`, `BUS-IMPR-13`, `BUS-IMPR-1`, `BUS-IMPR-2`).
- **Affected Files / Components:** `templates/layout/default.html` (line 286), `templates/catalog/product.html` (line 110), `templates/index.html`, `messages*.properties`
- **OpenSpec (optional):** ...
- **Commits / PRs:** ...
