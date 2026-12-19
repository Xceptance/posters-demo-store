---
id: 2026-12-19-qnm2
type: impr
area: technical
status: open
priority: medium
difficulty: very-hard
created: 2026-12-19
openspec_change: ""
specs: [storefront]
related: [2026-12-19-tpra, 2026-12-19-xkj6]
tags: [clustering, scalability, architecture, sessions, search, caching, distributed]
---

# Enable Clustered Deployment & Horizontal Scaling of the Store Engine

## Context / Problem

The current application assumes a single running instance in several critical areas (such as in-process state, local search index files, local caches, startup tasks, and single-JVM coordination). Running multiple instances behind a load balancer today risks session/cart loss, stale or inconsistent search results, duplicate startup/scheduled work, and race conditions across nodes.

We want to re-architect and harden the store engine so it can **run reliably in a cluster** and **scale horizontally** across multiple concurrent instances.

## Expected Behavior / Acceptance Criteria

- [ ] **Single-Node Bottleneck Audit:** Identify and document every stateful, local-disk, or single-JVM assumption across the storefront, Backoffice, search, caching, session/cart, image handling, and background/startup tasks.
- [ ] **Stateless / Shared Session & Request Routing:** User sessions, shopping carts, checkout state, and CSRF/security tokens work seamlessly even when consecutive requests land on different cluster nodes (without relying strictly on sticky sessions for correctness).
- [ ] **Cluster-Consistent Search, Caches & Assets:** Search indexes, application caches, and media/image caches remain consistent across all nodes when catalog/data changes occur.
- [ ] **Safe Startup, Imports & Background Coordination:** Data initialization, scheduled jobs, and index builds do not corrupt shared state or duplicate side effects when multiple nodes boot or run concurrently.
- [ ] **Database & Concurrency Readiness:** Concurrent operations across nodes (checkout, order numbering, inventory updates, audit logs) remain safe and deadlock-free against a shared external database.
- [ ] **Cluster Verification & Operations:** Provide health/readiness probes, graceful shutdown behavior, and documented/automated multi-instance verification (e.g., running 2+ nodes behind a reverse proxy/load balancer).

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Audit every piece of local state before picking tools: in-memory HTTP sessions, local embedded DB vs. shared DB, local filesystem Lucene index directories, in-memory caches, rate limiters, and startup data seeding.
  - Evaluate practical clustering strategies for each layer (e.g., shared session store, distributed vs. shared/replicated search index, distributed locking or leader election for startup/scheduled jobs, shared/object storage or node-safe caching for images).
  - Test failure and concurrency scenarios explicitly: simultaneous node startup on a fresh DB, rolling restarts, round-robin requests mid-checkout, and concurrent writes across nodes.
