# KubeMC Console

Admin surface for **KubeMC** — a Kubernetes-native platform for managing
Minecraft servers. The Console is the half operators interact with:

- **`frontend/`** — Nuxt 4 + Vue 3 SPA (TypeScript, FSD). Talks to the
  backend over GraphQL (urql + `graphql-ws`). Thin Nitro BFF handles
  Keycloak OIDC + PKCE; everything else is static.
- **`backend/`** — Quarkus 3 (Java 17) GraphQL API. DDD layout with
  bounded contexts per CRD family (`server`, `proxy`, `world`, `user`, …).

The broader KubeMC product also includes the operator and several support
services that live in sibling directories of this repo's parent.

## Repo layout

```
console/
├── frontend/        # Nuxt 4 SPA + Nitro auth BFF
├── backend/         # Quarkus GraphQL API
├── Makefile         # cross-stack orchestrator
├── pnpm-workspace.yaml
└── README.md        # you are here
```

Each subproject keeps its own `README.md`, `.claude/CLAUDE.md`, and
tooling config. Cross-cutting commands go through the root `Makefile`.

## Prerequisites

- **Node.js** — version pinned in `frontend/.nvmrc` (currently 24.15.0).
  Install with `nvm install && nvm use` from inside `frontend/`.
- **pnpm** — `10.29.3` (pinned in `frontend/package.json#packageManager`).
- **JDK 17** — the backend ships a Maven wrapper (`backend/mvnw`); no
  global Maven install required.

## Quick start

```
make install                     # pnpm install + backend hook setup
make dev-frontend                # http://localhost:3000
make dev-backend                 # http://localhost:8080/q/graphql-ui
```

Run the two dev servers in separate terminals. The SPA points at the
backend's GraphQL endpoint; configure overrides via frontend env vars
(see `frontend/.env.example` once it's populated).

## Common tasks

| Intent                 | `make` target       | Underlying command                                |
| ---------------------- | ------------------- | ------------------------------------------------- |
| Install everything     | `install`           | `pnpm install` + `cd backend && ./mvnw initialize`|
| Run frontend dev       | `dev-frontend`      | `pnpm -C frontend dev`                            |
| Run backend dev        | `dev-backend`       | `cd backend && ./mvnw quarkus:dev`                |
| Build both             | `build`             | frontend `nuxt build` + backend `mvn package`     |
| Test both              | `test`              | Vitest + Surefire                                 |
| Lint / format gate     | `lint`              | ESLint/Prettier + formatter/impsort/enforcer      |
| Clean artifacts        | `clean`             | remove `.nuxt`, `.output`, `target/`              |

Direct commands inside each subdir still work — the Makefile is a
convenience, not a wrapper.

## Git hooks

Hooks are orchestrated by [Lefthook](https://lefthook.dev) via a single
`lefthook.yml` at the repo root. `make install` runs `lefthook install`
once and writes shims to `.git/hooks/`.

Each job is scoped to its side via `root:` and `glob:`, so:

- Frontend-only commits run prettier / eslint / typecheck / fsd.
- Backend-only commits run the Maven gate
  (`formatter:validate impsort:check enforcer:enforce` + architecture
  tests).
- Commits touching only root files (README, Makefile) skip both gates.
- `commit-msg` always runs commitlint.

If hooks ever misbehave, `git commit --no-verify` bypasses them for one
commit; `make hooks-install` re-installs.

## Architecture

- Frontend architecture + FSD rules: `frontend/.claude/CLAUDE.md`
  (full rationale in `frontend/docs/CONSOLE_FRONTEND_ARCHITECTURE.md`).
- Backend DDD layout + dev toolchain: `backend/.claude/CLAUDE.md` and
  `backend/.claude/TOOLING.md`.
- Operator/product-level docs live outside this repo in
  `../operator/docs/`.

## History / provenance

This repo was created on 2026-04-23 by merging two previously separate
repositories:

- `console-frontend` (HEAD `94bfd9e`) → `frontend/`
- `console-backend` (HEAD `05e7498`) → `backend/`

Imported via `git subtree add`, so `git log frontend/` and
`git log backend/` both show their pre-merge history. The old
directories are kept alongside this repo as `console-frontend.old` and
`console-backend.old` for a safety period.
