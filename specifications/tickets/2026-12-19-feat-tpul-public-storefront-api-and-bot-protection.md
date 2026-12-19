---
id: 2026-12-19-tpul
type: feat
area: technical
status: open
priority: medium
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [storefront]
related: [2026-12-19-4vj0]
tags: [api, headless, storefront, security, bot-protection, rate-limiting]
---

# Public Storefront API for External Applications (with Bot & Abuse Protection)

## Context / Problem

Most storefront capabilities today are coupled to server-rendered HTML pages, with only a few narrow endpoints exposed for internal fragments or WebMCP. To enable building separate storefront clients—such as mobile apps, single-page frontends, or partner integrations—on top of our commerce engine, we need a clean, well-designed **Storefront API**.

Because a public commerce API is an attractive target for scraping, credential stuffing, inventory hoarding, and automated checkout abuse, strong security and bot-mitigation best practices are essential.

## Expected Behavior / Acceptance Criteria

- [ ] **End-to-End Storefront API Coverage:** External clients can perform core shopping workflows via API—catalog & category browsing, search, product/variant & pricing lookup, cart management, customer authentication/account actions, and checkout/order submission.
- [ ] **API Best Practices:** Consistent versioning, predictable request/response schemas, clear error contracts, proper HTTP semantics, locale/currency awareness, and browsable API documentation (e.g., OpenAPI).
- [ ] **Security & Authentication:** Safe auth/session/token handling for both guest and authenticated shoppers, strict input validation, CORS discipline, and no leakage of sensitive customer or payment data.
- [ ] **Bot & Abuse Protection:** Research and apply industry best practices against automated abuse—such as tiered rate limiting, throttling/quotas on sensitive endpoints (login, registration, search, cart/checkout), request size caps, and hooks/strategies for bot detection or challenge flows without blocking legitimate API clients.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Review existing `/api/v2/` endpoints to see what already exists and decide how to unify, version, and standardize the public contract.
  - Ensure business logic lives in reusable services rather than HTML controllers so both the Thymeleaf storefront and the Storefront API share the exact same rules.
  - Pay special attention to abuse vectors: account enumeration on login/register, brute-force attacks, automated cart creation/inventory locking, and scraping high-cost search queries.
