---
id: 2026-12-19-ot9k
type: epic
area: business
status: open
priority: high
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [storefront]
related: []
tags: [localization, i18n, content-management, storefront, backoffice]
---

# Eliminate Hardcoded Text & Separate Static UI, Design, and Dynamic Content

## Context / Problem

Across the storefront, many visible labels, messages, formatting assumptions (such as currency symbols), and promotional texts are still hardcoded in English instead of adapting properly to the active locale/region (`en-US`, `de-DE`, `sv-SE`, `ja-JP`).

However, simply moving every string into static translation files is not the right long-term answer. A real e-commerce storefront needs to clearly distinguish between:

1. **Base Storefront UI:** Navigation labels, buttons, form labels, validation/error messages, page titles, and accessibility labels that belong to the application itself.
2. **Design & Regional Presentation:** Layout, visual styling, and locale-appropriate formatting (currencies, numbers, dates, pluralization).
3. **Dynamic Business & Marketing Content:** Text that belongs to merchandising and operations rather than the codebase—for example, promotional/sale banners, homepage hero messaging, trust/value propositions, shipping/policy notes, or future coupon names and campaign texts. These should eventually be controlled dynamically via the Backoffice rather than static resource bundles.

## Expected Behavior / Acceptance Criteria

- [ ] A clear distinction is established between static base-UI translations, presentation/formatting rules, and dynamic business content.
- [ ] All hardcoded base-UI strings across the storefront (visible text, page titles, error messages, and screen-reader labels) are properly localized across all supported locales without English fallbacks leaking through.
- [ ] Hardcoded regional assumptions (such as fixed `$` currency signs or English-only plural forms) adapt to the active locale/site.
- [ ] Dynamic marketing and merchandising texts are identified and separated from static UI translations, with follow-up Backoffice feature ideas/tickets outlined for managing them later.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Start by browsing the storefront in a non-English locale (e.g., German or Japanese) to spot everything that stays in English or feels culturally/regionally off.
  - Decide where the boundary lies between "part of the shop software" vs. "content a shop owner would want to edit in the Backoffice."
  - Think about how this epic could be broken down into smaller, shippable steps (for example, static storefront UI cleanup first, and Backoffice-managed marketing/coupon content as separate follow-up work).
