---
id: 2026-12-18-mp9i
type: feat
area: business
status: open
priority: low
created: 2026-12-18
openspec_change: ""
specs: []
related: []
tags: [catalog, markdown, content, security]
---

# Markdown rendering for product & content texts

## Context / Problem

Product descriptions and other editorial texts are rendered as plain text and do not support rich Markdown formatting (headings, lists, emphasis, links).

## Expected Behavior / Acceptance Criteria

- [ ] Approved Markdown syntax renders safely to HTML in product and editorial text fields.
- [ ] Rendered HTML is strictly sanitized against XSS before output.
- [ ] Dependencies (if any) are approved first and documented in `NOTICE.md` and `doc/3rd-party-licenses/`.

## Attachments & Evidence

*(None)*

## Notes & References

- **Origin:** Migrated from legacy `BUSINESS_BACKLOG.md` (`BUS-FEAT-6`).
- **OpenSpec (optional):** ...
- **Commits / PRs:** ...
