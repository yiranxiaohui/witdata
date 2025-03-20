<script setup lang="ts">
import { defineProps, defineEmits } from 'vue'

interface Reference {
  title: string;
  url: string;
  content: string;
  [key: string]: any;
}

defineProps({
  show: Boolean,
  references: {
    type: Array as () => Reference[],
    default: () => []
  }
})

const emit = defineEmits(['update:show', 'select'])

const closePopup = () => {
  emit('update:show', false)
}

const selectReference = (reference: Reference) => {
  emit('select', reference)
}

const truncateText = (text: string, maxLength = 100) => {
  if (text.length <= maxLength) return text
  return text.substring(0, maxLength) + '...'
}

const simplifyUrl = (url: string) => {
  try {
    const urlObj = new URL(url)
    return urlObj.hostname
  } catch (e) {
    return url
  }
}
</script>

<template>
  <van-popup
    :show="show"
    @update:show="(val) => emit('update:show', val)"
    position="bottom"
    round
    :style="{ maxHeight: '70%' }"
  >
    <div class="reference-popup">
      <div class="reference-header">
        <div class="title">参考资料</div>
        <van-icon name="cross" @click="closePopup" />
      </div>
      <div class="reference-list">
        <div 
          v-for="(ref, index) in references" 
          :key="index"
          class="reference-item"
          @click="selectReference(ref)"
        >
          <div class="reference-title">
            <span class="index">{{ index + 1 }}.</span>
            <span class="text">{{ ref.title }}</span>
          </div>
          <div class="reference-content">
            {{ truncateText(ref.content) }}
          </div>
          <div class="reference-url">
            <van-icon name="link" />
            <span>网页 | {{ simplifyUrl(ref.url) }}</span>
          </div>
        </div>
      </div>
    </div>
  </van-popup>
</template>

<style lang="scss" scoped>
.reference-popup {
  padding: 0px 16px;

  .reference-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 16px 0;
    margin-bottom: 16px;
    border-bottom: 1px solid #eee;
    position: sticky;
    top: 0;
    background-color: white;
    z-index: 10;

    .title {
      font-size: 18px;
      font-weight: 600;
    }
  }

  .reference-list {
    .reference-item {
      padding: 12px 0;
      border-bottom: 1px solid #f5f5f5;
      cursor: pointer;

      &:last-child {
        border-bottom: none;
      }

      &:active {
        background-color: #f9f9f9;
      }

      .reference-title {
        font-weight: bold;
        margin-bottom: 8px;
        font-size: 16px;
        
        .index {
          color: #4080ff;
          margin-right: 6px;
        }
        
        .text {
          color: #333;
        }
      }

      .reference-content {
        color: #666;
        font-size: 14px;
        margin-bottom: 8px;
        line-height: 1.5;
        display: -webkit-box;
        -webkit-line-clamp: 2;
        line-clamp: 2;
        -webkit-box-orient: vertical;
        overflow: hidden;
      }

      .reference-url {
        color: #999;
        font-size: 12px;
        display: flex;
        align-items: center;
        gap: 4px;
      }
    }
  }
}
</style>
