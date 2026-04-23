// Root placement is required: Vitest's CLI and `@nuxt/test-utils/config`
// resolve this file from the project root, and IDE runners (VS Code Vitest,
// JetBrains) only look at the root location.
import { fileURLToPath } from 'node:url'

import { defineVitestConfig } from '@nuxt/test-utils/config'

const resolve = (relative: string) => fileURLToPath(new URL(relative, import.meta.url))

const vitestConfig = defineVitestConfig({
  resolve: {
    alias: {
      '@/app': resolve('./app'),
      '@/pages': resolve('./app/pages'),
      '@/widgets': resolve('./app/widgets'),
      '@/features': resolve('./app/features'),
      '@/entities': resolve('./app/entities'),
      '@/shared': resolve('./app/shared'),
    },
  },
  test: {
    environment: 'happy-dom',
    globals: true,
    include: ['app/**/*.{test,spec}.{ts,tsx,vue}'],
    exclude: ['node_modules', '.nuxt', '.output', 'dist', 'tests/e2e/**'],
    coverage: {
      provider: 'v8',
      reporter: ['text', 'html'],
      reportsDirectory: 'coverage',
      exclude: ['app/shared/api/gql/generated/**', '.nuxt/**', '.output/**'],
    },
  },
})

export default vitestConfig
