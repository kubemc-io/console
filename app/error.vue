<script setup lang="ts">
defineProps<{
  error: {
    statusCode: number
    statusMessage?: string
  }
}>()
</script>

<template>
  <div>
    <h1>{{ error.statusCode }}</h1>
    <p>{{ error.statusMessage ?? 'Unexpected error' }}</p>
  </div>
</template>
