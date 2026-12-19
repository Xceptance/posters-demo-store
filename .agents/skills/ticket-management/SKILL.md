---
name: ticket-management
description: Create, list, triage, update, and link Git-native single-file tickets in specifications/tickets/, including saving screenshots/attachments and optional OpenSpec handoff.
license: MIT
metadata:
  author: Xceptance
  version: "1.0"
---

# Ticket Management (`specifications/tickets/`)

Manage Git-native, single-file tickets under `specifications/tickets/` using chronological, collision-free Markdown files with YAML frontmatter. See `specifications/tickets/README.md` and `specifications/tickets/TEMPLATE.md` for the canonical layout and schema.

---

## Canonical Naming & Schema

- **Filename:** `specifications/tickets/YYYY-MM-DD-<type>-<4char>-<kebab-slug>.md`
  - `<type>`: `bug` | `feat` | `impr` | `task` | `epic`
  - `<4char>`: 4 random lowercase alphanumeric characters (`[a-z0-9]{4}`)
  - `<kebab-slug>`: short lowercase kebab-case summary
- **Frontmatter `id`:** `YYYY-MM-DD-<4char>` (omits `<type>` so reclassifying `type` never invalidates the ID or breaks file links).
- **Frontmatter fields:**
  - `id`: `YYYY-MM-DD-xxxx`
  - `type`: `bug` | `feat` | `impr` | `task` | `epic`
  - `area`: `business` | `technical` (optional)
  - `status`: `open` | `triaged` | `in-progress` | `blocked` | `done` | `cancelled`
  - `priority`: `critical` | `high` | `medium` | `low`
  - `difficulty`: `trivial` | `easy` | `medium` | `hard` | `very-hard` (optional — user's perceived complexity)
  - `created`: `YYYY-MM-DD`
  - `openspec_change`: `""` or `<change-name>` (optional)
  - `specs`: `[]` or `[capability, ...]` (optional)
  - `related`: `[]` or `[YYYY-MM-DD-xxxx, ...]` (optional)
  - `tags`: `[]`

---

## 1. Create a Ticket

1. **Infer first & check duplicates:**
   - Derive title, `type` (`bug`, `feat`, `impr`, `task`, or `epic`), optional `area` (`business` or `technical`), `priority` (`critical`, `high`, `medium`, `low`; default `medium`), optional `difficulty` (`trivial`, `easy`, `medium`, `hard`, or `very-hard` — how complicated the user thinks the topic is; omit or leave `medium` when unassessed), `specs`, `tags`, and affected code/files from the user's message, screenshots/logs, and a quick read-only codebase inspection.
   - Scan existing `specifications/tickets/*.md` (excluding `README.md` and `TEMPLATE.md`) for potential duplicates or related tickets.
2. **Check minimum intel by type:**
   - **`bug`:** Actual vs. expected behavior, reproduction steps (screen, role, data/environment), and optional screenshot/error log.
   - **`feat` / `impr`:** Problem/goal (who & why), concrete acceptance criteria, and key constraints or out-of-scope boundaries.
   - **`task` / `epic`:** Objective, scope, and completion criteria.
3. **Ask only for genuine gaps (adaptive intake):**
   - When the user's message does not already make the scope clear (especially for `feat`, `impr`, `task`, and `epic`), ask whether this should be a **business ticket** (problem, goal, and outcome-focused acceptance criteria without technical design) or a **full-fledged idea with technical details** (including affected components, constraints, implementation notes, and API/data considerations). Adjust the ticket depth and `area` (`business` or `technical`) to match.
   - If enough detail is already provided (or inferable from context), skip asking and move straight to drafting.
   - If critical intel is missing, ask **at most 1 short round of 1–3 focused questions** (including the business vs. technical-detail question when unclear) — never ask for metadata the agent can infer (`type`, `tags`, `specs`, affected files).
   - **Quick-capture escape hatch:** If the user asks to just file it quickly (or skips answering), proceed immediately with `status: open` and record any unresolved questions under `## Notes & References`.
4. **Generate unique ID and path:**
   - Use today's ISO date (`YYYY-MM-DD`) and generate 4 random lowercase alphanumeric characters:
     ```bash
     LC_ALL=C tr -dc 'a-z0-9' < /dev/urandom | head -c 4
     ```
   - Verify no existing file in `specifications/tickets/` already contains `YYYY-MM-DD-<4char>` or `-<4char>-`.
   - Construct `specifications/tickets/YYYY-MM-DD-<type>-<4char>-<kebab-slug>.md` using `specifications/tickets/TEMPLATE.md` as the structure.
5. **Handle screenshots and pasted artifacts:**
   - If the user attached or pasted screenshots, images, HAR files, or large logs, create `specifications/tickets/assets/<ticket-stem>/` (where `<ticket-stem>` is the filename without `.md`) and save/copy each file there with a clean descriptive filename (e.g. `screenshot-1.png`, `stacktrace.log`).
   - Insert relative Markdown links inside `## Attachments & Evidence`:
     - Images: `![Descriptive caption](assets/<ticket-stem>/screenshot-1.png)`
     - Other files: `[stacktrace.log](assets/<ticket-stem>/stacktrace.log)`
   - Put short logs, stack traces, or JSON snippets inline inside fenced code blocks.
   - **Never** embed base64 image data URIs inside Markdown files.
6. **Unslop round:** Before presenting the draft, run an `unslop` pass (`balanced` level; use the `unslop` skill if available) over the ticket prose. Strip AI filler, hedging stacks, stock vocabulary, tricolon padding, and bullet-soup. Keep technical terms, file paths, errors, code blocks, and acceptance criteria exact. Never invent details to smooth the text; list anything unverified or unresolved under `## Notes & References`.
7. **Draft & approval gate:** Follow `AGENTS.md` ("Confirm First") — present a concise draft (filename, frontmatter, summary, acceptance criteria, and any attachments to save) and write the file once approved (unless the user already explicitly approved writing it).

---

## 2. List & Filter Tickets

1. Scan `specifications/tickets/*.md` while **explicitly excluding `specifications/tickets/README.md` and `specifications/tickets/TEMPLATE.md`** (e.g. `rg -n '^status:' specifications/tickets/ -g '!README.md' -g '!TEMPLATE.md'`).
2. Filter in memory or via `rg` by frontmatter attributes (`status`, `type`, `priority`, `difficulty`, `area`, `openspec_change`, `specs`, `tags`).
3. Present results in a concise Markdown table sorted chronologically (or by priority when requested), with columns such as `ID`, `Type`, `Priority`, `Difficulty`, `Status`, `Title`, and clickable `file://` links.

---

## 3. Triage / Update / Close a Ticket

1. Read the target ticket file in `specifications/tickets/`.
2. Update YAML frontmatter fields (`status`, `priority`, `difficulty`, `type`, `area`, `openspec_change`, `specs`, `related`, `tags`) **in place**.
3. **Never rename or move the file** when changing `status` or reclassifying `type` (keeping paths immutable preserves all links from OpenSpec and commit messages).
4. When closing a ticket (`status: done` or `status: cancelled`), add brief resolution notes, verification summary, or commit/PR references under `## Notes & References`.

---

## 4. Optional OpenSpec Handoff (Plan a Fix / Feature)

1. When the user decides to plan or implement a ticket using OpenSpec:
   - Read the ticket file and inspect any linked files under `specifications/tickets/assets/<ticket-stem>/`.
   - Follow the existing `openspec-propose` or `openspec-new-change` workflow **without modifying any files under `.agents/skills/openspec*`**.
2. Cross-link bidirectionally:
   - Ensure `specifications/openspec/changes/<change-name>/proposal.md` cites the ticket ID and relative path:
     `Addresses: [YYYY-MM-DD-xxxx](../../../tickets/YYYY-MM-DD-<type>-xxxx-<slug>.md)`
   - Update the ticket's frontmatter to set `openspec_change: <change-name>` and `status: in-progress`.
3. Close-out:
   - When the OpenSpec change is archived (or when a direct non-OpenSpec fix is completed), update the linked ticket's frontmatter to `status: done` and record the completion note under `## Notes & References`.

---

## 5. Guardrails

- **Never** create or update a shared `INDEX.md`, `BACKLOG.md`, or summary table file inside `specifications/tickets/`.
- **Never** move tickets into `open/`, `closed/`, or type subdirectories.
- **Never** embed base64 images or binary blobs inside `.md` files.
- **Never** create an empty `specifications/tickets/assets/` folder when a ticket has no external attachments.
- **Never** modify `.agents/skills/openspec*` files.
