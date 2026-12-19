---
id: 2026-12-19-pc8e
type: feat
area: business
status: open
priority: high
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [backoffice-navigation, backoffice-audit-log, storefront]
related: [2026-12-19-bswa, 2026-12-19-nt4v, 2026-12-19-ot9k, 2026-12-19-byqk, 2026-12-19-lxkk, 2026-12-19-ma0i, 2026-12-19-d5vv]
tags: [backoffice, storefront, configuration, locales, currencies, settings]
---

# Backoffice Storefront Properties & Locale Configuration

## Context / Problem

Core storefront behavior—which locales are active, which currencies each locale supports, whether guest checkout is allowed or login is required, default customer 2FA policy, store identity metadata, and active storefront theme—is currently controlled through static configuration or code rather than editable backoffice settings.

## Expected Behavior / Acceptance Criteria

- [ ] **Active Locales & Currencies:** Configure the list of active storefront locales, the store's default/fallback locale, and the allowed currencies plus default currency for each locale (with clear validation that the default locale remains active and has a default currency).
- [ ] **Login & Checkout Requirements:** Configure storefront access and checkout rules such as guest checkout enabled vs. login required (`2026-12-19-lxkk`), self-registration enabled/disabled, and default storefront customer email-2FA enforcement (`2026-12-19-ma0i`).
- [ ] **Storefront Identity & Theme Selection:** Edit store-level and locale-specific metadata (store name, contact email, default SEO title suffix, localized announcements via `2026-12-19-bswa`) and select the active storefront template/theme (`2026-12-19-byqk`).
- [ ] **Per-Locale Overrides & Fallback:** Locale-specific properties inherit from the store default unless explicitly overridden in the active data-locale context (`2026-12-19-bswa`).
- [ ] **Soft References & Review Board Integration:** References from a locale or storefront setting to a theme, default pricebook, tax profile, shipping set, or payment set use soft references (`2026-12-19-nt4v`). Activating a new locale before all downstream configs are ready is allowed (no deadlock); missing pieces fall back to defaults and are immediately listed on the Configuration Review Board.
- [ ] **Audit Logging, CSRF & RBAC:** Restricts access to authorized admin roles, protects all mutations with CSRF tokens, logs before/after values to the audit log, and follows `.agents/guides/backoffice-ui-patterns.md`.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** `BackofficeModule` (Storefront Settings / Properties submodule), new storefront properties entity/service/cache, backoffice settings controllers/templates, storefront locale/currency resolution.
- **Guidance & Suggestions for the Implementer:**
  - Keep detailed shipping method, payment method, and tax rate configuration in `2026-12-19-d5vv`; link to it from each active locale row so admins can see completeness at a glance.
  - Ensure runtime changes propagate cleanly without requiring a server restart (and keep cache invalidation ready for clustered setups per `2026-12-19-qnm2`).
- **Out of Scope:**
  - Backoffice admin 2FA/security policies (`2026-12-19-9vht`, `2026-12-19-0ef4`) and detailed shipping/payment/tax rule tables (`2026-12-19-d5vv`).
