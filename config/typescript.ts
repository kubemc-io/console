import type { NuxtConfig } from 'nuxt/schema'

const typescriptConfig: NuxtConfig['typescript'] = {
  strict: true,
  typeCheck: true,
  // Root-level Node-context configs that Nuxt's auto-generated `tsconfig.node.json`
  // does not match out of the box — without this, IDE TS shows them as unprojected.
  nodeTsConfig: {
    include: [
      '../eslint.config.ts',
      '../steiger.config.ts',
      '../vitest.config.ts',
      '../playwright.config.ts',
      '../codegen.ts',
    ],
  },
}

export { typescriptConfig }
