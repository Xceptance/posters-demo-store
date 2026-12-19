---
id: 2026-12-19-x33e
type: feat
area: business
status: open
priority: medium
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [backoffice-customers, backoffice-customer-detail, backoffice-customer-dashboard, backoffice-audit-log]
related: [2026-12-19-bswa, 2026-12-19-nt4v, 2026-12-19-95k2, 2026-12-19-ay3y, 2026-12-19-bt7r, 2026-12-19-ma0i]
tags: [backoffice, customers, customer-groups, account-management, localization]
---

# Backoffice Customer Management Extensions

## Context / Problem

The backoffice already implements core customer CRUD under `/backoffice/customers` (list, detail, create, delete, edit name, addresses, and credit cards). However, key operational capabilities are still missing or remain placeholders: customer groups, account status and security controls, order history on the customer detail page, preferred locale handling, and working Dashboard, Import/Export, and Settings screens.

## Expected Behavior / Acceptance Criteria

- [ ] **Customer Group Management:** Create, edit, and delete static and dynamic rule-based customer groups (`2026-12-19-95k2`), manually assign/remove customers for static groups, and inspect matched members (with explanation/count) for dynamic groups.
- [ ] **Soft References for Group Links:** Links from customer groups to pricebooks, promotions, or content slots use soft references (`2026-12-19-nt4v`). If a customer group references a missing or inactive pricebook/promotion, it remains editable, falls back cleanly at runtime, and reports the issue on the Configuration Review Board.
- [ ] **Account Status & Support Controls:** On the customer detail screen, authorized staff can lock/unlock or disable/reactivate a customer account, trigger a password reset email (when `2026-12-19-m04g` / `2026-12-19-hujh` is available), and reset a customer's 2FA enrollment (when `2026-12-19-ma0i` is available), with confirmation and audit logging.
- [ ] **Linked Order History:** Customer detail shows paginated order history (order number, date, status, total/currency, locale) linked via soft reference to `/backoffice/orders`.
- [ ] **Customer Locale Context:** View and edit the customer's preferred storefront locale (`2026-12-19-bswa`), and support editing any localized customer-group display names/descriptions in the active data-locale context.
- [ ] **Replace Remaining Placeholders:** Implement real views for `/backoffice/customers/dashboard` (customer counts, recent sign-ups, group breakdown, locked/disabled accounts), `/backoffice/customers/import-export` (basic filtered CSV/JSON export and validated import preview), and `/backoffice/customers/settings` (customer account policies relevant to support).
- [ ] **RBAC, CSRF & Audit Logging:** Enforces Customers module access, protects all state changes with CSRF tokens, logs all sensitive support actions to the audit log, and follows `.agents/guides/backoffice-ui-patterns.md`.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** `CustomersModuleController`, `BackofficeCustomerService`, templates under `implementation/src/main/resources/templates/backoffice/customers/`, `BackofficeModule.CUSTOMERS_*`.
- **Guidance & Suggestions for the Implementer:**
  - Preserve existing customer CRUD endpoints and tests (`CustomersModuleControllerTest`, `BackofficeCustomerServiceTest`) while adding these extensions.
  - Handle deleted/anonymized accounts (`2026-12-19-ay3y`) cleanly in customer listings and linked order history.
- **Out of Scope:**
  - Displaying or editing plaintext customer passwords or unmasked payment card numbers.
