<template>
  <div class="step-question">
    <QuestionPage :embed="true" />
  </div>
</template>

<script setup lang="ts">
import QuestionPage from '@/views/home/question/index.vue'
</script>

<style scoped>
.step-question {
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 12px;
  overflow: hidden;
}
</style> 