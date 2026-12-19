---
id: 2026-12-19-d5vv
type: feat
area: business
status: open
priority: high
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [backoffice-navigation, backoffice-audit-log]
related: [2026-12-19-bswa, 2026-12-19-nt4v, 2026-12-19-kjd8, 2026-12-19-a5vm, 2026-12-19-r1lc, 2026-12-19-pc8e]
tags: [backoffice, shipping, payment, tax, checkout, localization]
---

# Backoffice Shipping, Payment & Tax Configuration

## Context / Problem

Storefront checkout requires configurable shipping options with individual pricing (`2026-12-19-kjd8`), country/locale-specific payment and shipping availability (`2026-12-19-a5vm`), and locale- and product-specific tax rules (`2026-12-19-r1lc`). While `2026-12-19-pc8e` manages high-level storefront properties and active locales, merchants need a dedicated backoffice area to configure the actual shipping methods, payment methods, tax classes, and tax rates.

## Expected Behavior / Acceptance Criteria

- [ ] **Shipping Options Management:** Create, edit, enable/disable, reorder, and delete shipping methods with code/ID, pricing per currency, optional free-shipping threshold, estimated delivery window text, and allowed countries/locales (`2026-12-19-kjd8`, `2026-12-19-a5vm`).
- [ ] **Payment Methods Management:** Configure available payment methods (enable/disable, display order, supported countries/locales/currencies, and non-sensitive display/behaviour options such as min/max order amount) (`2026-12-19-a5vm`). Any provider secrets remain masked and never exposed in plain text.
- [ ] **Tax Classes & Rates Management:** Create and manage tax classes (for example standard, reduced, exempt), assign tax rates per country/locale, configure gross vs. net price display mode per locale/storefront (`2026-12-19-r1lc`), and designate a default tax class fallback.
- [ ] **Data-Locale Editing:** Customer-facing shipping method names, delivery descriptions, payment method labels/instructions, and tax display labels are edited in the active data-locale context (`2026-12-19-bswa`), showing inherited defaults and missing translations.
- [ ] **Soft References & Safe Fallbacks:** Bindings between locales/countries, shipping methods, payment methods, tax classes, and products use soft references (`2026-12-19-nt4v`). Disabling a method or deleting a tax class never breaks existing historical orders (`2026-12-19-kx5w`). Missing product tax class bindings fall back to the default tax class; an active locale missing any valid shipping option, payment option, or default tax rate is clearly flagged as an `error` on the Configuration Review Board.
- [ ] **Audit Logging, CSRF & RBAC:** Restricts access to authorized admin roles, protects all mutations with CSRF tokens, logs before/after changes to the audit log (excluding secrets), and follows `.agents/guides/backoffice-ui-patterns.md`.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** `BackofficeModule` (under Storefront / Checkout configuration), shipping/payment/tax entities and services (`2026-12-19-kjd8`, `2026-12-19-a5vm`, `2026-12-19-r1lc`), new backoffice controllers/templates.
- **Guidance & Suggestions for the Implementer:**
  - Verify checkout calculates cleanly with zero surprises when a shipping/payment method is restricted by country or currency (only eligible options offered, clear message if none apply).
  - Never mutate prices or tax rates stored on completed historical orders when these settings change.
- **Out of Scope:**
  - Real-time external carrier rate APIs, live PSP settlement/webhook consoles, and automated external tax compliance SaaS integrations.
