---
id: 2026-12-19-tt2t
type: epic
area: business
status: open
priority: high
difficulty: hard
created: 2026-12-19
openspec_change: ""
specs: [storefront]
related: [2026-12-19-tpra, 2026-12-19-ct40, 2026-12-19-y8wk, 2026-12-19-phqq, 2026-12-19-bswa, 2026-12-19-nt4v]
tags: [catalog, ai-content, ai-images, product-data, multi-category, localization]
---

# Create a Safe, Cohesive AI-Generated Multi-Vertical Product Catalog & Imagery

## Context / Problem

The current demo store only sells posters, meaning every product shares essentially the same structure and variation attributes (such as size and finish). To make the demo store far more compelling and realistic for testing, showcasing, and feature development, we want a **stunning, interesting, and brand-safe new product catalog** spanning multiple distinct product verticals—such as **clothing/apparel, cosmetics, jewelry, and/or household/furniture**—so the store exercises genuinely different product types and attribute models.

All catalog data and product/category visuals should be created with AI, keeping imagery **safe, cohesive, and visually consistent** across all categories and topics, while retaining **large/high-resolution source images** so assets can be cropped or resized cleanly in the future. In addition, products should have **multiple images** (such as primary studio views, alternate angles, detail shots, and/or lifestyle/variant images) so future and redesigned **PLP** (e.g., secondary hover previews) and **PDP** (e.g., multi-image galleries and thumbnails) layouts have rich visual material to work with.

## Expected Behavior / Acceptance Criteria

- [ ] **Multi-Vertical Product Mix & Distinct Attributes:** The catalog spans several distinct product categories (for example, apparel, cosmetics, jewelry, and/or home/household items), where each product type uses realistic, domain-appropriate attributes and variants (e.g., apparel size/color, cosmetic shade/volume/scent, jewelry metal/length/ring size, furniture/household material/dimensions).
- [ ] **Engaging, Brand-Safe Catalog Data:** Product names, summaries, rich descriptions, categories, pricing, and SKUs are original, engaging, free of third-party trademarks or unsafe content, and available across all supported storefront locales (`en-US`, `de-DE`, `sv-SE`, `ja-JP`).
- [ ] **Consistent, Safe AI-Generated Imagery:** Every category and product (and variants where relevant) has crisp, brand-safe AI-generated images following a unified art direction (consistent lighting, framing, backdrop mood, and visual quality across topics—no watermarks, distorted artifacts, or trademarked logos).
- [ ] **Multiple Images per Product (PLP & PDP Ready):** Products include a cohesive set of multiple images (e.g., primary studio shot plus alternate angle, detail close-up, lifestyle context, or variant-specific visuals) with clear ordering/primary designation so PLP and PDP layouts can support galleries, thumbnails, and secondary image previews.
- [ ] **High-Resolution Source Images Preserved:** Large, uncropped (or generously framed) high-resolution master images are kept alongside derived storefront display sizes so future cropping, aspect-ratio adjustments, or zoom views do not require regenerating or upscaling assets.
- [ ] **End-to-End Storefront Compatibility:** The catalog loads cleanly into the shop and works across homepage, category browsing, attribute filtering, search, product detail variant selection, cart, and checkout without broken images, missing translations, or poster-only UI assumptions breaking the experience.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Start by picking a cohesive store identity/concept (for example, a curated modern lifestyle & boutique shop blending apparel, beauty/cosmetics, jewelry, and home objects) so the verticals feel intentional together.
  - Define a clear **visual style guide** (studio vs. editorial lighting, neutral/warm background palette, composition with breathing room around subjects for safe cropping, and content guardrails) before generating images so all verticals look like they belong to one unified brand.
  - Check how the storefront currently stores/serves original vs. derived image sizes and how it assumes "posters" in copy, variant selectors, and filters—introducing diverse attribute types may uncover small UI/catalog assumptions worth documenting or addressing cleanly.
  - Keep storefront-delivered image sizes web-friendly while preserving the large master originals cleanly for future cropping/re-export.
  - Plan a consistent multi-shot formula per product (for instance: clean front studio shot as primary for PLP, plus secondary lifestyle/angle and texture/detail shots for PLP hover and PDP galleries) while keeping all shots visually consistent for the same item.
  - Check how products currently reference images (single image fields vs. a multi-image collection/ordering) so PLP and PDP improvements can consume multiple images cleanly.
  - Keep the **legacy poster demo data** available alongside the new multi-vertical demo catalog so existing tests and demos continue to work cleanly while new multi-vertical presets—including a few deliberate incomplete/dangling references to showcase the Configuration Review Board (`2026-12-19-nt4v`)—can be seeded and reset repeatably.
