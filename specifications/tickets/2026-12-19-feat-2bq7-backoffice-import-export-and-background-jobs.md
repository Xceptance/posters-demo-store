---
id: 2026-12-19-2bq7
type: feat
area: business
status: open
priority: medium
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [backoffice-navigation, backoffice-audit-log]
related: [2026-12-19-bswa, 2026-12-19-nt4v, 2026-12-19-roj8, 2026-12-19-mf3a, 2026-12-19-pvxb, 2026-12-19-0v2e, 2026-12-19-x33e, 2026-12-19-kx5w, 2026-12-19-0ef4]
tags: [backoffice, import-export, jobs, batch, csv, json]
---

# Backoffice Import / Export & Background Jobs

## Context / Problem

`BackofficeModule` already defines placeholder `Import / Export` routes under Catalog, Customers, Orders (`Export`), and Security, and timestamped inventory imports (`2026-12-19-xkj6`) also need a safe operational path. Without a shared import/export workflow and background job runner, bulk updates and data exports cannot run reliably without blocking HTTP requests or failing on load order.

## Expected Behavior / Acceptance Criteria

- [ ] **Unified Import / Export Workflows:** Replaces the placeholder `Import / Export` pages under Catalog (categories, products, pricebooks, inventory), Customers, Orders (export), and Security (non-secret role/config export) with domain-scoped CSV/JSON import and export tools.
- [ ] **Dry-Run Validation Preview:** Uploads can run in preview/validate mode before committing, reporting total rows, rows to create/update, warnings, and per-row validation errors without mutating live data.
- [ ] **Async Background Jobs View:** Long-running imports and exports execute asynchronously with a visible job history/status view (queued, running, completed, completed-with-warnings, failed), progress counts, timestamps, triggering actor, and downloadable error/result files.
- [ ] **Data-Locale Awareness:** Imports and exports respect the active data-locale context (`2026-12-19-bswa`) or explicit locale columns so multi-locale catalog/pricebook data round-trips cleanly.
- [ ] **Out-of-Order Imports via Soft References:** Imports honor soft references (`2026-12-19-nt4v`). Importing products before categories or customer groups before pricebooks succeeds with warnings rather than rolling back the batch; unresolved references are flagged on the Configuration Review Board.
- [ ] **Security, RBAC & Audit Logging:** Each job type requires the corresponding module's RBAC permission, never exports passwords, hashes, API/MCP secrets, 2FA secrets, or raw card numbers, validates uploaded file size/format, enforces CSRF protection, logs job start/completion to the expanded audit log (`2026-12-19-0ef4`), and follows `.agents/guides/backoffice-ui-patterns.md`.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** `BackofficeModule.CATALOG_IMPORT_EXPORT`, `CUSTOMERS_IMPORT_EXPORT`, `ORDERS_EXPORT`, `SECURITY_IMPORT_EXPORT`, new job runner/entity/repository and shared backoffice job status templates.
- **Guidance & Suggestions for the Implementer:**
  - Start with a clean pluggable handler interface per domain so Catalog, Customers, Orders, and Inventory plug into one shared job table, upload flow, and download endpoint.
  - Guard against CSV formula injection on exports and sanitize/bound downloaded filenames.
  - Keep job state DB-backed (not purely in-memory) so status survives restarts and works across clustered nodes (`2026-12-19-qnm2`).
- **Out of Scope:**
  - Scheduled external SFTP/webhook ETL pipelines and live ERP connectors.
