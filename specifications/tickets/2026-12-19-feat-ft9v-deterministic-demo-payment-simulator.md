---
id: 2026-12-19-ft9v
type: feat
area: business
status: open
priority: high
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [storefront, credit-card-validation, credit-card-ux]
related: [2026-12-19-a5vm, 2026-12-19-wq29, 2026-12-19-d5vv, 2026-12-19-kx5w]
tags: [storefront, checkout, payment, simulator, demo, qa]
---

# Deterministic Demo Payment Simulator (Approve, Decline, 3DS & Timeout)

## Context / Problem

Checkout validates card formatting and Luhn checks (`2026-12-19-wq29`), but orders always follow one happy-path outcome. For realistic demos, manual QA, and automated end-to-end testing, teams need deterministic payment outcomes—including declines, insufficient funds, expired cards, simulated 3DS challenges, and timeouts—without integrating a live payment gateway.

## Expected Behavior / Acceptance Criteria

- [ ] **Deterministic Outcome Triggers:** Documented Luhn-valid test card numbers (and/or optional demo-mode payment selectors) reliably trigger distinct outcomes: `approved`, `declined` (generic), `insufficient_funds`, `expired_card`, `3ds_challenge` (with pass and fail choices), and `timeout`/`pending`.
- [ ] **Safe Error & Recovery UX:** Failed or timed-out payment attempts display clear, localized error messages on the checkout payment step while preserving entered addresses, shipping selection, cart contents, and coupon codes so the shopper can retry cleanly.
- [ ] **Simulated 3DS Step:** Selecting the 3DS trigger presents a lightweight, clearly labeled demo verification screen with explicit Approve and Reject actions that return cleanly to order confirmation or payment retry.
- [ ] **Recorded Payment Outcome for OMS:** Each order attempt records its simulated payment status/reference (never raw card numbers or CVVs) so Backoffice Order Management (`2026-12-19-kx5w`) can display and filter payment status accurately.
- [ ] **Demo-Mode Scoping & Documentation:** Simulator rules are clearly gated behind demo/non-production configuration and documented in one concise reference so QA, load tests, and presenters know every test trigger.
- [ ] **CSRF, Localization & Accessibility:** All payment/3DS POST actions enforce CSRF tokens, localized copy covers supported storefront locales (`en-US`, `de-DE`, `sv-SE`, `ja-JP`), and views meet storefront accessibility standards.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** Checkout payment controller/service, credit card validation (`credit-card-validation`, `credit-card-ux`), order payment snapshot entity, checkout templates.
- **Guidance & Suggestions for the Implementer:**
  - Keep existing valid test cards used in current tests mapped to `approved` so existing automated suites do not break.
  - Coordinate simulated payment failure behavior with checkout back-navigation (`2026-12-19-uv7s`) and country-specific payment options (`2026-12-19-a5vm`).
  - Ensure inventory reservations (`2026-12-19-xkj6`) are released cleanly when a simulated payment fails or is cancelled.
- **Out of Scope:**
  - Live external PSP integrations, real card tokenization, or real 3DS/ACS redirects.
