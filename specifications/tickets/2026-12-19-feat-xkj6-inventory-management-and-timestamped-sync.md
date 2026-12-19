---
id: 2026-12-19-xkj6
type: feat
area: business
status: open
priority: high
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [storefront, shopping-cart]
related: [2026-12-19-y8wk, 2026-12-19-snc3, 2026-12-19-0v2e, 2026-12-19-nt4v]
tags: [inventory, stock, concurrency, warehouse-sync, storefront, cart, checkout]
---

# Concurrency-Safe Inventory Management, Future Availability & Timestamped Warehouse Sync

## Context / Problem

Although inventory structures exist in the data model, the storefront does not currently enforce stock limits or surface product availability—allowing unlimited quantities to be added to carts and ordered regardless of real supply.

We need full **inventory enforcement and availability display** that is **safe under concurrent load** and supports real-world warehouse operations: **current stock levels**, **future availability dates**, and **point-in-time ("as-of") stock imports**—for example, importing at 09:00 an inventory snapshot measured in the warehouse at 08:40 without losing track of orders placed in between.

## Expected Behavior / Acceptance Criteria

- [ ] **Storefront Availability Display:** Product pages (per variant/SKU) and cart/checkout clearly communicate stock status (e.g., in stock, low stock, out of stock, or available on a future date) and prevent adding or checking out unavailable quantities.
- [ ] **Concurrency-Safe Supply Enforcement:** Simultaneous cart updates and concurrent checkouts for the last remaining units are handled atomically/safely so total sold quantity never oversells available stock.
- [ ] **Future Availability Support:** Products/variants can define future stock availability (e.g., expected restock/launch date and incoming quantity), clearly shown to customers with well-defined rules on whether pre-ordering/backordering is permitted.
- [ ] **Point-in-Time ("As-Of") Warehouse Stock Updates:** Importing/updating stock levels accepts an effective snapshot timestamp (e.g., a 09:00 import carrying warehouse counts taken at 08:40) and accurately reconciles sales/allocations that occurred after that snapshot time so recent orders aren't double-counted or oversold.
- [ ] **Operational Visibility & Concurrency Tests:** Stock mutations are traceable, and automated tests—including multi-threaded concurrency tests and delayed-timestamp import scenarios—verify zero overselling and accurate net stock calculation.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Inspect the existing inventory entities/import setup first to see what foundations exist and where gaps remain.
  - Think carefully through the **08:40 snapshot imported at 09:00** scenario: how do you distinguish physical warehouse count at time *T* from orders/allocations recorded between *T* and *now*, and what about cancellations or out-of-order updates?
  - Decide on the reservation/deduction lifecycle (e.g., check on add-to-cart vs. short reservation vs. atomic check-and-decrement at order placement, and handling abandoned carts).
  - Consider how inventory interacts with bundles/sets (`2026-12-19-y8wk`) and clustered/multi-node execution (`2026-12-19-qnm2`).
  - **Scope Boundary:** This ticket owns the inventory domain model, concurrency-safe reservation/deduction logic, timestamped warehouse sync, and storefront availability; the Backoffice inventory UI is tracked separately in `2026-12-19-0v2e` (using soft references and Review Board checks from `2026-12-19-nt4v`).
