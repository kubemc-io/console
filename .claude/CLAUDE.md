# CLAUDE.md — KubeMC Console Frontend

Compact reference for working on the **Console Frontend**. Full rationale
lives in `CONSOLE_FRONTEND_ARCHITECTURE.md`. Domain model lives in
`OPERATOR_ARCHITECTURE.md`.

---

## Project

**KubeMC** — Kubernetes-native platform for managing Minecraft servers
and proxies. Two main parts: **Operator** (Quarkus/Java) and **Console**
(Frontend + Backend).

This document is about the **Console Frontend only**.

- Admin-only tool, always behind Keycloak/OIDC.
- SPA (`ssr: false`). Nitro runs only as a thin auth BFF.
- Frontend talks to Console Backend (Quarkus) directly via GraphQL.

---

## Stack

| Concern        | Choice                               |
| -------------- | ------------------------------------ |
| Framework      | Nuxt 4                               |
| UI             | Vue 3 + Nuxt UI 4                    |
| Language       | TypeScript (strict)                  |
| Rendering      | SPA (`ssr: false`)                   |
| API            | GraphQL via **urql** + `graphql-ws`  |
| Codegen        | `@graphql-codegen/client-preset`     |
| Architecture   | **Feature-Sliced Design (FSD)**      |
| State (server) | urql document cache                  |
| State (UI)     | Pinia                                |
| Auth           | Keycloak (OIDC + PKCE) via Nitro BFF |
| Lint           | ESLint + Steiger (FSD)               |
| Test           | Vitest + Vue Test Utils + Playwright |

---

## FSD Layers

Import direction is **strictly one-way**:

```
app → pages → widgets → features → entities → shared
```

- A layer imports only from layers **below** it.
- **Slices within the same layer never import each other.** Composition
  happens one layer up.
- Every slice exposes **one `index.ts`** (Public API). Deep imports are
  forbidden.

### What goes where

| Layer      | Contains                                                                                                                                         |
| ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `app`      | Root component, layouts, middleware, plugins (urql, pinia). Lives **directly in `app/`** — no nested `app/app/`.                                 |
| `pages`    | Route files. Thin. `<script setup>` under 50 lines. Delegates to widgets.                                                                        |
| `widgets`  | Self-contained UI blocks composing features + entities.                                                                                          |
| `features` | User-initiated actions (mutations + their UI).                                                                                                   |
| `entities` | Domain objects mapped from operator bounded contexts. Queries, subscriptions, fragments, pure domain logic, presentational UI. **No mutations.** |
| `shared`   | Framework/utility code with **zero domain knowledge**. If it mentions `MinecraftServer` by name, it doesn't belong here.                         |

---

## Directory Structure

```
kubemc-console-frontend/
├── nuxt.config.ts, package.json, tsconfig.json   ← root (required here)
├── public/
├── config/                                       ← all non-root configs
│   ├── codegen.ts, eslint.config.ts, vitest.config.ts,
│   ├── playwright.config.ts, robots.ts
├── server/                                       ← Nitro BFF (auth only)
│   ├── api/auth/{login,callback,refresh,logout,session}.*.ts
│   ├── plugins/keycloak.ts
│   └── utils/{keycloak,cookies,pkce}.ts
└── app/                                          ← Nuxt source + FSD
    ├── app.vue, error.vue
    ├── layouts/, middleware/, plugins/           ← FSD app layer
    ├── assets/
    ├── pages/                                    ← FSD pages
    ├── widgets/                                  ← FSD widgets
    ├── features/                                 ← FSD features
    ├── entities/                                 ← FSD entities (incl. session)
    └── shared/
        ├── ui/, lib/, config/, stores/
        └── api/
            ├── client/{createUrqlClient.ts, exchanges/}
            └── gql/{schema.graphql, fragments/, generated/}
```

Slice shape (applies to widgets/features/entities):

```
<slice>/
├── index.ts          ← Public API
├── ui/               ← *.vue
├── model/            ← composables, stores, pure logic
└── api/              ← *.graphql + use*.ts composables
```

---

