---
id: 2026-12-19-3emf
type: feat
area: business
status: open
priority: medium
difficulty: easy
created: 2026-12-19
openspec_change: ""
specs: [storefront, storefront-customer-tracking]
related: [2026-12-19-pc8e, 2026-12-19-pss3, 2026-12-19-ot9k, 2026-12-19-bswa, 2026-12-19-ay3y, 2026-12-19-nt4v]
tags: [storefront, privacy, cookies, consent, gdpr, localization, a11y]
---

# Configurable Storefront Cookie Consent & Privacy Banner

## Context / Problem

The store serves European locales (such as `de-DE` and `sv-SE`), supports customer tracking (`storefront-customer-tracking`), and plans GDPR-style account deletion (`2026-12-19-ay3y`). A realistic demo storefront needs a clean, accessible cookie consent banner that respects visitor choices without obstructing browsing or breaking core checkout functionality.

## Expected Behavior / Acceptance Criteria

- [ ] **Accessible Consent Banner:** First-time visitors see a non-blocking, keyboard-accessible cookie consent banner with equally clear actions for `Accept All`, `Reject Optional`, and `Customize Preferences` (essential cookies always active and non-toggleable).
- [ ] **Consent Categories & Enforcement:** Distinguishes `essential` cookies (session, CSRF, cart, locale) from optional categories (such as analytics/tracking), and persists the user's choice with a version/timestamp so optional tracking respects the saved preference.
- [ ] **Reopen Preferences:** Provides a persistent footer link allowing visitors to review or update their consent preferences at any time.
- [ ] **Storefront Properties Configuration:** Backoffice Storefront Properties (`2026-12-19-pc8e`) lets admins enable/disable the banner (globally or per locale) and edit banner copy/category descriptions in the active data-locale context (`2026-12-19-bswa`, `2026-12-19-ot9k`).
- [ ] **Soft Link to Privacy Policy:** Links to the storefront privacy policy CMS page (`2026-12-19-pss3`) via soft reference (`2026-12-19-nt4v`). If that page is missing or unpublished, the link falls back safely or is omitted without errors (and flagged on the Configuration Review Board).
- [ ] **Compatibility & CSRF:** Never blocks login, CSRF protection, cart, or checkout regardless of whether optional cookies are accepted or rejected.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** Shared storefront layout and footer templates, client-side preference handler/cookie, `storefront-customer-tracking` guard, Storefront Properties (`2026-12-19-pc8e`).
- **Guidance & Suggestions for the Implementer:**
  - Keep banner styling cohesive with the storefront redesign (`2026-12-19-phqq`) and make sure it does not cover primary CTAs or cause layout shift (CLS).
  - Document how automated UI/load tests can pass or bypass optional consent cleanly (e.g., accepting or pre-seeding the consent cookie).
- **Out of Scope:**
  - Third-party CMP vendor integrations (OneTrust, Cookiebot) or legal compliance advice.
