---
id: 2026-12-19-o7j8
type: feat
area: business
status: open
priority: medium
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [backoffice-navigation, backoffice-audit-log]
related: [2026-12-19-bswa, 2026-12-19-nt4v, 2026-12-19-hujh, 2026-12-19-pazg, 2026-12-19-m04g, 2026-12-19-upbw, 2026-12-19-ma0i, 2026-12-19-9vht]
tags: [backoffice, email, templates, localization, dev-inbox, notifications]
---

# Backoffice Email Configuration, Localized Templates & Dev Inbox

## Context / Problem

Multiple storefront and backoffice workflows send email: order confirmations (`2026-12-19-pazg`), password resets (`2026-12-19-m04g`), back-in-stock alerts (`2026-12-19-upbw`), storefront customer 2FA OTPs (`2026-12-19-ma0i`), and backoffice admin 2FA OTPs (`2026-12-19-9vht`). All rely on the shared email infrastructure (`2026-12-19-hujh`). Staff need a backoffice UI to configure sender/delivery settings, edit localized email templates safely, preview rendered output, and inspect captured messages in the local dev inbox.

## Expected Behavior / Acceptance Criteria

- [ ] **Delivery & Sender Settings:** Configure default sender name/address, reply-to address, and active delivery mode (local dev inbox vs. SMTP/external provider, with SMTP credentials masked and never re-displayed in plain text). Include a "Send Test Email" action.
- [ ] **Localized Email Template Editing:** Edit subject, plain-text body, and optional HTML body for each registered transactional email type in the active data-locale context (`2026-12-19-bswa`). Show the documented list of supported template variables/placeholders and highlight unknown/invalid placeholders before saving.
- [ ] **Preview with Sample Data:** Render a safe preview of the selected template using realistic sample data for the active locale before publishing.
- [ ] **Soft Fallback & Review Board:** If a template translation is missing for a requested locale, or an email template fails to load, delivery falls back to the default locale template (or built-in classpath default) instead of failing the originating workflow (`2026-12-19-nt4v`). Missing locale translations and broken placeholder syntax are flagged on the Configuration Review Board.
- [ ] **Integrated Local Dev Inbox:** When running in dev/demo mode (`2026-12-19-hujh`), authorized admins can browse, search, inspect (HTML/text/headers), and clear captured emails inside the backoffice. The dev inbox route is strictly disabled/unavailable in production mode.
- [ ] **Audit Logging, CSRF & RBAC:** Restricts email settings and templates to authorized admin roles, protects all mutations with CSRF tokens, logs configuration/template updates (without logging secret SMTP credentials or OTP bodies), and follows `.agents/guides/backoffice-ui-patterns.md`.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** Shared email service & dev inbox from `2026-12-19-hujh`, `BackofficeModule` (new Email submodule), backoffice controllers/templates.
- **Guidance & Suggestions for the Implementer:**
  - If `2026-12-19-hujh` is still open when this ticket starts, implement that foundation first.
  - Sandbox or escape HTML previews inside an iframe/safe viewer so template edits cannot execute scripts inside the backoffice session.
  - Never allow viewing production OTP email contents in the backoffice UI; restrict message inspection strictly to the non-production dev inbox.
- **Out of Scope:**
  - Marketing newsletters, bulk campaign blasts, and open/click tracking analytics.