## Bounded Contexts → Entities

Every frontend entity mirrors an operator CRD. Full table in
`CONSOLE_FRONTEND_ARCHITECTURE.md §10`. Key entries:

| Operator context        | Frontend entities                                                                          |
| ----------------------- | ------------------------------------------------------------------------------------------ |
| `server/`               | `minecraft-server`                                                                         |
| `proxy/`                | `proxy`                                                                                    |
| `artifact/core`         | `server-core-catalog`, `server-core-artifact`, `proxy-core-catalog`, `proxy-core-artifact` |
| `artifact/plugin`       | `plugin-catalog`, `plugin-artifact`, `plugin-binding`                                      |
| `artifact/mod`          | `mod-catalog`, `mod-artifact`, `mod-binding`                                               |
| `artifact/resourcepack` | `resource-pack-catalog`, `resource-pack-artifact`, `resource-pack-binding`                 |
| `artifact/installplan`  | `install-plan`                                                                             |
| `storage/`              | `artifact-store`                                                                           |
| `network/`              | `server-network`                                                                           |
| `world/`                | `world`                                                                                    |
| `config/`               | `config-file`                                                                              |
| `database/`             | `database-binding`                                                                         |
| `backup/`               | `backup-schedule`, `server-backup`, `world-backup`, `database-backup`                      |
| (frontend only)         | `session`                                                                                  |

Note: operator's `server.Plugin/Mod/ResourcePack` are wrappers; frontend
works directly with `*-binding` entities.

---

## API Layer (GraphQL)

- **Schema** checked into `app/shared/api/gql/schema.graphql`, pulled
  from backend. CI verifies no drift.
- **Codegen** runs via `pnpm codegen` → `app/shared/api/gql/generated/`
  (read-only). Pre-commit hook fails on stale output.
- **Fragments** are colocated with the entity that owns them
  (`entities/<x>/api/fragments.graphql`).
- **Queries/subscriptions** live in the entity's `api/`.
- **Mutations** live in the feature's `api/`.

urql client is assembled from exchanges in
`app/shared/api/client/exchanges/`:
`authExchange`, `errorExchange`, `subscriptionExchange`, plus standard
`fetch`/`cache`/`retry`.

---

## Real-time

