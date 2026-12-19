---
id: 2026-12-19-4vj0
type: feat
area: technical
status: open
priority: medium
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [storefront]
related: [2026-12-19-tpul]
tags: [ucp, agentic-commerce, protocol, api, storefront, checkout]
---

# Implement Universal Commerce Protocol (UCP) Support

## Context / Problem

Agentic commerce is evolving rapidly toward standardized protocols that allow external AI shopping agents and platforms to discover merchant capabilities, browse/query offers, build carts, and complete checkout consistently across stores—without custom per-merchant scraping or one-off integrations.

Alongside our existing WebMCP experiments and Storefront API (`2026-12-19-tpul`), we want to investigate and implement **Universal Commerce Protocol (UCP)** support in our store engine so UCP-compatible clients and agents can transact with our storefront cleanly and securely.

## Expected Behavior / Acceptance Criteria

- [ ] **Protocol Discovery & Alignment:** Research the official Universal Commerce Protocol (UCP) specification and document which UCP capabilities/profiles our store implements.
- [ ] **Standardized UCP Discovery & Commerce Flows:** Expose UCP-compliant discovery metadata and support the core UCP commerce lifecycle (such as capability discovery, catalog/item resolution, cart/checkout session management, and order completion) backed by our real store services.
- [ ] **Security, Validation & Payment Integrity:** Enforce proper request authentication/signing/validation per UCP guidelines, server-side price/tax/shipping calculation, and PCI-safe payment handling.
- [ ] **Compatibility with Storefront & Locales:** Works cleanly alongside existing storefront/API features, respecting site currency, locale, and real inventory/cart rules.
- [ ] **Protocol Conformance Tests:** Automated tests verify UCP discovery, happy-path transactions, and invalid/unauthorized request handling.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Start by reviewing the official UCP specification and current project WebMCP documentation (`specifications/doc/webmcp-integration.md`) to see how capabilities map onto our domain model.
  - Reuse the core storefront services (ideally aligned with `2026-12-19-tpul`) rather than duplicating cart, pricing, or checkout logic in UCP endpoints.
  - Pay close attention to trust, identity, payment delegation, idempotency, and abuse protection so automated UCP agents cannot bypass validation or pricing rules.
