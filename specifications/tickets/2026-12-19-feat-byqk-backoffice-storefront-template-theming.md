---
id: 2026-12-19-byqk
type: feat
area: business
status: open
priority: medium
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [storefront, backoffice-layout]
related: [2026-12-19-phqq]
tags: [templating, theming, backoffice, storefront, branding, css, fonts, images]
---

# Backoffice-Controlled Storefront Templates (Visual Look & Feel)

## Context / Problem

Store administrators currently have no way to switch the visual look and feel of the storefront without modifying code or redeploying assets.

We want a **storefront templating / theming capability managed inside the Backoffice**: store admins (never end customers) should be able to pick from available storefront templates/themes that restyle the shop primarily through **CSS, fonts, and theme images**—giving the store a distinct visual identity while keeping all storefront functionality completely unchanged.

## Expected Behavior / Acceptance Criteria

- [ ] **Backoffice Template Selection (Admin-Only):** Authorized store admins can view available storefront themes/templates in the Backoffice (with clear names, descriptions, and previews) and activate one for the storefront; customers cannot switch templates themselves.
- [ ] **Visual-Only Look & Feel Changes:** Applying a template updates storefront styling—primarily CSS, fonts, color palette, and theme imagery—without altering business logic, URLs, forms, cart/checkout behavior, or interactive functionality.
- [ ] **Multiple Working Templates Included:** Ships with a clean default template plus at least one noticeably distinct alternative template to prove the theming mechanism end-to-end across all storefront pages.
- [ ] **Safe Fallback & Persistence:** The selected template persists across restarts/requests and falls back safely to the default template (or default assets) if an asset or selection is missing or invalid.
- [ ] **Security, Audit & Accessibility:** Only properly authorized Backoffice roles can change the active template, changes are protected and logged cleanly, and all included templates maintain readable typography, responsiveness, and accessibility standards.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Explore existing Backoffice patterns, role permissions, audit logging, and any prior storefront template/theme notes in the specifications before designing the solution.
  - Keep templates decoupled from business logic: aim for a clean, self-contained theme structure (CSS variables/overrides, font loading, theme-scoped images) so adding a new visual template in the future is straightforward.
  - Think through multi-site/multi-locale considerations (e.g., whether a template applies globally or per site, and how font choices interact with `ja-JP` or extended Latin characters in `de-DE`/`sv-SE`).
  - Verify that switching templates never breaks interactive storefront flows (search suggestions, filters, mini-cart, checkout, or customer account) and preserves testability.
