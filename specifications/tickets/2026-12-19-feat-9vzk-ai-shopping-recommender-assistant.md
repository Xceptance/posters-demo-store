---
id: 2026-12-19-9vzk
type: feat
area: business
status: open
priority: medium
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [storefront]
related: []
tags: [storefront, ai, recommender, search, comparison, security, guardrails]
---

# Add Domain-Restricted AI Shopping Recommender & Comparison Assistant

## Context / Problem

Shoppers visiting a storefront with growing product variety often want help narrowing down choices—asking what matches a room, gift idea, budget, or attribute preference, or comparing two or three candidate products to decide which fits best.

We want an **AI-powered shopping recommender (chat assistant)** that helps customers **find products, compare options, and verify whether items match their needs**. Rather than squeezing responses into a cramped overlay chat dialog, providing a **dedicated storefront page** allows the experience to cleanly format rich product previews, product imagery, attribute comparisons, and direct links to matching items.

Crucially, the assistant must **never turn into a generic open-ended chatbot**: strict domain boundaries, factual grounding in the real catalog, content safety, and abuse protection are mandatory.

## Expected Behavior / Acceptance Criteria

- [ ] **Dedicated Recommender Page & Rich Product Presentation:** Shoppers can open a dedicated storefront shopping-assistant page (reachable from storefront navigation/discovery) that formats recommendations with clear product previews, images, prices, comparison views, and links to product pages—rather than plain text inside a small overlay dialog.
- [ ] **Find, Compare & Match Recommendations:** Shoppers can describe what they are looking for in natural language, ask for recommendations, compare specific products on real attributes and pricing, and verify whether an item fits their criteria.
- [ ] **Grounded in Real Catalog Facts:** Every recommended or compared product, price, variant, and attribute comes from the actual store catalog; the assistant never invents non-existent products, prices, or policies and clearly says when nothing matches.
- [ ] **Strict Shopping-Only Scope:** Off-topic requests (general knowledge Q&A, coding, creative writing, unrelated tasks) are politely declined and steered back to finding, comparing, and evaluating products in this store.
- [ ] **Mandatory Safeguards & Safety:**
  - Defends against prompt injection, jailbreaks, and instruction/system-prompt extraction.
  - Filters or refuses unsafe, abusive, or inappropriate inputs and ensures safe, brand-appropriate responses.
  - Protects customer privacy and internal system details (never leaking other users' data, internal prompts, or stack internals).
- [ ] **Abuse & Cost Protection:** Enforces sensible guardrails against automated spam, flooding, oversized inputs, and runaway usage (e.g., rate/session limits), and degrades gracefully if the AI backend is disabled or unreachable.
- [ ] **Usable, Accessible & Multi-Locale UX:** Works cleanly across supported storefront locales (`en-US`, `de-DE`, `sv-SE`, `ja-JP`), stays responsive and accessible (keyboard-friendly, readable, clean focus/live updates), and includes automated tests covering both shopping workflows and adversarial/abuse scenarios.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Use the extra space of a dedicated page thoughtfully: pair conversational guidance with structured product cards, thumbnails, side-by-side comparison tables/cards, and helpful starter prompts so shoppers immediately see how to use it.
  - Ground the assistant via real catalog lookup/search rather than relying on unverified model output, and consider how it pairs with existing search and product attribute structures.
  - Design defense-in-depth safeguards rather than a single prompt instruction: input/output constraints, topic gating, strict tool/data access boundaries, rate limiting, and explicit configuration/kill-switch controls.
  - Test adversarial cases explicitly (prompt injection, off-topic prompts, empty/abusive/oversized payloads, rapid-fire requests, and unavailable AI provider behavior).
