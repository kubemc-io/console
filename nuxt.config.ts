// https://nuxt.com/docs/api/configuration/nuxt-config
import { eslintConfig } from './config/eslint'
import { i18nConfig } from './config/i18n'
import { nitroConfig } from './config/nitro'
import { robotsConfig } from './config/robots'
import { typescriptConfig } from './config/typescript'
import { uiConfig } from './config/ui'
import { viteConfig } from './config/vite'

export default defineNuxtConfig({
  compatibilityDate: '2025-07-15',
  devtools: { enabled: true },
  modules: ['@nuxtjs/i18n', '@nuxtjs/robots', '@nuxt/ui', '@nuxt/eslint'],
  ssr: false,
  css: ['@/shared/assets/css/main.css'],
  i18n: i18nConfig,
  robots: robotsConfig,
  ui: uiConfig,
  vite: viteConfig,
  nitro: nitroConfig,
  eslint: eslintConfig,
  typescript: typescriptConfig,
})
