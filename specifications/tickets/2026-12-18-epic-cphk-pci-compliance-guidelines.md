---
id: 2026-12-18-cphk
type: epic
area: business
status: open
priority: high
created: 2026-12-18
openspec_change: ""
specs: []
related: []
tags: [security, pci, compliance, payments, epic]
---

# PCI Compliance Guidelines

## Context / Problem

Establish strict guidelines for PCI handling across all areas (storefront and backoffice) to ensure credit card numbers are never exposed in server memory, logs, or stored unencrypted.

## Expected Behavior / Acceptance Criteria

- [ ] Document enforceable PCI handling rules for storefront checkout and backoffice customer payment management.
- [ ] Audit existing credit card handling, DTOs, logs, and persistence to ensure sensitive data is masked/tokenized or never stored in plaintext.
- [ ] Add automated verification checks or guidelines preventing regressions.

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Migrated from legacy `BUSINESS_BACKLOG.md` (`BUS-EPIC-4`).
- **Affected Files / Components:** `templates/checkout/payment.html`, `templates/backoffice/customers/fragments/credit-card-form.html`
- **OpenSpec (optional):** ...
- **Commits / PRs:** ...
