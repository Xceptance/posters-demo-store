---
id: 2026-12-19-9ucg
type: epic
area: business
status: open
priority: medium
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [storefront, backoffice-layout]
related: [2026-12-19-ot9k, 2026-12-19-byqk, 2026-12-19-95k2, 2026-12-19-pss3, 2026-12-19-nt4v]
tags: [cms, content-slots, backoffice, storefront, personalization, localization, security]
---

# Simple Storefront Content Slot CMS with Rule-Based Activation

## Context / Problem

Marketing banners, hero promotions, announcement bars, and contextual messages are currently baked directly into storefront HTML templates (`2026-12-19-ot9k`). Merchants cannot update promotional messaging, swap seasonal images, or show targeted banners without developer edits and redeployments.

We want a **simple CMS for storefront content slots** administered in the Backoffice:
- **Design-time slot placements:** Storefront templates define fixed, well-named **slot positions** (such as top promo bar, homepage hero, category header banner, cart cross-promo, or checkout notice) along with what content types each slot supports (**image**, **text**, and/or **interactive HTML**).
- **Merchant-controlled slot content & targeting:** Merchants can populate a slot with multiple localized content configurations, each governed by **activation rules/triggers** (such as **customer groups**, **time window**, **cart value**, or **order value**), and let the storefront pick and render the matching slot content dynamically.

## Expected Behavior / Acceptance Criteria

- [ ] **Template-Defined Slot Registry:** Storefront templates declare fixed slot positions and allowed content capabilities (image, text, interactive HTML); empty or unmatched slots degrade cleanly without breaking page layout.
- [ ] **Flexible Content Types & Localization:** Merchants can author slot content matching the slot's supported type—images (with alt text and optional link), text blocks, or interactive HTML snippets—localized across supported storefront locales (`en-US`, `de-DE`, `sv-SE`, `ja-JP`) with safe fallback behavior.
- [ ] **Multiple Slot Entries with Activation Rules / Triggers:** A single slot position can have multiple configured entries activated by conditions such as:
  - Active date/time schedule.
  - Customer group membership (`2026-12-19-95k2`) or guest vs. logged-in state.
  - Cart value / item count or order value (where applicable in checkout/confirmation).
  - Clear priority/tie-breaking rules when multiple entries match simultaneously.
- [ ] **Backoffice Slot Administration UI:** Authorized Backoffice staff can browse known slot placements, create/edit/reorder/schedule/enable/disable slot entries, preview how a slot looks (or verify active rules), and manage assets under proper RBAC and audit logging.
- [ ] **Security, Sanitization & Accessibility:** HTML/interactive slot content is handled safely (strict role permissions and XSS/script-injection guardrails for untrusted markup, CSRF-safe interactive forms if supported, and accessible alt text/headings/contrast).
- [ ] **Performance & Caching Awareness:** Slot resolution and rendering stay fast on storefront page loads and reflect schedule/content changes promptly without requiring app restarts.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Start by identifying the natural slot placements already visible in the storefront (announcement carousel, hero banner, trust band, category/PLP banners, cart/checkout notices) and tying them into `2026-12-19-ot9k` (dynamic business content) and `2026-12-19-byqk` (storefront templates).
  - Think carefully about **HTML/interactive slot safety**: decide what "interactive HTML" means safely in this app (e.g., sanitized HTML vs. structured interactive components/HTMX snippets restricted to trusted high-privilege roles) so merchants don't accidentally break layout or introduce XSS vulnerabilities.
  - Consider edge cases: what happens when a slot changes mid-session (e.g., cart value crosses $50 to unlock a free-shipping banner), overlapping schedules, missing locale translations, and multi-node cache invalidation (`2026-12-19-qnm2`).
  - **Scope Boundary:** This epic owns the content-slot domain model, activation rules, and storefront rendering; the Backoffice Mini CMS and slot authoring UI is tracked separately in `2026-12-19-pss3` (using soft references and Review Board checks from `2026-12-19-nt4v`).
