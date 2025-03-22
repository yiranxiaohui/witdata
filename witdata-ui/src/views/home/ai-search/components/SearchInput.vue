<script setup lang="ts">
import { ref, defineEmits, defineProps, watch, nextTick } from 'vue'
import { Field, Button, Icon } from 'vant'

defineProps({
  loading: {
    type: Boolean,
    default: false
  },
  disabled: {
    type: Boolean,
    default: false
  }
})

const emit = defineEmits(['search', 'stop'])

const searchText = ref('')

const handleSearch = () => {
  if (!searchText.value.trim()) return
  emit('search', searchText.value)
  searchText.value = ''
}

const handleStopStream = () => {
  emit('stop')
}

const adjustTextareaHeight = (element: HTMLTextAreaElement) => {
  element.style.height = 'auto'
  const lineHeight = 24
  const maxHeight = lineHeight * 6
  const newHeight = Math.min(element.scrollHeight, maxHeight)
  element.style.height = `${newHeight}px`
}

const handleTextareaInput = (event: Event) => {
  const textarea = event.target as HTMLTextAreaElement
  adjustTextareaHeight(textarea)
}

watch(searchText, () => {
  nextTick(() => {
    const textareaElement = document.querySelector('.search-textarea textarea') as HTMLTextAreaElement
    if (textareaElement) {
      adjustTextareaHeight(textareaElement)
    }
  })
})
</script>

<template>
  <div class="input-area">
    <Field
      v-model="searchText"
      type="textarea"
      rows="1"
      autosize
      class="search-textarea"
      placeholder="请输入您想要搜索的内容"
      :disabled="disabled || loading"
      @input="handleTextareaInput"
      @keyup.enter.prevent="handleSearch"
    >
      <template #button>
        <Button 
          v-if="!loading"
          class="action-button search-button" 
          size="small" 
          :disabled="!searchText.trim() || disabled" 
          @click="handleSearch"
        >
          <Icon name="search" size="18" />
          <span>搜索</span>
        </Button>
        <Button 
          v-else
          class="action-button stop-button" 
          size="small" 
          @click="handleStopStream"
        >
          <Icon name="close" size="18" />
          <span>停止</span>
        </Button>
      </template>
    </Field>
  </div>
</template>

<style lang="scss" scoped>
.input-area {
  padding: 12px 16px;
  background-color: white;
  border-top: 1px solid #eee;
  position: fixed;
  bottom: 0;
  left: 0;
  right: 0;
  z-index: 10;
  box-shadow: 0 -2px 10px rgba(0, 0, 0, 0.05);
  
  .search-textarea {
    background-color: #f8f9fa;
    border-radius: 20px;
    
    :deep(.van-field__body) {
      padding-right: 8px;
    }
    
    :deep(.van-field__control) {
      min-height: 24px;
      max-height: 144px;
      line-height: 24px;
      padding: 8px 0;
      overflow-y: auto;
      resize: none;
      font-size: 15px;
    }
    
    :deep(.van-field__button) {
      align-self: flex-end;
      margin-bottom: 8px;
    }
  }
  
  .action-button {
    display: flex;
    align-items: center;
    justify-content: center;
    gap: 4px;
    padding: 8px 16px;
    border-radius: 20px;
    font-weight: 500;
    font-size: 14px;
    
    &.search-button {
      background-color: #4080ff;
      color: white;
      
      &:active {
        background-color: #3070ee;
      }
      
      &[disabled] {
        background-color: #a7c0ff;
        opacity: 0.8;
      }
    }
    
    &.stop-button {
      background-color: #ff4d4f;
      color: white;
      
      &:active {
        background-color: #f5222d;
      }
    }
  }
}
</style>
