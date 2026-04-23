// Root placement is required: Steiger's CLI uses cosmiconfig which only
// searches for this file at the project root and provides no `--config` flag.
import fsd from '@feature-sliced/steiger-plugin'
import { defineConfig } from 'steiger'

const steigerConfig = defineConfig([
  ...fsd.configs.recommended,
  {
    files: ['app/**'],
    rules: {
      // Allow the `shared` layer to exist without segments during early
      // scaffolding — remove once real modules land.
      'fsd/no-segmentless-slices': 'off',
    },
  },
  {
    // Nuxt owns routing via `app/pages/`; its conventional `index.vue` at the
    // layer root collides with FSD's "no layer-level public API" rule.
    files: ['app/pages/**'],
    rules: {
      'fsd/no-layer-public-api': 'off',
    },
  },
  {
    ignores: [
      '.nuxt/**',
      '.output/**',
      'dist/**',
      'coverage/**',
      'node_modules/**',
      'app/shared/api/gql/generated/**',
      // Assets (CSS/fonts/images) are loaded via nuxt.config.ts `css` or direct
      // URL references, never imported as a module — no public API applies.
      'app/shared/assets/**',
    ],
  },
])

export default steigerConfig
