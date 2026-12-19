---
id: 2026-12-19-fsc1
type: feat
area: technical
status: open
priority: medium
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [backoffice-roles, backoffice-audit-log]
related: [2026-12-19-8pkj]
tags: [mcp, ai-tooling, backoffice, api, security, audit-log]
---

# MCP Server Layered on Top of the Backoffice API

## Context / Problem

Once Backoffice capabilities are accessible through a structured control API (`2026-12-19-8pkj`), AI assistants and operational agents still cannot easily discover and invoke those workflows safely without a standardized tool interface.

We want a **Model Context Protocol (MCP) server** built cleanly **on top of the Backoffice API** so authorized operators can inspect store state and perform Backoffice tasks through MCP-compatible clients—without bypassing API security, permissions, or audit controls.

## Expected Behavior / Acceptance Criteria

- [ ] **Layered Architecture:** The MCP server delegates exclusively to the Backoffice API (rather than reaching directly into repositories/databases), keeping business rules, validation, and permissions in one place.
- [ ] **Well-Designed MCP Tools & Resources:** Exposes clear, well-documented, strongly typed MCP tools/resources covering key Backoffice read and write operations with concise descriptions and helpful error feedback for AI clients.
- [ ] **Security, RBAC & Audit Attribution:** Every MCP call runs under authenticated Backoffice credentials, respects role-based permissions, and produces clear audit log entries (identifying both the acting user/credential and MCP context where helpful).
- [ ] **Guardrails for Sensitive/Destructive Actions:** Destructive or high-impact administrative operations (e.g., deleting entities, changing roles/security settings, bulk updates) include clear safety metadata/confirmation patterns and input bounds.
- [ ] **Verified End-to-End:** Automated tests verify MCP tool discovery, valid executions, permission denials, and error propagation from the Backoffice API.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Guidance & Suggestions for the Implementer:**
  - Research the latest MCP specification and transport options (e.g., Streamable HTTP / stdio depending on how clients connect to the Backoffice) and decide whether the MCP server runs embedded or alongside the app.
  - Keep tool granularity thoughtful for LLM usability—avoid exposing raw, noisy low-level endpoints if slightly higher-level task-oriented tools (while still backed by the Backoffice API) produce much better agent reliability.
  - Ensure credentials/tokens are never logged or leaked back in tool responses.
