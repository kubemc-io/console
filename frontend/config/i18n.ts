import type { ModuleOptions } from '@nuxtjs/i18n'

const i18nConfig: Partial<ModuleOptions> = {
  // Place i18n files inside `app/` to keep them alongside the rest of the
  // FSD source tree instead of at the repo root.
  restructureDir: 'app/i18n',
  locales: [
    { code: 'en-US', language: 'en-US', dir: 'ltr', name: 'English (US)', file: 'en-US.json' },
  ],
  defaultLocale: 'en-US',
  defaultDirection: 'ltr',
  strategy: 'no_prefix',
}

export { i18nConfig }
