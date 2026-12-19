---
id: 2026-12-19-ntws
type: feat
area: technical
status: open
priority: medium
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [storefront, backoffice-layout]
related: [2026-12-19-qnm2, 2026-12-19-tpra, 2026-12-19-fg6a, 2026-12-19-0ef4, 2026-12-19-8lrl]
tags: [observability, metrics, tracing, logging, opentelemetry, prometheus, grafana, performance]
---

# Observability, Metrics, Request Correlation IDs & Optional External OSS Stack

## Context / Problem

Because this store is used to learn programming, debugging, and testing (manual, automated, and load testing with and without AI), learners need clear visibility into what happens during a request—why something failed, where latency came from, and how caches or search perform.

At the same time, the app must stay simple to run standalone with **zero mandatory external infrastructure**. External observability tooling must be strictly optional.

## Expected Behavior / Acceptance Criteria

- [ ] **Standalone Built-In Defaults (Zero External Services):** Runs out of the box with no collector, Grafana, or Prometheus required.
- [ ] **Request Correlation IDs:** Assigns a correlation/trace ID to every HTTP request (accepting a safe inbound header when appropriate), includes it in server log lines (MDC), returns it in an HTTP response header, and displays it on storefront and backoffice error pages so testers can match UI errors directly to server logs.
- [ ] **Health & Core Metrics:** Exposes Spring Boot Actuator health/readiness endpoints and core runtime metrics covering HTTP request latency/status codes, JVM memory/GC, DB connection pool usage, image/application cache hit rates (when `2026-12-19-tpra` is present), and Lucene query/index timings (when `2026-12-19-fg6a` is present).
- [ ] **Optional External Open-Source Stack:** Provides an opt-in configuration (disabled by default, toggled via Spring profile/properties plus an optional Docker Compose profile/setup) to export metrics, traces, and/or logs to an open-source observability stack (for example OpenTelemetry OTLP to Prometheus + Grafana + Tempo/Jaeger, or a lightweight OSS all-in-one stack such as Grafana LGTM) with a starter dashboard suited for demo and load-testing sessions.
- [ ] **Graceful Degradation When Collector Is Unavailable:** When external export is enabled while the collector is stopped or unreachable, the store continues serving requests normally without blocking, leaking memory, or flooding logs with unbounded retry errors.
- [ ] **Security & PII Hygiene:** Never logs or emits PII, passwords, session cookies, API/MCP secrets, 2FA/OTP codes, or payment card data in logs, traces, or metric tags. Restricts non-public actuator/metrics endpoints appropriately so sensitive operational details are not exposed openly in production.
- [ ] **Documentation:** Includes concise setup instructions explaining the built-in endpoints/correlation IDs, how to turn the optional OSS stack on/off, and how to keep overhead minimal during baseline runs.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** Spring Boot logging config, request correlation filter/interceptor, error templates (storefront & backoffice), Actuator/Micrometer configuration, `SecurityConfig` (for actuator access), optional Docker Compose observability profile and starter dashboard files.
- **Guidance & Suggestions for the Implementer:**
  - Before adding any new Maven dependencies (such as `micrometer-registry-prometheus` or OpenTelemetry exporters), ask for explicit permission and document them in `NOTICE.md` and `doc/3rd-party-licenses/` per `AGENTS.md`.
  - Keep cardinality bounded on metric labels (never put raw user IDs, order numbers, search query text, or full dynamic URLs into metric tags).
  - Coordinate with clustering (`2026-12-19-qnm2`) so logs/metrics include a node/instance identifier when multiple instances run.
- **Out of Scope:**
  - Requiring external observability containers to boot or test the demo store.
  - Commercial SaaS APM integrations (Datadog, New Relic, Dynatrace) or paging/alert-routing workflows.
