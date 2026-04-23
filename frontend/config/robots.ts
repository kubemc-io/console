import type { ModuleOptions } from '@nuxtjs/robots'

const robotsConfig: Partial<ModuleOptions> = {
  enabled: true,
  groups: [
    {
      userAgent: ['*'],
      disallow: ['/'],
    },
  ],
}

export { robotsConfig }
