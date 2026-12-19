---
id: 2026-12-19-wo10
type: feat
area: business
status: open
priority: medium
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [backoffice-navigation, backoffice-audit-log]
related: [2026-12-19-tpra, 2026-12-19-bswa, 2026-12-19-nt4v, 2026-12-19-mf3a, 2026-12-19-roj8, 2026-12-19-pss3, 2026-12-19-tt2t]
tags: [backoffice, media, images, cache, localization, assets]
---

# Backoffice Media Library & Image Cache Management

## Context / Problem

Products (`2026-12-19-mf3a`), categories (`2026-12-19-roj8`), and Mini CMS content slots (`2026-12-19-pss3`) all need images, and the on-demand image service (`2026-12-19-tpra`) will serve resized/cached variants from preserved high-resolution originals (`2026-12-19-tt2t`). Without a backoffice media library, editors cannot upload, organize, reuse, localize alt text, or purge cached images.

## Expected Behavior / Acceptance Criteria

- [ ] **Upload & Asset Browser:** Authorized admins can upload images (with file type, size, and basic dimension validation), browse/search/filter assets by name or tag, inspect file metadata, and reuse existing assets from a picker inside product, category, and CMS editors.
- [ ] **Preserve High-Res Originals:** Uploads retain the original source asset separately from derived storefront thumbnails/sizes served via `2026-12-19-tpra`.
- [ ] **Localized Alt Text & Captions:** Asset alt text and captions are editable in the active data-locale context (`2026-12-19-bswa`), displaying inherited defaults and missing-translation flags.
- [ ] **Usage Inspection:** Asset detail view lists which products, categories, or CMS blocks currently reference the image.
- [ ] **Soft References & Safe Deletion:** Assets are linked via soft references (`2026-12-19-nt4v`). Deleting an asset never blocks on referencing products/slots; storefronts fall back to a clean placeholder image, and dangling media references appear on the Configuration Review Board.
- [ ] **Image Cache Refresh / Purge:** Provides controls to purge/refresh cached derived variants for a single asset or the full image cache (`2026-12-19-tpra`).
- [ ] **Security, Audit Logging & UI Standards:** Rejects unsupported/unsafe uploads (for example executable files or unsanitized SVGs), protects mutations with CSRF tokens, logs upload/edit/delete/purge events, enforces RBAC, and follows `.agents/guides/backoffice-ui-patterns.md`.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** `BackofficeModule` (Media / Assets submodule), storage abstraction and on-demand image cache from `2026-12-19-tpra`, backoffice controllers/templates, picker fragment reusable by `mf3a`, `roj8`, and `pss3`.
- **Guidance & Suggestions for the Implementer:**
  - Verify image content signatures (MIME/magic bytes), not just filename extensions, and store uploaded files outside executable classpath/template paths.
  - Keep the storage path pluggable (local filesystem for demo mode, cleanly swappable for object storage in clustered deployments per `2026-12-19-qnm2`).
- **Out of Scope:**
  - Built-in image cropping/retouching studio, video transcoding, and external CDN/DAM SaaS integrations.
