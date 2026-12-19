---
id: 2026-12-19-tpra
type: feat
area: technical
status: open
priority: medium
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [storefront]
related: [2026-12-19-tt2t]
tags: [images, media-service, caching, performance, scalability, storefront]
---

# On-Demand Image Delivery Service with Self-Refreshing Cache

## Context / Problem

Maintaining multiple pre-rendered image sizes (small, medium, large, thumbnails, category variants) for every product and category creates unnecessary asset bloat and manual maintenance overhead—especially as storefront layouts evolve or new product catalogs are introduced.

Instead of pre-generating and storing fixed display variants, we want an **image service** (either embedded inside the application server or running as a separate service) that generates and serves the needed image sizes/displays on demand from high-resolution source images, backed by a fast, self-managing cache.

## Expected Behavior / Acceptance Criteria

- [ ] **Dynamic Sizing & Display Delivery:** Storefront pages (product grids, product details, zoom/lightbox views, cart/checkout thumbnails, category headers) request images via the image service rather than relying on manually maintained pre-sized copies.
- [ ] **Built-In Caching:** Transformed/resized images are cached so repeat requests are served fast without re-processing the source image every time.
- [ ] **Automatic Cache Refresh & Zero Manual Cleanup:** When a source image changes, updated variants are served automatically without manual cache clearing; stale entries and cache size are managed automatically without manual cleanup.
- [ ] **Thread-Safe & Scalable:** Concurrent requests—including simultaneous requests for the same uncached image variant—are handled safely with no corrupted files, race conditions, or excessive redundant processing, and the design scales cleanly under load.
- [ ] **Safe & Resilient:** Invalid requests, missing source images, or unsupported/abusive transformation parameters are handled safely and gracefully.
- [ ] **Verified Under Concurrency:** Automated tests verify correct transformations, automatic refresh on source image updates, and thread-safe behavior under concurrent access.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - **Deployment model:** Decide whether embedding the image service in the main application or running it as a dedicated service fits the project's architecture and scaling goals better, and document the trade-offs.
  - **Cache invalidation & HTTP caching:** Consider how source changes are detected automatically (e.g., content hashing, versioned URLs, or modification metadata) and how server-side caching works alongside browser/CDN cache headers.
  - **Concurrency & abuse protection:** Think about request coalescing/locking so multiple simultaneous cache misses don't duplicate heavy image work, bounding total cache disk/memory usage, and restricting allowed dimensions/presets to prevent resource-exhaustion attacks.
  - **Quality & formats:** Consider aspect-ratio handling/cropping, modern web formats (like WebP/AVIF negotiation or optimization), and keeping the existing master/source image workflow (`2026-12-19-tt2t`) intact.
