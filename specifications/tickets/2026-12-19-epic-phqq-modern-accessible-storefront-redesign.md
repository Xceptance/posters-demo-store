---
id: 2026-12-19-phqq
type: epic
area: business
status: open
priority: medium
difficulty: very-hard
created: 2026-12-19
openspec_change: ""
specs: [storefront]
related: []
tags: [storefront, design, ui-ux, accessibility, responsive, bootstrap, htmx]
---

# Modern, Responsive, and Accessible Storefront Redesign

## Context / Problem

The current storefront UI feels dated and visually inconsistent across pages (homepage, catalog browsing, search, product details, cart, checkout, and customer account). Some flows were styled piecemeal over time, leading to uneven spacing, typography, component styling, and mobile/accessibility gaps.

We want to redesign the storefront so it looks clean, cohesive, and modern—yet tasteful and restrained ("not too fancy"), keeping the focus on the posters and a smooth shopping experience. The redesign must stay within the existing server-rendered **Bootstrap + HTMX** stack (custom design overrides are welcome, without introducing heavyweight frontend frameworks or extra build toolchains), prioritize **responsiveness** and **readability**, and treat **accessibility (a11y)** as a non-negotiable requirement.

## Expected Behavior / Acceptance Criteria

- [ ] **Cohesive, Modern Visual Language:** All storefront journeys (homepage, category/search browsing, product detail, cart/mini-cart, multi-step checkout, login/registration, account/order history, and error pages) share a consistent, modern, uncluttered visual design.
- [ ] **Stack Discipline:** Built cleanly on the existing Bootstrap + HTMX architecture using custom styling overrides rather than introducing new frontend frameworks or complex JS dependencies.
- [ ] **Responsive Across Viewports:** Every page and interactive element (navigation, filters, product grids, cart/checkout summaries, modals/drawers) works comfortably on mobile, tablet, and desktop screens without horizontal overflow or cramped controls.
- [ ] **Strong Readability:** Clear typographic hierarchy, comfortable line lengths, balanced whitespace, and clean visual separation—tested across all supported locales (`en-US`, `de-DE`, `sv-SE`, `ja-JP`, including longer German/Swedish words and Japanese characters).
- [ ] **Accessibility (a11y) Compliance:** Full keyboard operability with visible focus indicators, semantic HTML/landmarks/headings, properly labeled forms and accessible error announcements, sufficient color contrast, comfortable touch/click target sizes, and support for reduced-motion preferences.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Start with a holistic design & accessibility audit of the current storefront flows to spot visual inconsistencies, broken responsive states, and a11y barriers.
  - Define a lightweight visual system first (typography scale, spacing rhythm, color/contrast palette, button/card/form patterns) via Bootstrap overrides before updating individual pages, so pages feel unified rather than redesigned one-off.
  - Keep interactions progressive and predictable: dynamic updates (filters, pagination, mini-cart, cart updates, search suggestions) should remain fast, preserve focus/context cleanly, and degrade gracefully.
  - Consider splitting execution into logical design/spec increments (e.g., shell/navigation & design foundation, catalog & product discovery, cart & checkout, customer account) while keeping the overall visual direction consistent.
  - Verify the result with real keyboard-only navigation, mobile/desktop viewport testing, and accessibility inspection tools rather than relying on visual appearance alone.
- **Out of Scope:**
  - Redesigning the Backoffice UI (covered separately).
  - Changing core frontend stack away from Bootstrap + HTMX.
