<template>
  <div class="step-ai-search">
    <AiSearchPage :embed="true" />
  </div>
</template>

<script setup lang="ts">
import AiSearchPage from '@/views/home/ai-search/index.vue';
</script>

<style scoped>
.step-ai-search {
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 12px;
  overflow: hidden;
  position: relative; /* 确保子元素绝对定位正确 */
}
</style> 