<script setup lang="ts">
import { defineProps, ref, watch } from 'vue'

interface ThinkingProps {
  thinking: boolean;
  content: string;
  time: number;
  done: boolean;
}

const props = defineProps<ThinkingProps>()

const expanded = ref(true)

watch(() => props.done, (newVal) => {
  if (newVal) {
    expanded.value = false
  }
})

const toggleExpand = () => {
  expanded.value = !expanded.value
}
</script>

<template>
  <div class="thinking-process">
    <div class="thinking-header" @click="toggleExpand">
      <template v-if="thinking">
        <div class="thinking-status">
          <van-loading size="16px" type="spinner" color="#4080ff" />
          <span>正在深度思考中</span>
        </div>
        <van-icon :name="expanded ? 'arrow-up' : 'arrow-down'" />
      </template>
      <template v-else>
        <div class="thinking-status">
          <van-icon name="success" color="#4080ff" />
          <span>已深度思考{{ time ? `（用时${time}秒）` : '' }}</span>
        </div>
        <van-icon :name="expanded ? 'arrow-up' : 'arrow-down'" />
      </template>
    </div>
    
    <div v-show="expanded" class="thinking-content">
      {{ content }}
    </div>
  </div>
</template>

<style lang="scss" scoped>
.thinking-process {
  width: 100%;
  padding: 0;
  margin-bottom: 0;

  .thinking-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    cursor: pointer;
    padding: 4px 0;
    
    .thinking-status {
      display: flex;
      align-items: center;
      gap: 6px;
      color: #666;
      font-size: 13px;
    }
  }
  
  .thinking-content {
    margin-top: 8px;
    color: #777;
    font-size: 14px;
    line-height: 1.5;
    background-color: rgba(0, 0, 0, 0.02);
    padding: 10px;
    border-radius: 8px;
    white-space: pre-wrap;
  }
}

@keyframes cursor-blink {
  0%, 100% { opacity: 0; }
  50% { opacity: 1; }
}
</style>
