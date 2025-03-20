<script setup lang="ts">
import { defineProps, defineEmits, ref } from 'vue'

interface WebBrowserProps {
  title?: string;
  url?: string;
}

const props = defineProps<WebBrowserProps>()

const emit = defineEmits(['close'])

const loading = ref(true)
const iframeRef = ref<HTMLIFrameElement | null>(null)

const handleBack = () => {
  emit('close')
}

const handleLoad = () => {
  loading.value = false
}

const safeUrl = () => {
  if (!props.url) return ''
  try {
    const urlObj = new URL(props.url)
    return urlObj.toString()
  } catch (e) {
    return ''
  }
}

const formatTitle = () => {
  if (!props.title) return '外部网站'
  if (props.title.length > 20) {
    return props.title.substring(0, 20) + '...'
  }
  return props.title
}
</script>

<template>
  <div class="web-browser">
    <div class="browser-header">
      <div class="back-button" @click="handleBack">
        <van-icon name="arrow-left" size="20" />
      </div>
      <div class="title">{{ formatTitle() }}</div>
      <div class="placeholder"></div>
    </div>
    
    <div class="browser-content">
      <div v-if="loading" class="loading-container">
        <van-loading type="spinner" color="#4080ff" />
        <span>正在加载...</span>
      </div>
      <iframe
        v-if="url"
        ref="iframeRef"
        :src="safeUrl()"
        frameborder="0"
        @load="handleLoad"
      ></iframe>
    </div>
  </div>
</template>

<style lang="scss" scoped>
.web-browser {
  display: flex;
  flex-direction: column;
  height: 100%;
  background-color: white;
  
  .browser-header {
    display: flex;
    align-items: center;
    padding: 12px 16px;
    border-bottom: 1px solid #eee;
    background-color: white;
    
    .back-button {
      padding: 4px;
      margin-right: 8px;
    }
    
    .title {
      flex: 1;
      font-size: 16px;
      font-weight: 500;
      text-align: center;
      overflow: hidden;
      text-overflow: ellipsis;
      white-space: nowrap;
    }
    
    .placeholder {
      width: 24px;
    }
  }
  
  .browser-content {
    flex: 1;
    position: relative;
    
    .loading-container {
      position: absolute;
      top: 0;
      left: 0;
      right: 0;
      bottom: 0;
      display: flex;
      flex-direction: column;
      align-items: center;
      justify-content: center;
      gap: 16px;
      background-color: #f9f9f9;
      z-index: 5;
      
      span {
        color: #666;
      }
    }
    
    iframe {
      width: 100%;
      height: 100%;
      border: none;
    }
  }
}
</style>
