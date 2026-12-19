---
id: 2026-12-19-o2pl
type: feat
area: technical
status: open
priority: low
difficulty: medium
created: 2026-12-19
openspec_change: ""
specs: [backoffice-roles, backoffice-audit-log, backoffice-users]
related: [2026-12-19-8pkj, 2026-12-19-fsc1, 2026-12-19-tpul, 2026-12-19-nt4v, 2026-12-19-0ef4]
tags: [backoffice, security, api, mcp, credentials, tokens, rbac]
---

# Backoffice MCP & API Credential Management

## Context / Problem

Upcoming integrations rely on programmatic access via the Backoffice Control API (`2026-12-19-8pkj`), the Backoffice MCP Server (`2026-12-19-fsc1`), and the Public Storefront API (`2026-12-19-tpul`). Without a backoffice UI to issue, scope, rotate, and revoke credentials, operators would have to fall back to hardcoded config secrets or shared admin passwords.

## Expected Behavior / Acceptance Criteria

- [ ] **Credential Lifecycle Management:** Under `Security`, authorized System Admins can list, create, rename, rotate, expire, and revoke named API/MCP credentials, labeled by target surface (Backoffice API, Backoffice MCP, Public Storefront API).
- [ ] **Least-Privilege Scoping:** Each credential binds to explicit permissions/roles (reusing Backoffice RBAC for Backoffice API and MCP credentials) and optional restrictions such as allowed data locales, read-only vs. read-write mode, or expiration timestamp.
- [ ] **Secure Secret Handling:** Full credential secrets/tokens are generated cryptographically, displayed **exactly once** upon creation or rotation, and never retrievable or logged afterward. Only salted hashes and a non-sensitive prefix/identifier are persisted.
- [ ] **Zero-Downtime Rotation:** Supports rotating a credential with an optional grace period where old and new secrets briefly coexist before the old secret expires, plus immediate emergency revocation.
- [ ] **Usage Metadata:** Lists credential status (active, expiring soon, expired, revoked), created date/actor, expiration date, last-used timestamp, and last-used source metadata (without logging sensitive request payloads).
- [ ] **Soft References for Roles/Scopes:** Role bindings on credentials use soft references (`2026-12-19-nt4v`). If a referenced custom role is deleted or modified, the credential never crashes auth evaluation—missing role grants evaluate as no permission (fail-closed) and the credential is flagged on the Configuration Review Board.
- [ ] **Audit Logging, CSRF & UI Standards:** Logs creation, scope changes, rotation, revocation, and failed verification attempts (via `2026-12-19-0ef4`). Enforces CSRF protection, Security module RBAC, and `.agents/guides/backoffice-ui-patterns.md`.

## Attachments & Evidence

<!-- None -->

## Notes & References

- **Affected Files / Components:** `BackofficeModule` (new submodule under Security, e.g. `/backoffice/security/credentials`), `SecurityConfig`, credential entity/repository/service, authentication filters for API/MCP endpoints, audit log service.
- **Guidance & Suggestions for the Implementer:**
  - Use recognizable, prefix-tagged token formats (for example `bo_`, `mcp_`, `sf_`) so leaked tokens are easy to identify in logs or secret scanners without exposing the secret itself.
  - Ensure credentials bound to the Public Storefront API can never authenticate against Backoffice or MCP endpoints.
- **Out of Scope:**
  - OAuth2/OIDC external identity provider federation and implementing the API/MCP endpoints themselves (`2026-12-19-8pkj`, `2026-12-19-fsc1`, `2026-12-19-tpul`).
