---
id: 2026-12-19-w615
type: feat
area: business
status: open
priority: medium
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [storefront, order-history-presentation, backoffice-audit-log]
related: [2026-12-19-kx5w, 2026-12-19-xu2i, 2026-12-19-xkj6, 2026-12-19-pazg, 2026-12-19-hujh, 2026-12-19-pc8e, 2026-12-19-r9a4, 2026-12-19-nt4v]
tags: [storefront, orders, cancellation, oms, self-service]
---

# Storefront Self-Service Order Cancellation Within Configurable Window

## Context / Problem

Backoffice Order Management (`2026-12-19-kx5w`) will let staff cancel orders, and customers will be able to view their order history and status (`2026-12-19-xu2i`). Shoppers frequently catch mistakes right after ordering; letting them self-cancel within a short configurable window (before fulfillment starts) avoids unnecessary support load and completes the demo order lifecycle.

**Prerequisite:** Backoffice Order Management / OMS states and transitions (`2026-12-19-kx5w`) must be implemented first.

## Expected Behavior / Acceptance Criteria

- [ ] **Configurable Cancellation Window:** Storefront Properties (`2026-12-19-pc8e`) exposes an enable/disable toggle and cancellation window duration (for example 30 minutes after order placement), defaulting cleanly when unset.
- [ ] **Eligibility Enforcement (Window + OMS State):** The cancellation button only appears—and is strictly re-validated server-side—when the order is within the configured time window AND still in a cancellable pre-fulfillment OMS state (for example `placed` / `confirmed`, never `shipped`, `delivered`, or already `cancelled`).
- [ ] **Race-Condition Safety:** Uses atomic state/version checks so a customer cannot cancel simultaneously while a backoffice admin marks the order shipped (`2026-12-19-kx5w`). If the window expired or state changed, returns a clear localized message.
- [ ] **Customer Flow (Registered & Guest):** Registered customers can cancel from their order detail page with an optional reason and confirmation dialog; verified guest order lookup (`2026-12-19-xu2i`) may expose the same flow with strict ownership/token verification.
- [ ] **Inventory Release & OMS Audit Trail:** Transitions the order to `cancelled`, releases reserved inventory (`2026-12-19-xkj6`) when active, records the cancellation timestamp/actor/reason in OMS history (and audit log), and triggers a localized cancellation email via the shared email service (`2026-12-19-hujh`) without blocking cancellation if email fails.
- [ ] **Soft References, CSRF & Localization:** Uses soft references where applicable (`2026-12-19-nt4v`), enforces CSRF tokens on cancellation POST, and localizes UI copy and emails across supported storefront locales.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** Order lifecycle service from `2026-12-19-kx5w`, storefront order detail / guest lookup (`2026-12-19-xu2i`), Storefront Properties (`2026-12-19-pc8e`), inventory reservation release (`2026-12-19-xkj6`), email templates (`2026-12-19-hujh`, `2026-12-19-o7j8`).
- **Guidance & Suggestions for the Implementer:**
  - Trigger a simulated refund/void status update when payment was previously `approved` via `2026-12-19-ft9v`.
  - Keep post-shipment returns strictly in the separate Returns ticket (`2026-12-19-r9a4`).
- **Out of Scope:**
  - Partial line-item cancellation prior to shipment and post-delivery returns/RMAs (`2026-12-19-r9a4`).
