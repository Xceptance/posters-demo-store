---
id: 2026-12-19-95k2
type: feat
area: business
status: open
priority: medium
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [backoffice-customers, storefront]
related: [2026-12-19-p0e5, 2026-12-19-snc3, 2026-12-19-x33e, 2026-12-19-nt4v]
tags: [customers, customer-groups, segmentation, pricing, promotions, backoffice, storefront]
---

# Static & Dynamic Rule-Based Customer Groups

## Context / Problem

Currently, all registered customers are treated identically—there is no way to segment customers into groups (such as VIPs, long-term members, or offer-sensitive shoppers) so downstream features like pricebooks (`2026-12-19-p0e5`) and promotions/discounts (`2026-12-19-snc3`) can offer tailored pricing or campaigns.

We want a **customer group capability** supporting both **static** assignments and **dynamic criteria-based groups**—evaluating signals such as **last order date**, **total order volume**, **membership duration**, and **sensitivity to offers**—with Backoffice management and clean integration hooks for pricing and promotions.

## Expected Behavior / Acceptance Criteria

- [ ] **Group Concept & Multi-Membership:** Named customer groups can be defined and enabled/disabled; a customer can belong to zero, one, or multiple groups simultaneously (and guest/anonymous visitors have clear default non-member semantics).
- [ ] **Static Group Assignment:** Authorized staff can manually assign or remove customers from static groups (and inspect group membership cleanly).
- [ ] **Dynamic Criteria-Based Groups:** Groups can be defined via rules combining customer and behavioral signals, including:
  - Last order date / recency (e.g., ordered within X days, or dormant/lapsed).
  - Total order volume (e.g., lifetime spend and/or order count, handling multi-currency or site-scoped orders consistently).
  - Membership tenure (how long the customer account has existed).
  - Sensitivity to offers (e.g., proportion of orders/items bought on promotion, with coupon, or during sales).
  - Extensible rule structure so additional criteria can be added later.
- [ ] **Predictable Evaluation & Privacy:** Dynamic group evaluation produces deterministic, performant results (whether evaluated live or cached/recalculated cleanly), and internal group names/segmentation rules are never leaked to storefront customers.
- [ ] **Backoffice Visibility & Control:** Backoffice provides clear views to manage groups, inspect matching/assigned customers, view a customer's active groups on their profile, and audit membership/rule changes under proper role permissions.
- [ ] **Downstream Integration Ready:** Exposes a clean capability for resolving a customer's active groups so pricebooks and promotion rules can target groups easily.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Explore existing customer profile and order history structures—some aggregate metrics (or order history queries) may already exist or be straightforward to compute cleanly.
  - Think carefully through tricky domain questions:
    - How should **total order volume** handle cancelled/returned orders or customers who placed orders in different currencies?
    - How do you define and measure **"sensitivity to offers"** cleanly before full promotion history exists (and once `2026-12-19-snc3` / `2026-12-19-p0e5` are active)?
    - Should dynamic groups evaluate on-demand (e.g., at login/cart calculation), via periodic recalculation, or a hybrid—and how does that behave in a clustered setup (`2026-12-19-qnm2`)?
    - What happens if an admin wants to pin or exclude a specific customer from a dynamic group?
  - **Scope Boundary:** This ticket owns the customer-group data model, dynamic rule evaluation, and storefront resolution; the Backoffice customer-group UI is tracked separately in `2026-12-19-x33e` (using soft references and Review Board checks from `2026-12-19-nt4v`).
