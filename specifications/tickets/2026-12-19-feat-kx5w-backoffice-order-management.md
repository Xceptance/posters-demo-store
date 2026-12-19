---
id: 2026-12-19-kx5w
type: feat
area: business
status: open
priority: high
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [backoffice-navigation, backoffice-audit-log]
related: [2026-12-19-bswa, 2026-12-19-nt4v, 2026-12-19-xu2i, 2026-12-19-pazg]
tags: [backoffice, orders, fulfillment, refunds, export]
---

# Backoffice Order Management

## Context / Problem

All routes under `/backoffice/orders` (`dashboard`, `list`, `export`) are currently placeholders. Staff handling customer service and fulfillment need a backoffice workspace to find orders, inspect what was actually purchased and charged, update order status, add internal notes, and export order records.

## Expected Behavior / Acceptance Criteria

- [ ] **Searchable Order List:** `/backoffice/orders/list` provides HTMX search and filtering by order number, customer name/email, order status, date range, and storefront locale/currency (`2026-12-19-bswa`), with pagination and sorting.
- [ ] **Immutable Order Detail View:** Shows full order snapshot details: line items, quantities, applied discounts/coupons, tax breakdown, shipping option and cost, currency/totals, billing and shipping addresses, payment status/summary (masked card info only), and the locale in which the order was placed.
- [ ] **Historical Integrity via Soft References:** Links to customer profiles and product pages use soft references (`2026-12-19-nt4v`). Deleting, anonymizing, or editing a customer or product never breaks rendering of past orders; missing links simply render the stored snapshot text without clickable dead ends.
- [ ] **Order Status Transitions:** Supports validated lifecycle updates (for example confirm, mark processing/shipped with optional tracking info, cancel, mark refunded) with clear confirmation dialogs for destructive transitions (cancel/refund) and full audit logging of actor, previous status, new status, and reason.
- [ ] **Internal Staff Notes:** Authorized order users can add timestamped internal notes visible only in the backoffice (never exposed to customers).
- [ ] **Order Export & Dashboard:** `/backoffice/orders/export` allows filtered CSV/JSON export; `/backoffice/orders/dashboard` displays core metrics (order counts by status, recent orders, revenue grouped by currency/locale).
- [ ] **Optional Customer Notification Hook:** Leaves clean hooks to trigger order status/confirmation emails via the shared email infrastructure (`2026-12-19-pazg`, `2026-12-19-hujh`) without blocking status updates if email delivery fails.
- [ ] **RBAC, CSRF & UI Standards:** Requires Orders module access, protects all mutations with CSRF tokens, and follows `.agents/guides/backoffice-ui-patterns.md`.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** `BackofficeModule.ORDERS`, `ORDERS_DASHBOARD`, `ORDERS_LIST`, `ORDERS_EXPORT`, order entities/repositories, new backoffice controllers/services/templates under `/backoffice/orders`.
- **Guidance & Suggestions for the Implementer:**
  - Never expose raw card numbers, CVVs, or internal auth tokens in order detail views or exports.
  - Keep currency totals grouped by currency rather than naively summing across currencies.
- **Out of Scope:**
  - Live external payment gateway capture/settlement APIs and carrier label printing.
