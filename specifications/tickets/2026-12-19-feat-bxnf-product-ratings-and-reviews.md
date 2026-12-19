---
id: 2026-12-19-bxnf
type: feat
area: business
status: open
priority: low
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [storefront, backoffice-navigation, backoffice-audit-log]
related: [2026-12-19-bswa, 2026-12-19-nt4v, 2026-12-19-nhgq, 2026-12-19-fshd, 2026-12-19-mf3a, 2026-12-19-0ef4]
tags: [storefront, backoffice, reviews, ratings, pdp, moderation]
---

# Product Ratings & Reviews (Storefront & Backoffice Moderation)

## Context / Problem

Product ratings and customer reviews are a standard trust signal on modern e-commerce PDPs and PLPs. Adding them gives demos richer product detail pages, enables "Top Rated" sorting (`2026-12-19-nhgq`), and provides useful social-proof inputs for recommendations (`2026-12-19-fshd`).

## Expected Behavior / Acceptance Criteria

- [ ] **Storefront Review Submission:** Logged-in customers can submit a 1–5 star rating, title, and short review text on a PDP (with optional "Verified Purchase" badge when matched to a completed order). Prevents duplicate spam submissions per customer/product (or allows editing their own review) and escapes all user text against XSS.
- [ ] **Aggregate Rating Display:** PDPs show average star rating, review count, and paginated approved reviews; PLP tiles display compact star ratings and feed "Top Rated" sorting (`2026-12-19-nhgq`).
- [ ] **Backoffice Moderation Queue:** Authorized staff can view, filter (pending, approved, rejected, hidden, locale, product), approve, reject, or hide reviews inside the backoffice. New reviews default to pending (or configurable auto-publish mode).
- [ ] **Soft References & Account Deletion Safety:** Reviews reference products and customers via soft references (`2026-12-19-nt4v`). Deleting/anonymizing a customer account (`2026-12-19-ay3y`) preserves aggregate ratings with an anonymized author label; deleting a product never fails due to linked reviews.
- [ ] **Locale Tagging:** Stores the storefront locale on each review so shoppers can filter/prioritize reviews in their language while still seeing aggregate ratings (`2026-12-19-bswa`).
- [ ] **CSRF, Audit Logging & UI Standards:** Protects storefront submission and backoffice moderation actions with CSRF tokens, logs moderation actions to the audit log (`2026-12-19-0ef4`), and follows `.agents/guides/backoffice-ui-patterns.md` and storefront accessibility standards.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** New review entity/repository/service, PDP/PLP templates, sort integration (`2026-12-19-nhgq`), backoffice moderation controller/templates.
- **Guidance & Suggestions for the Implementer:**
  - Keep aggregate rating counts precomputed or cached per product so PLP grids and sorting stay fast under load tests.
  - Seed a handful of realistic multi-locale reviews as part of the new demo catalog epic (`2026-12-19-tt2t`) once this feature lands.
- **Out of Scope:**
  - Photo/video review uploads, review Q&A threads, helpfulness voting, and external review syndication widgets.
