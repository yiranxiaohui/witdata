<template>
  <div class="step-analysis">
    <AnalysisPage :embed="true" />
  </div>
</template>

<script setup lang="ts">
import AnalysisPage from '@/views/home/analysis/index.vue';
</script>

<style scoped>
.step-analysis {
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 12px;
  overflow: hidden;
  position: relative;
}
</style> 