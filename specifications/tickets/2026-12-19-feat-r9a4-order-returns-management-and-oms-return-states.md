---
id: 2026-12-19-r9a4
type: feat
area: business
status: open
priority: medium
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [storefront, order-history-presentation, backoffice-navigation, backoffice-audit-log]
related: [2026-12-19-kx5w, 2026-12-19-w615, 2026-12-19-xu2i, 2026-12-19-xkj6, 2026-12-19-0v2e, 2026-12-19-pazg, 2026-12-19-hujh, 2026-12-19-bswa, 2026-12-19-nt4v]
tags: [storefront, backoffice, orders, returns, rma, oms, refunds]
---

# Order Returns Management (Storefront Requests & OMS Return States)

## Context / Problem

Pre-shipment cancellation is handled within a short window (`2026-12-19-w615`). After an order ships or is delivered, a realistic commerce demo still needs a full return (RMA) lifecycle spanning both explicit OMS order/item states and customer self-service return requests.

**Prerequisite:** Backoffice Order Management / OMS states and transitions (`2026-12-19-kx5w`) must be implemented first.

## Expected Behavior / Acceptance Criteria

- [ ] **Explicit OMS Return States:** Extends the order and line-item lifecycle with clear return states (`return-requested`, `return-approved`, `return-received`, `refunded`, `return-rejected`) supporting both full-order and partial line-item returns, plus an explicit allowed-transition map preventing invalid jumps.
- [ ] **Storefront Return Request Flow:** For eligible delivered orders within a configurable return window (set in Storefront Properties `2026-12-19-pc8e`), registered customers (and verified guest lookups if enabled per `2026-12-19-xu2i`) can select items/quantities, choose a localized return reason, add an optional note, and submit a return request.
- [ ] **Backoffice OMS Return Handling:** Adds a returns view/section inside `/backoffice/orders` where authorized order staff can inspect pending requests, approve or reject with a note, mark returned items as received, optionally restock eligible quantities via inventory (`2026-12-19-xkj6` / `2026-12-19-0v2e`), and record simulated refund completion with an exact refundable amount calculation.
- [ ] **Over-Return Prevention:** Enforces server-side checks that cumulative requested/approved/refunded quantities never exceed the originally ordered quantity per line item.
- [ ] **Localized Emails & History:** Displays return status timeline on both storefront order detail and backoffice order detail, and sends localized notification emails via the shared email infrastructure (`2026-12-19-hujh`) on request, approval/rejection, receipt, and refund—without failing the OMS transition if email delivery fails.
- [ ] **Soft References, Audit Logging & CSRF:** Keeps historical return/order snapshots readable via soft references (`2026-12-19-nt4v`) even if products or customer accounts are later modified/deleted, edits reason labels in the active data-locale context (`2026-12-19-bswa`), logs all OMS return actions to the audit log, enforces CSRF tokens and RBAC, and follows `.agents/guides/backoffice-ui-patterns.md`.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** Order/OMS state machine and controllers from `2026-12-19-kx5w`, storefront order history (`2026-12-19-xu2i`), inventory restock integration (`2026-12-19-xkj6`, `2026-12-19-0v2e`), Storefront Properties (`2026-12-19-pc8e`), shared email service (`2026-12-19-hujh`).
- **Guidance & Suggestions for the Implementer:**
  - Keep refund calculation explicit about currency rounding and how applied discounts/coupons affect partial line-item refunds (`2026-12-19-snc3`).
  - Document the full OMS state transition diagram in the OpenSpec design before coding both `2026-12-19-w615` and this ticket.
- **Out of Scope:**
  - Live carrier return-label generation, automated warehouse scanning, and live external PSP refund APIs.
