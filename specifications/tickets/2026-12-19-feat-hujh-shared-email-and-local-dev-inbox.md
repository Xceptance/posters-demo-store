---
id: 2026-12-19-hujh
type: feat
area: technical
status: open
priority: high
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [storefront]
related: [2026-12-19-m04g, 2026-12-19-ma0i, 2026-12-19-pazg, 2026-12-19-upbw]
tags: [email, notifications, dev-experience, infrastructure, storefront, security]
---

# Shared Storefront Email Delivery & Local Dev Inbox Infrastructure

## Context / Problem

Multiple storefront capabilities—password recovery (`2026-12-19-m04g`), 2FA email tokens (`2026-12-19-ma0i`), order confirmation receipts (`2026-12-19-pazg`), and back-in-stock alerts (`2026-12-19-upbw`)—all need to send localized transactional emails.

Without a shared foundation, each feature risks inventing its own email mechanism, breaking local/demo usability when no SMTP server is configured, or leaking sensitive tokens in logs/pages.

**Prerequisite Rule:** This ticket **must be implemented as part of whichever email-using ticket is tackled first** (or beforehand as a standalone task), so all subsequent email features build on one consistent, production-safe, demo-friendly foundation.

## Expected Behavior / Acceptance Criteria

- [ ] **Unified Email Sending Abstraction:** A single shared email delivery contract supports localized HTML + plain-text transactional emails (recipient, subject, localized content, optional headers/metadata) for all storefront features.
- [ ] **Pluggable Production vs. Demo/Local Modes:**
  - Works out of the box in local/demo environments with zero external SMTP setup required.
  - Supports clean configuration for real SMTP/email providers in production-like deployments.
- [ ] **Safe Local Dev Inbox (Non-Production Only):** In local/dev/demo mode, sent emails (including reset links, 2FA tokens, and order receipts) can be inspected safely (e.g., via an explicit dev-only inbox viewer or local test capture) without exposing sensitive tokens or emails when running in production mode.
- [ ] **Resilience & Non-Blocking Behavior:** Email failures are logged safely (never leaking secret tokens/codes in production logs) and never crash or roll back completed storefront transactions like order placement.
- [ ] **Testable by Automated Tests:** Provides clean testability so automated tests can assert recipient, subject, localized body, and links/tokens deterministically without external mail servers.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Whoever implements the **first** email-dependent ticket (`2026-12-19-m04g`, `2026-12-19-ma0i`, `2026-12-19-pazg`, or `2026-12-19-upbw`) should include this shared capability first (and mark `2026-12-19-hujh` done once verified).
  - Keep security in mind for the local dev inbox: ensure dev-only inspection endpoints/views are strictly disabled or guarded by explicit configuration/profiles so they can never expose password-reset links or 2FA codes in production.
  - Consider clean template rendering for multi-locale emails (`en-US`, `de-DE`, `sv-SE`, `ja-JP`), bounded retention for in-app dev inbox entries so memory/storage doesn't grow unboundedly, and safe header/HTML escaping against injection.
