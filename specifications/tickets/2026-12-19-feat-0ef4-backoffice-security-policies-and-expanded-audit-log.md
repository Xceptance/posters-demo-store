---
id: 2026-12-19-0ef4
type: feat
area: business
status: open
priority: high
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [backoffice-audit-log, backoffice-users, backoffice-roles]
related: [2026-12-19-9vht, 2026-12-19-o2pl, 2026-12-19-8pkj, 2026-12-19-nt4v]
tags: [backoffice, security, audit-log, policies, rbac, compliance]
---

# Backoffice Security Policies & Expanded Audit Log

## Context / Problem

`Security > Settings` is currently a placeholder, and `Security > Audit Log` only tracks admin-user management actions. As the backoffice gains catalog, product, pricing, order, inventory, customer, marketing, CMS, email, checkout, storefront, and API/MCP credential management, operators need centralized backoffice security policies and a unified, searchable audit log across every module.

## Expected Behavior / Acceptance Criteria

- [ ] **Backoffice Security Policies (`Security > Settings`):** Authorized System Admins can configure admin password policy (minimum length, complexity guidance, optional expiration), failed-login lockout thresholds and cooldown duration, idle session timeout, and backoffice 2FA enforcement defaults (coordinating with `2026-12-19-9vht`).
- [ ] **Unified Cross-Module Audit Log:** Expand the audit log so all backoffice modules record structured entries capturing timestamp, actor type and identity (human admin user or API/MCP credential), module, action, target type/key, optional data-locale context (`2026-12-19-bswa`), and a concise change summary.
- [ ] **Sensitive Data Redaction:** Passwords, password hashes, API/MCP secrets, 2FA secrets/OTP codes, recovery codes, SMTP credentials, and unmasked payment card data are never written into audit log payloads.
- [ ] **Search, Filtering & Export:** `/backoffice/security/audit-log` supports HTMX search and filtering by actor, module, action, target key, locale, and date range, with pagination and CSV/JSON export for authorized Security admins.
- [ ] **Resilient Soft Links:** Links from audit entries to affected objects (users, roles, products, orders, credentials) use soft references (`2026-12-19-nt4v`) so audit history remains intact and readable even after the target object is deleted.
- [ ] **Immutability, CSRF & RBAC:** Audit entries are append-only via normal backoffice UI (no edit/delete buttons). Policy changes require Security module access, enforce CSRF protection, audit-log themselves, and follow `.agents/guides/backoffice-ui-patterns.md`.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** `BackofficeModule.SECURITY_SETTINGS`, `BackofficeModule.SECURITY_AUDIT_LOG`, existing audit log entity/service/controller/templates, `SecurityConfig`, admin auth handlers.
- **Guidance & Suggestions for the Implementer:**
  - Provide a single reusable `AuditLogService` method/contract that all other backoffice modules call directly so event formatting stays uniform.
  - Keep policy defaults safe and well-documented so existing demo logins and automated tests continue to work smoothly.
- **Out of Scope:**
  - External SIEM log shipping agents and storefront customer analytics tracking (`storefront-customer-tracking`).
