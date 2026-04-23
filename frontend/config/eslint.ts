import type { ModuleOptions } from '@nuxt/eslint'

const eslintConfig: Partial<ModuleOptions> = {
  config: {
    stylistic: false,
  },
  checker: true,
}

export { eslintConfig }