- Protocol: `graphql-ws` (NOT legacy `subscriptions-transport-ws`).
- JWT sent via `connectionParams`, not HTTP header (browser WS can't set headers).
- On token refresh: WS closes and reopens with new token; urql re-runs
  active subscriptions automatically.
- Subscription composables live beside queries in
  `entities/<x>/api/use*Subscription.ts`.
- **Logs are special**: widget-local ring buffer in
  `widgets/log-viewer/model/`, NOT in urql cache.

---

## State Management — Three Homes

| State                  | Lives in                                           | Example                                    |
| ---------------------- | -------------------------------------------------- | ------------------------------------------ |
| Server data            | **urql cache**                                     | MinecraftServer list, InstallPlan progress |
| Session (user + token) | `entities/session` Pinia store, **in-memory only** | access token, user claims                  |
| Global UI              | `app/shared/stores/` Pinia                         | theme, toasts                              |
| Local UI               | slice-local Pinia or `ref`                         | wizard step, log buffer                    |
| Route/URL              | `useRoute()`                                       | selected server, filters                   |

**Hard rules:**

- **Never put server data in Pinia.** urql owns it. Code-review reject.
- **Never persist access token** to localStorage/sessionStorage. In-memory only.
- Refresh token lives in HttpOnly cookie set by BFF. JS never touches it.
- A Pinia store goes in `shared/stores/` only if used by 3+ layers.
  Otherwise it lives next to its slice.

---

## Auth Flow (OIDC + PKCE via Keycloak)

BFF is the OIDC confidential client. Browser never sees secrets.

| Token        | Where                                            | Lifetime   |
| ------------ | ------------------------------------------------ | ---------- |
| Access (JWT) | Pinia `entities/session`, in-memory              | 5–15 min   |
| Refresh      | HttpOnly + Secure + SameSite=Strict cookie (BFF) | hours/days |
| ID           | discarded after callback                         | —          |

BFF endpoints (the only domain allowed in `server/`):
`GET /api/auth/login`, `GET /api/auth/callback`, `POST /api/auth/refresh`,
`POST /api/auth/logout`, `GET /api/auth/session`.

On F5: session store is empty → app calls `GET /api/auth/session` →
BFF uses refresh cookie to repopulate.

urql's `authExchange` adds `Authorization: Bearer <token>`; on 401 →
refresh → retry; second 401 → logout.

---

## BFF (`server/`) — Strict Scope

BFF does **only** auth:

- OIDC flow + PKCE
- Refresh token cookie management
- `/api/auth/*` endpoints

BFF does **NOT**:

- Proxy GraphQL (frontend hits Quarkus directly)
- Hold domain logic or know about CRDs
- Cache data
- Talk to Kubernetes
- Render pages (SPA mode)
- Host metrics, health, or robots

`app/` and `server/` are **isolated** — no shared imports. For shared
constants, prefer codegen > duplication > workspace package.

---

## Rules & Conventions

### Imports

- **Deep imports across slices are forbidden.** Always import from
  `@/entities/<x>`, never `@/entities/<x>/ui/Foo.vue`.
- Path aliases: `@/app`, `@/pages`, `@/widgets`, `@/features`,
  `@/entities`, `@/shared`.
- No cross-slice imports within a layer.

### Auto-imports

- Nuxt global auto-import is **disabled** for user code:
  ```ts
  components: { dirs: [] }
  imports: { dirs: [], autoImport: true }   // Vue/Nuxt primitives only
  ```
- Import domain components explicitly from slice Public APIs.

### Configs

- Tool configs that don't require root placement live in `config/`.
- Pass explicit `--config config/<file>` in `package.json` scripts.

### Linters (block merge)

- ESLint with FSD rules (layer + slice discipline).
- Steiger (FSD-specific architectural linter).
- TypeScript strict.
- GraphQL schema drift check.

---

## Testing

| Target                                  | Tool                                        |
| --------------------------------------- | ------------------------------------------- |
| `shared/lib`, `entities/*/model` (pure) | Vitest                                      |
| Components / widgets / features         | Vue Test Utils + Vitest + urql `mockClient` |
| Critical flows                          | Playwright                                  |

No network in unit/component tests. Mock urql.

Minimum Playwright scenarios: login, create server, upload+bind plugin,
trigger backup, approve install plan.

---

## MVP Scope

Build in this order:

1. Auth flow (Keycloak + `entities/session`)
2. `entities/minecraft-server` + list/detail/create/delete features
3. `entities/server-core-catalog` + `server-core-artifact`
4. `entities/artifact-store`
5. `entities/plugin-catalog` + `plugin-artifact` + `plugin-binding`
6. `entities/install-plan` + `widgets/install-plan-progress-tracker`
   with live subscription

Target user journey for MVP: **log in → launch a server with a plugin
from the catalog → watch it come online live.**

---

## Quick Decision Rules

- **New CRUD action?** → `features/<verb>-<noun>/`, mutation in `api/`.
- **New read model for a CRD?** → add query/fragment in
  `entities/<x>/api/`.
- **Composing multiple entities on a screen?** → that's a **widget**,
  not an entity.
- **Cross-entity logic creeping into `entities/`?** → move it to a
  widget or feature.
- **Tempted to add a Pinia store for server data?** → don't. Use urql.
- **Tempted to add a route to `server/`?** → only if it's auth.
  Otherwise it goes in Quarkus.
- **Tempted to deep-import?** → add an export to the slice's `index.ts`.

---

## Companion Docs

- `OPERATOR_ARCHITECTURE.md` — CRDs and bounded contexts (source of
  truth for entity names).
- `STORAGE_ARCHITECTURE.md` — Longhorn / Garage / Zot / Loki;
  relevant only for backup entities and log streaming.
- `CONSOLE_FRONTEND_ARCHITECTURE.md` — full rationale behind every
  decision summarized here.
