---
id: 2026-12-19-54vk
type: feat
area: business
status: open
priority: medium
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [backoffice-navigation, backoffice-audit-log]
related: [2026-12-19-bswa, 2026-12-19-nt4v, 2026-12-19-snc3, 2026-12-19-w75u, 2026-12-19-95k2, 2026-12-19-pss3]
tags: [backoffice, marketing, promotions, discounts, coupons, localization]
---

# Backoffice Marketing: Promotions & Coupons

## Context / Problem

Storefront discounts/promotions (`2026-12-19-snc3`) and coupon codes (`2026-12-19-w75u`) need a merchant-facing backoffice interface. Without one, marketing teams cannot launch campaigns, control stacking rules, generate coupon batches, or localize customer-facing discount callouts.

## Expected Behavior / Acceptance Criteria

- [ ] **Marketing Module & RBAC:** Adds a `Marketing` top-level module (or submodules under it) in `BackofficeModule` with role-based access control, separating promotions and coupons cleanly alongside the mini CMS (`2026-12-19-pss3`).
- [ ] **Promotion Management:** Create, edit, duplicate, activate/deactivate, and schedule promotions with clear conditions (products, categories, cart thresholds, customer groups, locales/currencies), discount actions (percentage, fixed amount, free shipping, price override), priority, and stacking/exclusivity rules (`2026-12-19-snc3`).
- [ ] **Coupon Management:** Create single-use, multi-use, unlimited, time-limited, and customer-bound coupon codes or generate batches (`2026-12-19-w75u`), export generated codes, inspect redemption counts/limits, and disable codes safely.
- [ ] **Data-Locale Editing:** Customer-facing promotion names, badge/callout texts, and discount messages are edited in the active data-locale context (`2026-12-19-bswa`), with inheritance and missing-translation markers.
- [ ] **Soft References & Safe Fallbacks:** Promotions and coupons reference products, categories, customer groups, pricebooks, and linked coupons via soft references (`2026-12-19-nt4v`). If a target entity is deleted or inactive, the promotion skips that condition/target or evaluates safely without crashing checkout, and the broken link appears on the Configuration Review Board.
- [ ] **Rule Preview / Sanity Check:** Provides a quick way to inspect active/scheduled overlap and test whether a sample cart/locale/coupon would match before enabling a campaign.
- [ ] **Audit Logging, CSRF & UI Standards:** Logs all create/update/enable/disable/batch-generate actions to the audit log, protects mutations with CSRF tokens, and follows `.agents/guides/backoffice-ui-patterns.md`.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** `BackofficeModule`, new marketing controllers/services/templates under `/backoffice/marketing/promotions` and `/backoffice/marketing/coupons`, promotion/coupon engine entities from `2026-12-19-snc3` and `2026-12-19-w75u`.
- **Guidance & Suggestions for the Implementer:**
  - Keep coupon code lookup case-normalization rules explicit in the UI so staff know how codes behave at checkout.
  - Never allow editing historical redemption records directly; allow deactivating or adjusting remaining limits with an audit trail instead.
- **Out of Scope:**
  - Content slot editing and static CMS pages (covered in `2026-12-19-pss3`).
