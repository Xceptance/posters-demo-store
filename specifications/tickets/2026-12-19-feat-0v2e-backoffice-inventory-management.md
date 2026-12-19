---
id: 2026-12-19-0v2e
type: feat
area: business
status: open
priority: high
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [backoffice-navigation, backoffice-audit-log]
related: [2026-12-19-bswa, 2026-12-19-nt4v, 2026-12-19-xkj6, 2026-12-19-upbw, 2026-12-19-mf3a]
tags: [backoffice, inventory, stock, availability, warehouse]
---

# Backoffice Inventory Management

## Context / Problem

There is currently no backoffice interface to inspect or adjust stock quantities, reservation counts, backorder settings, or future availability dates (`2026-12-19-xkj6`). Operations staff need a clear UI to monitor low-stock SKUs, perform audited manual corrections, and review warehouse sync timestamps.

## Expected Behavior / Acceptance Criteria

- [ ] **Inventory List & Filters:** New inventory view (under Catalog or its own module entry) listing per-SKU stock on hand, reserved/allocated quantity, available-to-sell, backorder/preorder status, future restock/availability date, and last-synced timestamp, with HTMX search and filters (low stock, out of stock, backorder, missing SKU link).
- [ ] **Manual Stock Adjustments:** Staff can adjust on-hand stock (absolute set or delta), toggle backorder/preorder/perpetual flags, and set/clear future availability dates with a mandatory reason code/note. Uses optimistic concurrency checks so simultaneous edits or checkouts do not silently overwrite stock (`2026-12-19-xkj6`).
- [ ] **Localized Availability Messages:** Custom availability labels/messages (for example "Ships in 2 weeks", "Pre-order") are editable in the active data-locale context (`2026-12-19-bswa`) with fallback to default locale wording.
- [ ] **Soft References & Default Policy:** Inventory records reference SKUs via soft reference (`2026-12-19-nt4v`). A product lacking an inventory record uses a configurable default availability policy instead of throwing an error, and orphaned inventory records (deleted/unknown SKU) or SKUs without inventory are surfaced on the Configuration Review Board.
- [ ] **Sync Status & Back-in-Stock Visibility:** Shows last timestamped warehouse sync result/errors (`2026-12-19-xkj6`) and, when `2026-12-19-upbw` is implemented, displays waiting back-in-stock subscriber count per SKU.
- [ ] **Audit Logging, CSRF & RBAC:** Every manual stock adjustment writes a full audit entry (actor, SKU, old value, new value, reason, timestamp). Protects mutations with CSRF tokens, enforces module RBAC, and follows `.agents/guides/backoffice-ui-patterns.md`.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** `BackofficeModule` (new Inventory submodule under Catalog or top-level module), inventory service/entities from `2026-12-19-xkj6`, backoffice inventory controllers/templates.
- **Guidance & Suggestions for the Implementer:**
  - Keep inventory adjustment history inspectable per SKU so staff can trace discrepancies back to either manual edits, orders, or sync runs.
  - Link from each SKU row directly to its product edit screen (`2026-12-19-mf3a`) when the SKU exists.
- **Out of Scope:**
  - Automated external ERP/WMS connector implementations (managed via API/sync contracts in `2026-12-19-xkj6` and `2026-12-19-8pkj`).
