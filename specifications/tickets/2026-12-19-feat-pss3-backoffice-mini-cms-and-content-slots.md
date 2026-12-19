---
id: 2026-12-19-pss3
type: feat
area: business
status: open
priority: medium
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [backoffice-navigation, backoffice-audit-log]
related: [2026-12-19-bswa, 2026-12-19-nt4v, 2026-12-19-9ucg, 2026-12-19-ot9k, 2026-12-19-95k2, 2026-12-19-54vk]
tags: [backoffice, cms, content-slots, content, localization, marketing]
---

# Backoffice Mini CMS & Content Slots

## Context / Problem

Storefront landing pages, editorial/legal pages, reusable content blocks, and rule-activated content slots (`2026-12-19-9ucg`) cannot be managed without editing code or templates (`2026-12-19-ot9k`). Merchandisers and content editors need a lightweight backoffice CMS that covers both structured content pages/assets and dynamic content slots.

## Expected Behavior / Acceptance Criteria

- [ ] **Content Pages & Reusable Assets:** Create, edit, publish/unpublish, and delete lightweight CMS pages (for example landing pages, FAQ, legal/info pages with SEO slugs) and reusable content blocks (rich text/safe HTML, image/media reference, CTA link).
- [ ] **Content Slot Configuration:** Manage storefront content slots (`2026-12-19-9ucg`) by slot ID/location (homepage hero, promo strip, category banner, PDP callout), assigning content assets or structured payloads with activation rules (schedule start/end, target locale, customer group, category/page context) and priority for overlapping slots.
- [ ] **Data-Locale Editing:** All page titles, body content, media alt text, CTA labels/links, and SEO metadata are edited in the active data-locale context (`2026-12-19-bswa`), displaying inherited default content and flagging missing translations.
- [ ] **Draft / Published Workflow & Preview:** Editors can save drafts without immediately publishing to the storefront and preview how a page or slot resolves for a selected locale (and optional customer group / date).
- [ ] **Soft References & Graceful Fallbacks:** References from slots or CMS blocks to products, categories, promotions, customer groups, and media use soft references (`2026-12-19-nt4v`). If a referenced target or localized asset is missing/offline, the storefront renders the default fallback or omits the optional slot cleanly without errors, and flags the broken reference on the Configuration Review Board.
- [ ] **Safe Content Rendering:** Sanitizes editable HTML/rich text before storefront rendering so backoffice content cannot introduce unintended XSS.
- [ ] **Audit Logging, CSRF & RBAC:** Enforces module access, CSRF protection, audit logging on publish/update/delete, and `.agents/guides/backoffice-ui-patterns.md`.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** `BackofficeModule` (under Marketing or CMS submodule), CMS/slot entities and services from `2026-12-19-9ucg`, backoffice controllers/templates under `/backoffice/marketing/content` (or `/backoffice/cms`).
- **Guidance & Suggestions for the Implementer:**
  - Keep the CMS intentionally lightweight ("mini CMS"): structured templates/blocks rather than a heavy drag-and-drop page builder.
  - Ensure slug uniqueness checks match `2026-12-19-roj8` / `2026-12-19-6au0` conventions so CMS pages and categories do not collide silently.
- **Out of Scope:**
  - Full visual drag-and-drop page builder, multi-step approval workflows, and storefront CSS theming (`2026-12-19-byqk`).
