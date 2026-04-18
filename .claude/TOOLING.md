# Dev Toolchain

Lint, format, typecheck, commit-message checks, and git hooks for the
Console Frontend. Run `pnpm check` before opening a PR — it exits 0 only
if lint, format, typecheck, and FSD rules all pass.

---

## At a Glance

| Tool           | Purpose                                | Config                                | Run                            |
| -------------- | -------------------------------------- | ------------------------------------- | ------------------------------ |
| ESLint 9       | JS/TS/Vue/GraphQL lint                 | `eslint.config.ts` (root)             | `pnpm lint` / `pnpm lint:fix`  |
| `@nuxt/eslint` | Nuxt-aware defaults + Vite dev overlay | `config/eslint.ts`                    | Active during `pnpm dev`       |
| Steiger        | FSD architecture lint                  | `steiger.config.ts` (root)            | `pnpm fsd`                     |
| Prettier       | Code formatting                        | `.prettierrc.json`, `.prettierignore` | `pnpm format` / `format:check` |
| `vue-tsc`      | TypeScript strict typecheck            | `config/typescript.ts` → `.nuxt/*`    | `pnpm typecheck`               |
| commitlint     | Conventional commit messages           | `commitlint.config.ts` (root)         | `commit-msg` hook              |
| Lefthook       | Git hook runner                        | `lefthook.yml` (root)                 | Installed on `pnpm install`    |

---

## Tools

### ESLint 9 (flat config)

- **Config:** `eslint.config.ts` (root)
- **Run:** `pnpm lint`, `pnpm lint:fix`
- **Why root, not `config/`:** the `@nuxt/eslint` dev overlay
  (`vite-plugin-eslint2`) imports the flat config via Node's native ESM
  loader, which cannot resolve a TS file through a `.mjs` shim. Root
  placement lets ESLint 9's built-in jiti loader handle it for both the
  CLI and the Vite checker.
- **Plugins in use:**
  - `eslint-plugin-boundaries` — FSD layer + slice import rules
    (`app → pages → widgets → features → entities → shared`).
  - `eslint-plugin-perfectionist` — natural-order import sort grouped by
    FSD layer (`internal-app`, `internal-pages`, ...).
  - `eslint-plugin-vuejs-accessibility` — a11y checks in `.vue`
    templates.
  - `@graphql-eslint/eslint-plugin` — lints `**/*.graphql` documents.
  - `eslint-config-prettier` — applied last, strips stylistic rules that
    Prettier owns.
- **Known cast:** `boundaries` and `@graphql-eslint` are re-bound via
  `as unknown as ESLint.Plugin` because their shipped types still target
  `@types/eslint` v8. The runtime contract is fine; remove the casts
  once upstream types target ESLint 9.

### `@nuxt/eslint` module (dev overlay)

- **Config:** `config/eslint.ts` — Nuxt module options, **not** the
  ESLint flat config.
