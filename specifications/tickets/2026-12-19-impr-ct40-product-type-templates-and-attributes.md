---
id: 2026-12-19-ct40
type: impr
area: technical
status: open
priority: medium
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [storefront]
related: [2026-12-19-tt2t, 2026-12-19-y8wk]
tags: [catalog, product-types, attributes, data-model, architecture, storefront]
---

# Rework Extensible Attributes into Consistent Product Type Templates

## Context / Problem

Currently, product and variation attributes are handled loosely without formal **product type templates**. While that works when every item in the shop is a poster with the same couple of options, it breaks down as soon as the store supports diverse product categories (such as apparel, cosmetics, jewelry, or furniture).

Without a template-driven attribute model, products of the same kind can easily drift—missing expected attributes, mixing inconsistent attribute names, or leaving the storefront and future Backoffice tools guessing which attributes apply to which product.

We want to **review and rework the extensible-attribute concept** so that we can define **product type templates** that enforce a fixed, consistent set of attributes for every product belonging to that type.

## Expected Behavior / Acceptance Criteria

- [ ] **Current Model Review:** Evaluate the existing attribute/variant design and document its gaps when supporting multiple distinct product types consistently.
- [ ] **Product Type Templates:** Define a clear concept of product types (e.g., Poster, Apparel, Cosmetics, Jewelry), where each product type specifies a fixed, consistent set of attributes.
- [ ] **Consistent Attribute Semantics:** Distinguish cleanly between attributes that define purchasable variants vs. descriptive/specification attributes, along with rules such as data types, allowed values/enums, required vs. optional flags, and whether values are localized.
- [ ] **Consistency Enforcement:** Products and their variants are validated against their assigned product type template (at import/creation/update time) so inconsistent or unapproved attribute drift is prevented.
- [ ] **Storefront & Discovery Compatibility:** The storefront product detail views, filters, and search work cleanly with template-driven attributes instead of assuming a single hardcoded attribute set.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Review the existing entity/catalog specifications and storefront code to see how attributes are currently modeled, imported, and rendered.
  - Think through how e-commerce platforms model Product Types / Attribute Sets: what should be shared across all products vs. owned by a specific product type, and how variants inherit or override values.
  - Consider lifecycle questions up front: what happens when a template evolves over time (adding an optional vs. required attribute, deprecating an attribute) without breaking existing catalog data or historical orders?
  - Keep future Backoffice product management and catalog import/export workflows in mind when designing the contract.
