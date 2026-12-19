---
id: 2026-12-19-9o47
type: bug
area: business
status: open
priority: low
difficulty: trivial
created: 2026-12-19
openspec_change: ""
specs: [storefront]
related: [2026-12-19-ot9k]
tags: [bug, homepage, navigation, links, storefront]
---

# Homepage "Show All" Button and Sale Carousel Banners Are Dead Links

## Context / Problem

On the storefront homepage, clicking the **"Show All"** button below the trending products grid—or clicking either of the announcement links in the top **sale/shipping carousel**—does nothing useful because all of them link to `#` (jumping back to the top of the page).

## Expected Behavior / Acceptance Criteria

- [ ] **Actual vs. Expected:**
  - *Actual:* Clicking "Show All" or the top sale/shipping carousel items navigates to `#` instead of a real catalog, category, or informational destination.
  - *Expected:* "Show All" takes shoppers to a real full-catalog / browse-all view (or meaningful catalog destination), and promo carousel banners either link to real, relevant destinations or render cleanly as non-broken announcements without dead `#` links.
- [ ] **Localized & Clean Navigation:** Targets respect the active storefront locale and never leave dead `#` anchors on interactive storefront CTAs.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Decide what the best destination for "Show All" is (e.g., an "All Products" catalog listing supporting filtering/pagination/sorting vs. a top category).
  - Also check if any other storefront CTAs or navigation items use dead `#` hrefs.
