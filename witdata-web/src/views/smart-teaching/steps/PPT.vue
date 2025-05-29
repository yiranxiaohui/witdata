<template>
  <div class="step-ppt">
    <PPTPage :embed="true" />
  </div>
</template>

<script setup lang="ts">
import PPTPage from '@/views/home/ppt/index.vue';
</script>

<style scoped>
.step-ppt {
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 12px;
  overflow: hidden;
}
</style> 