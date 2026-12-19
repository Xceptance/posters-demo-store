# Git-Native Ticket Tracking (`specifications/tickets/`)

Lightweight, merge-friendly defect, feature, improvement, and task tracking stored directly in Git as one Markdown file per topic.

## Core Principles

1. **One file per ticket:** Every ticket lives in its own Markdown file directly under `specifications/tickets/` (flat layout).
2. **Chronological & collision-free filenames:** Files sort naturally by creation date and never collide across parallel branches or agents.
3. **Immutable file paths:** Never move tickets between `open/` and `closed/` folders. Track lifecycle in YAML frontmatter (`status`) so relative links from OpenSpec specs, proposals, and commits never break.
4. **No shared index file:** Never maintain a hand-edited `INDEX.md` or `BACKLOG.md` that causes merge conflicts across branches. Query tickets dynamically with `rg` or the `ticket-management` agent skill.

---

## Filename & ID Convention

```text
specifications/tickets/YYYY-MM-DD-<type>-<4char>-<kebab-slug>.md
```

Examples:
- `specifications/tickets/2026-12-07-bug-a3f9-checkout-tax-rounding.md`
- `specifications/tickets/2026-12-07-feat-7k2m-storefront-password-change.md`
- `specifications/tickets/2026-12-09-impr-9c1e-search-pagination-styling.md`
- `specifications/tickets/2026-12-10-task-3b8d-catalog-import-finishes.md`

- **`YYYY-MM-DD`**: Creation date in ISO format.
- **`<type>`**: One of `bug`, `feat`, `impr`, `task`, `epic`.
- **`<4char>`**: 4 random lowercase alphanumeric characters (`[a-z0-9]{4}`), e.g.:
  ```bash
  LC_ALL=C tr -dc 'a-z0-9' < /dev/urandom | head -c 4
  ```
- **`<kebab-slug>`**: Short lowercase kebab-case summary.
- **Frontmatter `id`**: `YYYY-MM-DD-<4char>` (omits `<type>` so reclassifying `type:` in frontmatter does not create an ID mismatch or require renaming the file).

---

## Frontmatter Schema & Lifecycle

Copy [`TEMPLATE.md`](TEMPLATE.md) when creating a ticket.

| Field | Values / Format | Notes |
| :--- | :--- | :--- |
| `id` | `YYYY-MM-DD-xxxx` | Immutable unique ticket ID |
| `type` | `bug` \| `feat` \| `impr` \| `task` \| `epic` | Matches initial filename `<type>` |
| `area` | `business` \| `technical` | Optional domain classification |
| `status` | `open` \| `triaged` \| `in-progress` \| `blocked` \| `done` \| `cancelled` | Lifecycle state |
| `priority` | `critical` \| `high` \| `medium` \| `low` | Triage priority |
| `difficulty` | `trivial` \| `easy` \| `medium` \| `hard` \| `very-hard` | Optional; how complicated the topic is perceived to be |
| `created` | `YYYY-MM-DD` | Creation date |
| `openspec_change` | `""` or `<change-name>` | Optional OpenSpec change name |
| `specs` | `[]` or `[capability, ...]` | Optional `specifications/openspec/specs/<capability>` names |
| `related` | `[]` or `[YYYY-MM-DD-xxxx, ...]` | Optional related ticket IDs |
| `tags` | `[]` or `[tag, ...]` | Free-form labels |

**Status lifecycle:** `open` -> `triaged` -> `in-progress` (or `blocked`) -> `done` / `cancelled`.

---

## Screenshots & Pasted Artifacts

- **Do NOT embed base64 image data URIs** inside Markdown files (they bloat Git history, break diffs, and consume LLM context).
- Store screenshots, HAR files, or large logs on demand in a per-ticket asset directory named after the ticket's filename stem (`<ticket-stem>` = filename without `.md`):
  ```text
  specifications/tickets/
    2026-12-07-bug-a3f9-checkout-tax-rounding.md
    assets/
      2026-12-07-bug-a3f9-checkout-tax-rounding/
        screenshot-1.png
        stacktrace.log
  ```
- Reference assets using relative Markdown links:
  ```markdown
  ![Tax calculation mismatch](assets/2026-12-07-bug-a3f9-checkout-tax-rounding/screenshot-1.png)
  ```
- Keep short logs, stack snippets, or JSON payloads inline inside fenced code blocks.
- When a user shares or pastes a screenshot/file to an AI agent, the agent copies it into `specifications/tickets/assets/<ticket-stem>/` and inserts the relative Markdown link.

---

## Optional OpenSpec Integration

Small fixes and chores do **not** require an OpenSpec change (`openspec_change: ""`). When a ticket is planned or implemented through OpenSpec:

1. **Ticket -> OpenSpec:** Set `openspec_change: <change-name>` and `status: in-progress` in the ticket frontmatter.
2. **OpenSpec -> Ticket:** In `specifications/openspec/changes/<change-name>/proposal.md`, list addressed ticket IDs with relative links, e.g.:
   ```markdown
   Addresses: [2026-12-07-a3f9](../../../tickets/2026-12-07-bug-a3f9-checkout-tax-rounding.md)
   ```
3. **Close-out:** When the OpenSpec change is archived (or a direct non-OpenSpec fix is completed), set `status: done` in the referenced ticket(s) and keep `openspec_change` for traceability.

---

## Quick Query Examples

Exclude `README.md` and `TEMPLATE.md` when querying `specifications/tickets/*.md`:

```bash
# List all open or in-progress tickets
rg -n '^status:\s*(open|triaged|in-progress|blocked)\b' specifications/tickets/ -g '!README.md' -g '!TEMPLATE.md'

# Filter by priority, difficulty, or type
rg -n '^priority:\s*(critical|high)\b' specifications/tickets/ -g '!README.md' -g '!TEMPLATE.md'
rg -n '^difficulty:\s*(hard|very-hard)\b' specifications/tickets/ -g '!README.md' -g '!TEMPLATE.md'
rg -n '^type:\s*bug\b' specifications/tickets/ -g '!README.md' -g '!TEMPLATE.md'

# Find tickets linked to an OpenSpec change
rg -n '^openspec_change:\s*.+' specifications/tickets/ -g '!README.md' -g '!TEMPLATE.md'
```
