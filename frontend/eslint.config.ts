// Root placement is required: ESLint's flat-config auto-discovery and the
// Vite `vite-plugin-eslint2` checker both resolve this file via Node's loader,
// which cannot reach a TS module nested under `config/` without jiti.
import graphqlEslintPlugin from '@graphql-eslint/eslint-plugin'
import type { ESLint, Linter } from 'eslint'
import prettier from 'eslint-config-prettier'
import boundariesPlugin from 'eslint-plugin-boundaries'
import perfectionist from 'eslint-plugin-perfectionist'
import vuejsAccessibility from 'eslint-plugin-vuejs-accessibility'

import withNuxt from './.nuxt/eslint.config.mjs'

// Several ecosystem plugins still ship types built against `@types/eslint` v8,
// whose `RuleContext` is looser than ESLint 9's flat-config `Plugin`. The
// runtime contract is fine; narrow the casts here so the rest of the file
// stays strictly typed.
const boundaries = boundariesPlugin as unknown as ESLint.Plugin
const graphqlPlugin = graphqlEslintPlugin as unknown as ESLint.Plugin & {
  parser: (typeof graphqlEslintPlugin)['parser']
  configs: (typeof graphqlEslintPlugin)['configs']
}

const ignoresConfig: Linter.Config = {
  name: 'kubemc/ignores',
  ignores: [
    '.nuxt/**',
    '.output/**',
    'dist/**',
    'coverage/**',
    'node_modules/**',
    'app/shared/api/gql/generated/**',
  ],
}

const fsdBoundariesConfig: Linter.Config = {
  name: 'kubemc/fsd-boundaries',
  plugins: { boundaries },
  settings: {
    'boundaries/elements': [
      { type: 'app-layer', pattern: 'app/{app.vue,error.vue,layouts,middleware,plugins}/**' },
      { type: 'pages', pattern: 'app/pages/**', mode: 'folder' },
      { type: 'widgets', pattern: 'app/widgets/*', mode: 'folder' },
      { type: 'features', pattern: 'app/features/*', mode: 'folder' },
      { type: 'entities', pattern: 'app/entities/*', mode: 'folder' },
      { type: 'shared', pattern: 'app/shared/**' },
    ],
    'boundaries/include': ['app/**/*'],
    'boundaries/ignore': ['**/*.{test,spec}.{ts,tsx,js,vue}'],
  },
  rules: {
    'boundaries/element-types': [
      'error',
      {
        default: 'disallow',
        rules: [
          { from: 'app-layer', allow: ['pages', 'widgets', 'features', 'entities', 'shared'] },
          { from: 'pages', allow: ['widgets', 'features', 'entities', 'shared'] },
          { from: 'widgets', allow: ['features', 'entities', 'shared'] },
          { from: 'features', allow: ['entities', 'shared'] },
          { from: 'entities', allow: ['entities', 'shared'] },
          { from: 'shared', allow: ['shared'] },
        ],
      },
    ],
    'boundaries/entry-point': [
      'error',
      {
        default: 'disallow',
        rules: [
          { target: ['widgets', 'features', 'entities'], allow: 'index.{ts,js,mjs}' },
          { target: ['shared', 'pages', 'app-layer'], allow: '**' },
        ],
      },
    ],
    'boundaries/no-private': ['error', { allowUncles: false }],
  },
}

const perfectionistConfig: Linter.Config = {
  name: 'kubemc/perfectionist',
  plugins: { perfectionist },
  rules: {
    'perfectionist/sort-imports': [
      'warn',
      {
        type: 'natural',
        order: 'asc',
        newlinesBetween: 1,
        groups: [
          'builtin',
          'external',
          'internal-app',
          'internal-pages',
          'internal-widgets',
          'internal-features',
          'internal-entities',
          'internal-shared',
          ['parent', 'sibling', 'index'],
          'unknown',
        ],
        customGroups: [
          { groupName: 'internal-app', elementNamePattern: '^@/app(/.*)?$' },
          { groupName: 'internal-pages', elementNamePattern: '^@/pages(/.*)?$' },
          { groupName: 'internal-widgets', elementNamePattern: '^@/widgets(/.*)?$' },
          { groupName: 'internal-features', elementNamePattern: '^@/features(/.*)?$' },
          { groupName: 'internal-entities', elementNamePattern: '^@/entities(/.*)?$' },
          { groupName: 'internal-shared', elementNamePattern: '^@/shared(/.*)?$' },
        ],
      },
    ],
  },
}

const graphqlConfig: Linter.Config = {
  name: 'kubemc/graphql-documents',
  files: ['**/*.graphql'],
  languageOptions: {
    parser: graphqlPlugin.parser,
  },
  plugins: { '@graphql-eslint': graphqlPlugin },
  rules: {
    ...graphqlPlugin.configs['flat/operations-recommended'].rules,
  },
}

const prettierCompatConfig: Linter.Config = {
  name: 'kubemc/prettier-compat',
  rules: { ...prettier.rules },
}

const eslintFlatConfig = withNuxt(
  ignoresConfig,
  fsdBoundariesConfig,
  ...vuejsAccessibility.configs['flat/recommended'],
  perfectionistConfig,
  graphqlConfig,
  prettierCompatConfig,
)

export default eslintFlatConfig
