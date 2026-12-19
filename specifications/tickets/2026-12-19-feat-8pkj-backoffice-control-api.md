---
id: 2026-12-19-8pkj
type: feat
area: technical
status: open
priority: medium
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [backoffice-roles, backoffice-audit-log, backoffice-customers]
related: [2026-12-19-fsc1]
tags: [api, backoffice, security, rbac, audit-log, automation]
---

# Backoffice Control API

## Context / Problem

Backoffice capabilities today are driven through server-rendered admin views rather than a dedicated, programmatic control API. Without a structured Backoffice API, automation, external ERP/warehouse integrations, bulk operations, and AI tooling cannot safely interact with administrative features.

We want a clean, well-documented **Backoffice API** to control Backoffice functionality programmatically while upholding the same security, role permissions, and auditability as the admin UI.

## Expected Behavior / Acceptance Criteria

- [ ] **Comprehensive Administrative Coverage:** Exposes programmatic endpoints for core Backoffice domains (e.g., customers, orders, catalog/products, admin users/roles, security settings, and audit logs), structured so future Backoffice modules plug in cleanly.
- [ ] **Authentication & RBAC Parity:** API access requires valid admin authentication (e.g., token/API credential or authenticated admin session) and strictly enforces the exact same Backoffice role/permission checks as the UI.
- [ ] **Full Audit Trail & Validation:** All API-triggered mutations enforce domain validation and write complete entries to the Backoffice audit log identifying the actor and change.
- [ ] **Clean Contracts & Documentation:** Follows consistent REST conventions, versioning, pagination/filtering standards, clear error payloads, and up-to-date API schema documentation (e.g., OpenAPI).

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Inventory all existing Backoffice modules and services first so the API exposes shared service logic rather than duplicating business rules from HTML controllers.
  - Keep the downstream MCP layer (`2026-12-19-fsc1`) in mind: clear, well-typed, self-descriptive endpoints and error messages make wrapping the API in MCP tools much cleaner.
  - Pay careful attention to security boundaries between storefront customer auth and Backoffice admin auth, plus safe handling of sensitive data (passwords, payment info, PII).
