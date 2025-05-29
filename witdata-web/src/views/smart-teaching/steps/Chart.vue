<template>
  <div class="step-chart">
    <ChartPage :embed="true" />
  </div>
</template>

<script setup lang="ts">
import ChartPage from '@/views/home/chart/index.vue';
</script>

<style scoped>
.step-chart {
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 12px;
  overflow: hidden;
}
</style> 