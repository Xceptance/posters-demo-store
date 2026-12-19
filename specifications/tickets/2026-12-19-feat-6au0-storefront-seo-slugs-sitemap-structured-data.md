---
id: 2026-12-19-6au0
type: feat
area: business
status: open
priority: low
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [storefront]
related: [2026-12-19-ot9k]
tags: [storefront, seo, urls, sitemap, structured-data, localization]
---

# Storefront SEO: Friendly URL Slugs, Sitemaps & Structured Data

## Context / Problem

Currently, storefront product and category URLs embed raw unslugified names (including spaces and special characters), many pages share generic or English-only `<title>` tags, and there is no `sitemap.xml`, `robots.txt`, canonical/`hreflang` metadata, or structured product markup for search engines and social link previews.

We want solid **SEO fundamentals** across the storefront—clean friendly URLs, dynamic localized metadata, automatic sitemaps, and structured data.

## Expected Behavior / Acceptance Criteria

- [ ] **Friendly, Localized URL Slugs:** Product and category URLs use clean, URL-safe, localized slugs (handling spaces, umlauts/accents, and Japanese characters gracefully) while keeping existing/outdated slug links working safely (e.g., via canonical redirect or ID-based resolution without breaking bookmarks).
- [ ] **Dynamic Localized Titles, Meta & Canonical / `hreflang`:** Public storefront pages emit accurate localized `<title>` tags, meta descriptions, canonical URLs, and `hreflang` alternates across supported locales (`en-US`, `de-DE`, `sv-SE`, `ja-JP`), while transactional/private pages (cart, checkout, account, login, internal search) are appropriately marked non-indexable (`noindex`).
- [ ] **Structured Data & Social Previews:** Product pages include valid machine-readable structured data (e.g., `Product` / `Offer` JSON-LD with current price, currency, and availability) and OpenGraph metadata so search engines and social shares render rich previews cleanly.
- [ ] **Dynamic `sitemap.xml` & `robots.txt`:** The storefront serves a valid `robots.txt` and an automatically generated XML sitemap listing indexable localized pages (homepage, categories, products) without exposing private or checkout URLs.
- [ ] **Verified by Tests:** Automated tests verify slug formatting/redirects, canonical/`hreflang`/`noindex` headers or meta tags, valid JSON-LD output, `robots.txt`, and XML sitemap structure.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Inspect how product and category links are currently built across templates, fragments (mini-cart, search suggestions, product grid), and controllers so slug changes stay consistent everywhere.
  - Think carefully about **URL compatibility** (so older links or changing a product name don't result in 404s) and **filter/pagination URLs** (avoiding duplicate-content traps in canonical tags).
  - Remember `ja-JP` and extended Latin (`de-DE`, `sv-SE`) characters when designing slug normalization.
