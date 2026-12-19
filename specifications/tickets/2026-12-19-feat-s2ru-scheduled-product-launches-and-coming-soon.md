---
id: 2026-12-19-s2ru
type: feat
area: business
status: open
priority: medium
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [storefront, backoffice-layout]
related: [2026-12-19-xkj6, 2026-12-19-6au0, 2026-12-19-upbw]
tags: [storefront, catalog, product-launches, scheduling, merchandising, backoffice]
---

# Scheduled Product Launches & "Coming Soon" Previews

## Context / Problem

Currently, every imported product is immediately live and purchasable on the storefront—merchants cannot schedule future product drops or build anticipation ahead of a release.

We want **scheduled product launches**: the ability to set a future launch date/time on products and choose whether they remain **hidden until launch** or appear as a **"Coming Soon" teaser** that shoppers can view (and optionally get notified about) without being able to purchase before go-live.

## Expected Behavior / Acceptance Criteria

- [ ] **Scheduled Launch Timestamp & Pre-Launch Mode:** Products can specify a launch date/time (with clear timezone semantics) and pre-launch behavior:
  - *Hidden before launch:* Excluded from homepage, category listings, search, suggestions, sitemaps, and direct product page access until launch time.
  - *"Coming Soon" preview:* Shown in catalog/PDP with a localized "Coming Soon" indicator and expected launch date, while Add to Cart / Checkout / API purchasing remain disabled until go-live.
- [ ] **Consistent Server-Side Enforcement:** Direct requests (UI, HTMX, or APIs) cannot add an unlaunched product to a cart or check it out before the scheduled launch time.
- [ ] **Automatic Go-Live Transition:** Once the launch time is reached, the product automatically becomes purchasable and visible in listings, search, and sitemaps without requiring an application restart or manual re-deploy.
- [ ] **Localized & Accessible UX:** "Coming Soon" badges, formatted launch dates/times, and disabled purchase states work across supported storefront locales (`en-US`, `de-DE`, `sv-SE`, `ja-JP`) and meet accessibility expectations.
- [ ] **Deterministic Time Testing:** Automated tests verify before-launch (hidden vs. preview), exact go-live transition, purchase blocking, and search visibility cleanly without relying on real-time sleeps.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Check every place products surface (homepage hero/carousel/featured, category grids, Lucene search & type-ahead, direct PDP links, cart/API endpoints, and future sitemaps `2026-12-19-6au0`) so unlaunched items don't accidentally leak through one channel.
  - Clarify how "Coming Soon" differs from "Out of Stock / Future Stock" (`2026-12-19-xkj6`)—a product might be scheduled for launch *and* allow launch notifications (`2026-12-19-upbw`).
  - Consider how Backoffice catalog management will configure and preview scheduled launches, and how search index visibility refreshes when a launch timestamp passes.
