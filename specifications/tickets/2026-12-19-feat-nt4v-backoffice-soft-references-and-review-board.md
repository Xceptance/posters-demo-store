---
id: 2026-12-19-nt4v
type: feat
area: business
status: open
priority: high
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [backoffice-layout, backoffice-navigation]
related: [2026-12-19-bswa, 2026-12-19-p0e5, 2026-12-19-95k2, 2026-12-19-snc3, 2026-12-19-9ucg]
tags: [backoffice, data-integrity, resilience, soft-references, review-board, fallbacks]
---

# Backoffice Soft References, Graceful Fallbacks & Configuration Review Board

## Context / Problem

Backoffice entities cross-reference each other constantly: customer groups point to pricebooks, products reference categories and attributes, content slots and promotions target products or customer groups, and locales depend on shipping, payment, and tax configurations.

If these links are enforced with rigid foreign-key constraints that block deletes or edits, teams get deadlocked during staging, imports, refactoring, and normal day-to-day operations. Worse, if a missing reference throws an unhandled error at runtime, a single incomplete config can break the storefront.

We need a deliberate model built on two pillars: **soft references with graceful runtime fallbacks**, and a **Configuration Review Board** that surfaces incomplete, dangling, or broken configurations so staff can fix them without blocking work.

## Expected Behavior / Acceptance Criteria

- [ ] **Soft References Across Domains:** Cross-domain links (for example customer group -> pricebook, product -> category/attribute/media, promotion -> coupon/category/product, slot -> target, locale -> shipping/payment/tax, credential -> role) store stable keys/IDs without blocking edits, imports, or deletions of the referenced object.
- [ ] **Graceful Runtime Fallbacks:** When a referenced entity is missing, inactive, expired, or lacks data for the requested locale, both storefront and backoffice handle it cleanly with a documented fallback (default pricebook, default locale, hiding/skipping an optional slot or recommendation, preserving historical order snapshots) and log the condition instead of failing with HTTP 500.
- [ ] **Configuration Review Board View:** A dedicated backoffice screen lists all detected configuration issues grouped by severity (`error`, `warning`, `info`) and domain (Catalog, Pricing, Customers, Inventory, Marketing/CMS, Search, Email, Checkout, Security, Localization).
- [ ] **Actionable Issue Details:** Each finding shows what is wrong, the affected object key/name, the locale context if relevant (`2026-12-19-bswa`), the active fallback currently in effect, and a direct deep-link to the screen where an admin can fix it.
- [ ] **On-Demand Re-Scan & Filtering:** Authorized admins can filter issues by domain, severity, and locale, and trigger a fresh scan on demand.
- [ ] **Per-Locale Completeness Checks:** The Review Board flags missing required translations and incomplete locale setups (such as an active locale lacking a default pricebook, tax rate, shipping option, or payment method).
- [ ] **RBAC & UI Standards:** Respects backoffice role access so admins only see issues for modules they are permitted to manage, and follows `.agents/guides/backoffice-ui-patterns.md` and CSRF rules.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Define a lightweight pluggable check interface (for example returning structured findings with `domain`, `severity`, `code`, `targetKey`, `locale`, `fallbackBehavior`, `fixUrl`) so each new backoffice module contributes its own checks as it is built.
  - Keep the Review Board read-oriented and fast enough to summarize counts on the Backoffice Dashboard (`2026-12-19-8lrl`).
  - Document the fallback matrix in one place so storefront and backoffice behavior stays predictable (for example missing customer-group pricebook -> base/default pricebook; missing email template translation -> default locale template).
- **Out of Scope:**
  - Automatic mutation or "auto-fix" deletion of user configurations without explicit admin review.
