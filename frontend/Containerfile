# syntax=docker/dockerfile:1.7
#
# Multi-stage build for the KubeMC Console Frontend.
# Produces a minimal runtime image serving Nitro on :3000.

# Bumped in one place — referenced by every stage below.
ARG NODE_VERSION=24.15.0-alpine


# ---- deps ----
# Isolated install so the layer cache is invalidated only when the
# lockfile or package.json changes, not on every source edit.
FROM node:${NODE_VERSION} AS deps
WORKDIR /app

# Uses the pnpm version pinned in package.json#packageManager.
RUN corepack enable

COPY package.json pnpm-lock.yaml .npmrc ./
RUN pnpm install --frozen-lockfile


# ---- build ----
# Compiles Nuxt. Reuses node_modules from the deps layer so a source-only
# change doesn't re-trigger the install.
FROM node:${NODE_VERSION} AS build
WORKDIR /app

RUN corepack enable

COPY --from=deps /app/node_modules ./node_modules
COPY . .

RUN pnpm build


# ---- runtime ----
# Fresh base with no toolchain or sources — only the compiled .output/
# is copied in, keeping the image small and the attack surface narrow.
FROM node:${NODE_VERSION} AS runtime
WORKDIR /app

# Bind Nitro to all interfaces so the container is reachable from
# outside its network namespace.
ENV NODE_ENV=production \
    NITRO_PORT=3000 \
    NITRO_HOST=0.0.0.0

COPY --from=build --chown=node:node /app/.output ./.output

# The `node` user ships with the base image; dropping root limits blast
# radius if the app is compromised.
USER node
EXPOSE 3000

CMD ["node", ".output/server/index.mjs"]