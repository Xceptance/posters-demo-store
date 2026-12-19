---
id: 2026-12-19-bswa
type: feat
area: business
status: open
priority: high
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [backoffice-layout, backoffice-navigation]
related: [2026-12-19-ot9k, 2026-12-19-nt4v]
tags: [backoffice, localization, i18n, ux, foundation]
---

# Backoffice Data Localization Context Selector

## Context / Problem

Storefront data such as category names, product copy, SEO slugs, pricebook labels, content slots, promotions, and email templates needs to be edited per locale (for example `en-US`, `de-DE`, `sv-SE`, `ja-JP`). Right now the backoffice has no shared concept of which storefront locale an editor is modifying.

The backoffice UI itself stays in English. Only the storefront **data** being edited switches locale. Without one shared selector in the backoffice chrome, each new editing module would invent its own incompatible locale control.

## Expected Behavior / Acceptance Criteria

- [ ] **Persistent Data-Locale Selector:** A clearly labeled data-locale selector appears in the shared backoffice layout chrome (distinct from any UI language setting) and lets editors switch between a `Default / Fallback` view and each active storefront locale.
- [ ] **Override vs. Inherited Indicator:** On any localized field, editors can see whether the displayed value is saved specifically for the active locale or inherited from the default/fallback value, and can clear an override to fall back again.
- [ ] **Missing Translation Signalling:** Editing views highlight required or recommended fields that lack a value for the currently selected locale without blocking saves of partial drafts.
- [ ] **Unsaved-Change Guard:** Switching the active data locale while a form has unsaved edits warns the editor and asks for confirmation before discarding changes.
- [ ] **Consistent Context Propagation:** Navigation, HTMX partial reloads, and form submissions consistently carry and persist the selected data locale across backoffice data-editing modules (via session state, URL parameter, or both so links remain shareable).
- [ ] **Graceful Handling of Inactive or Removed Locales:** If a bookmarked or session locale is deactivated or removed, the selector falls back to the store's default locale and shows a clear notice (`2026-12-19-nt4v`).
- [ ] **Standards Compliance:** Follows `.agents/guides/backoffice-ui-patterns.md` and Spring Security CSRF rules on state-changing requests.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** Shared backoffice layout templates (`implementation/src/main/resources/templates/backoffice/layout/`), fragments, `BackofficeController` / `AbstractBackofficeController`, and any locale-aware backoffice service introduced for catalog, CMS, pricing, marketing, email, and checkout settings.
- **Guidance & Suggestions for the Implementer:**
  - Keep the label explicit (for example "Editing data for: de-DE") so staff never confuse it with changing the backoffice interface language.
  - Design a single reusable Thymeleaf fragment and controller/resolver helper for reading the active data locale so downstream tickets do not reimplement locale parsing.
- **Out of Scope:**
  - Translating the backoffice UI labels, menus, and buttons into languages other than English.
