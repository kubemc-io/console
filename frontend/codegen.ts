// Root placement is required: `graphql-codegen` CLI auto-discovers
// `codegen.{ts,js,mjs,yml,yaml,json}` at the project root and does not search
// nested folders without an explicit `--config` flag on every subcommand.
import type { CodegenConfig } from '@graphql-codegen/cli'

const codegenConfig: CodegenConfig = {
  overwrite: true,
  ignoreNoDocuments: true,
  schema: 'app/shared/api/gql/schema.graphql',
  documents: ['app/entities/**/*.graphql', 'app/features/**/*.graphql', 'app/widgets/**/*.graphql'],
  generates: {
    'app/shared/api/gql/generated/': {
      preset: 'client',
      config: {
        useTypeImports: true,
      },
    },
  },
}

export default codegenConfig
