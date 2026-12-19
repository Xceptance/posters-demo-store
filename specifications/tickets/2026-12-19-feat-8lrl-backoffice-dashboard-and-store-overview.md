---
id: 2026-12-19-8lrl
type: feat
area: business
status: open
priority: medium
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [backoffice-layout, backoffice-navigation]
related: [2026-12-19-bswa, 2026-12-19-nt4v, 2026-12-19-kx5w, 2026-12-19-0v2e, 2026-12-19-0ef4]
tags: [backoffice, dashboard, kpis, monitoring, ux]
---

# Backoffice Dashboard & Store Overview

## Context / Problem

The `/backoffice/` landing page currently serves minimal placeholder content. Staff logging in need a concise, role-aware operational overview showing store health, recent orders and activity, low-stock alerts, unresolved Configuration Review Board findings, and quick links to common tasks.

## Expected Behavior / Acceptance Criteria

- [ ] **Role-Aware KPI Cards:** Displays summary widgets scoped to the logged-in admin's permitted modules (for example Orders: recent order count & revenue grouped by currency; Catalog/Inventory: active products, low-stock/out-of-stock SKUs; Customers: total & recent sign-ups; Security: recent failed logins or expiring API/MCP credentials). Restricted modules are never leaked to unauthorized roles.
- [ ] **Configuration Review Board Widget:** Shows counts of unresolved `error` and `warning` findings from the Configuration Review Board (`2026-12-19-nt4v`), filtered to the user's permitted modules, with a direct link to inspect and fix them.
- [ ] **Recent Activity Feed:** Lists the latest relevant entries from the expanded audit log (`2026-12-19-0ef4`) for permitted modules.
- [ ] **Data-Locale Filtering:** Respects the active data-locale context (`2026-12-19-bswa`) with a quick option to view `All Locales` where aggregate metrics make sense.
- [ ] **Graceful Degradation:** Each dashboard widget loads independently and degrades cleanly (showing a clear "Not available yet" or empty state) if a backing module or dataset has not been implemented or populated yet—one missing metric never breaks the landing page.
- [ ] **Quick Actions & UI Standards:** Includes quick links to frequent tasks (new product, orders list, review board, audit log) matching the user's role, following `.agents/guides/backoffice-ui-patterns.md`.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** `BackofficeController`, `implementation/src/main/resources/templates/backoffice/dashboard.html`, dashboard summary service aggregating read-only metrics across backoffice services.
- **Guidance & Suggestions for the Implementer:**
  - Never sum monetary totals across different currencies into one number; display revenue per currency.
  - Keep queries lightweight and cache/bound result sets so login redirect to `/backoffice/` remains fast.
- **Out of Scope:**
  - Customizable drag-and-drop widget layouts and historical BI charting/reporting suites.