- **What it does:** auto-generates `.nuxt/eslint.config.mjs` with
  Nuxt-aware defaults, and with `checker: true` surfaces ESLint errors
  inline during `pnpm dev` via `vite-plugin-eslint2` (explicit devDep
  because the module's peer is optional).
- **Why:** single source of truth for Vue/Nuxt rules, plus a live
  in-browser overlay without running `pnpm lint` on a loop.

### Steiger (FSD architecture linter)

- **Config:** `steiger.config.ts` (root)
- **Run:** `pnpm fsd`
- **Why alongside ESLint:** `eslint-plugin-boundaries` enforces import
  direction rule-by-rule; Steiger checks higher-level FSD shape (public
  API presence, slice segmentation, ambiguous slice names, insignificant
  slices, forbidden imports). They complement each other.
- **Why root:** Steiger uses cosmiconfig's `search()` with no `--config`
  flag, so discovery is root-only.
- **Scope:** lints only `app/**`.

### Prettier

- **Config:** `.prettierrc.json` + `.prettierignore` (root)
- **Run:** `pnpm format`, `pnpm format:check`
- **Why JSON, not TS:** Prettier's loader supports JSON natively and
  doesn't need jiti. Moving to TS buys nothing.
- **ESLint interop:** `eslint-config-prettier` is the last block in the
  flat config, so stylistic conflicts default to Prettier.

### TypeScript + `vue-tsc`

- **Config:** `config/typescript.ts` — Nuxt `typescript` module options
  (`strict: true`, `typeCheck: true`). Nuxt generates
  `.nuxt/tsconfig.{app,server,shared,node}.json` from this.
- **Run:** `pnpm typecheck` (`vue-tsc --noEmit`)
- **Why four tsconfigs:** Nuxt 4 splits app, server (Nitro), shared, and
  node contexts. `nodeTsConfig.include` adds root configs
  (`eslint.config.ts`, `steiger.config.ts`) so the IDE actually
  type-checks them.
- **Why `typeCheck: true`:** surfaces TS errors inline during `pnpm dev`
  alongside the `@nuxt/eslint` overlay, so editor, dev server, and
  `pnpm typecheck` all report the same thing. `pnpm typecheck` stays
  the CI-side gate.

### commitlint

- **Config:** `commitlint.config.ts` (root) — extends
  `@commitlint/config-conventional`.
- **Run:** auto-invoked by the `commit-msg` Lefthook.
- **Why root:** cosmiconfig auto-discovers it, which lets both the
  `package.json` script and `lefthook.yml` drop the `--config` flag.

### Lefthook (git hooks)

- **Config:** `lefthook.yml` (root). Hooks install into `.git/hooks`
  on `pnpm install` (postinstall → `lefthook install`).
- **Pre-commit (parallel):**
  - `eslint --fix` on staged `.ts/.tsx/.vue/.js/.mjs/.cjs/.graphql` with
    `stage_fixed`.
  - `prettier --write` on staged supported files with `stage_fixed`.
  - `typecheck` when any `.ts/.tsx/.vue` is staged.
  - `fsd` when any file under `app/**` is staged.
- **Commit-msg:** `commitlint --edit {1}`.
- **Why Lefthook over Husky/lint-staged:** single Go binary, no Node in
  the hook path, built-in `stage_fixed`, parallel by default.

---

## Composite Commands

- `pnpm check` — runs `lint && format:check && typecheck && fsd`. Cheap
  pre-PR smoke test.
- `pnpm dev` — Nuxt dev server with the `@nuxt/eslint` Vite overlay
  attached. Falls back to port 3001 when 3000 is taken.
- `pnpm install` postinstall — runs `nuxt prepare` (regenerates the
  four `.nuxt/tsconfig*.json` files and `.nuxt/eslint.config.mjs`) and
  `lefthook install`.

---

## Config Locations (quick reference)

| File                                                          | Purpose                                                       |
| ------------------------------------------------------------- | ------------------------------------------------------------- |
| `eslint.config.ts`                                            | ESLint flat config. Root-forced (Vite checker loader).        |
| `steiger.config.ts`                                           | FSD architecture lint. Root-forced (cosmiconfig discovery).   |
| `commitlint.config.ts`                                        | Conventional-commit rules. Root for auto-discovery.           |
| `.prettierrc.json`                                            | Prettier formatting rules.                                    |
| `.prettierignore`                                             | Prettier ignore list.                                         |
| `.editorconfig`                                               | Editor defaults (aligned with Prettier).                      |
| `lefthook.yml`                                                | Git hook runner.                                              |
| `config/eslint.ts`                                            | **Nuxt `@nuxt/eslint` module options** — not the flat config. |
| `config/typescript.ts`                                        | Nuxt `typescript` module options (incl. `nodeTsConfig`).      |
| `config/i18n.ts`, `robots.ts`, `ui.ts`, `vite.ts`, `nitro.ts` | Other Nuxt module options.                                    |

---

## Do / Don't

- **Don't** confuse `eslint.config.ts` (ESLint flat config, root) with
  `config/eslint.ts` (Nuxt module options). Separate files, separate
  consumers.
- **Don't** relocate `eslint.config.ts`, `steiger.config.ts`, or
  `commitlint.config.ts` into `config/` — auto-discovery breaks.
- **Do** run `pnpm check` before opening a PR.
- **Do** let `lint:fix` + `format` reconcile style conflicts; they're
  wired to be compatible via `eslint-config-prettier`.
