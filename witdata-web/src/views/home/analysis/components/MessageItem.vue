<script setup lang="ts">
import MarkdownIt from 'markdown-it'
import hljs from 'highlight.js'
import ThinkingProcess from './ThinkingProcess.vue'
import { Icon } from 'vant'

interface MessageProps {
  type: 'user' | 'ai';
  content: string;
  hasThinking?: boolean;
  thinking?: {
    content: string;
    done: boolean;
    time: number;
    startTime?: number;
  };
  isLoading?: boolean;
  isLast?: boolean;
  fileNames?: string[];
}

const props = defineProps<MessageProps>()

const md = new MarkdownIt({
  html: true,
  linkify: true,
  typographer: true,
  highlight: function (str: string, lang: string) {
    if (lang && hljs.getLanguage(lang)) {
      try {
        return hljs.highlight(str, { language: lang }).value
      } catch (__) {}
    }
    return ''
  }
})
</script>

<template>
  <div :class="['message-item', type === 'user' ? 'user-message' : 'ai-message']">
    <template v-if="type === 'user'">
      <div class="user-message-container">
        <div v-if="fileNames && fileNames.length > 0" class="attached-files">
          <div class="files-header">
            <Icon name="paperclip" size="14" />
            <span>{{ fileNames.length }} 个附件</span>
          </div>
          <div class="file-list">
            <div v-for="fileName in fileNames" :key="fileName" class="file-tag">
              <Icon name="description" size="12" />
              <span>{{ fileName }}</span>
            </div>
          </div>
        </div>
        
      <div class="message-bubble user-bubble">
          <div class="message-text">
        {{ content }}
          </div>
        </div>
      </div>
    </template>
    
    <template v-else>
      <div class="ai-message-container">
        <div class="message-bubble ai-bubble">
          <div v-if="isLoading && isLast && !hasThinking && !content" class="loading-dots">
            <span></span>
            <span></span>
            <span></span>
          </div>
          
          <ThinkingProcess
            v-if="hasThinking && thinking?.content"
            :thinking="!thinking?.done"
            :content="thinking?.content || ''"
            :time="thinking?.time || 0"
            :done="thinking?.done || false"
          />
          
          <div v-if="hasThinking && thinking?.done && thinking?.content && content" class="separator"></div>
          
          <div 
            v-if="content" 
            class="markdown-content"
            v-html="md.render(content)"
          ></div>
        </div>
      </div>
    </template>
  </div>
</template>

<style lang="scss" scoped>
.message-item {
  display: flex;
  margin-bottom: 16px;
  
  &.user-message {
    justify-content: flex-end;
  }
  
  &.ai-message {
    justify-content: flex-start;
  }
  
  .user-message-container {
    display: flex;
    flex-direction: column;
    align-items: flex-end;
    max-width: 90%;
    
    .attached-files {
      margin-bottom: 8px;
      padding: 8px 12px;
      background: rgba(64, 128, 255, 0.08);
      border-radius: 12px;
      border: 1px solid rgba(64, 128, 255, 0.2);
      backdrop-filter: blur(10px);
      
      .files-header {
        display: flex;
        align-items: center;
        gap: 6px;
        font-size: 12px;
        color: #4080ff;
        font-weight: 500;
        margin-bottom: 6px;
      }
      
      .file-list {
        display: flex;
        flex-wrap: wrap;
        gap: 6px;
        
        .file-tag {
          display: flex;
          align-items: center;
          gap: 4px;
          padding: 4px 8px;
          background: white;
          border-radius: 12px;
          font-size: 11px;
          border: 1px solid rgba(64, 128, 255, 0.2);
          color: #4080ff;
          box-shadow: 0 1px 3px rgba(64, 128, 255, 0.1);
          
          span {
            max-width: 120px;
            overflow: hidden;
            text-overflow: ellipsis;
            white-space: nowrap;
            font-weight: 500;
          }
        }
      }
    }
  }
  
  .message-bubble {
    padding: 14px 16px;
    border-radius: 18px;
    word-break: break-word;
    
    &.user-bubble {
      background: linear-gradient(135deg, #4080ff, #3a75e9);
      color: white;
      border-top-right-radius: 4px;
      box-shadow: 0 2px 8px rgba(64, 128, 255, 0.2);
      
      .message-text {
        line-height: 1.4;
      }
    }
    
    &.ai-bubble {
      width: 90%;
      background-color: white;
      color: #333;
      border-top-left-radius: 4px;
      box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
      
      .loading-dots {
        display: flex;
        align-items: center;
        justify-content: center;
        height: 24px;
        
        span {
          display: inline-block;
          width: 8px;
          height: 8px;
          margin: 0 2px;
          background-color: #ccc;
          border-radius: 50%;
          animation: dot-flashing 1s infinite alternate;
          
          &:nth-child(2) {
            animation-delay: 0.2s;
          }
          
          &:nth-child(3) {
            animation-delay: 0.4s;
          }
        }
      }
      
      .separator {
        height: 1px;
        background-color: #eee;
        margin: 12px 0;
        width: 100%;
      }
      
      .markdown-content {
        line-height: 1.5;
        
        :deep(pre) {
          background-color: #f5f7fa;
          padding: 12px;
          border-radius: 8px;
          overflow-x: auto;
          margin: 8px 0;
        }
        
        :deep(code) {
          font-family: 'Courier New', Courier, monospace;
          background-color: #f5f7fa;
          padding: 2px 4px;
          border-radius: 4px;
        }
        
        :deep(p) {
          margin: 8px 0;
        }
        
        :deep(ul), :deep(ol) {
          padding-left: 20px;
          margin: 8px 0;
        }
        
        :deep(h1), :deep(h2), :deep(h3), :deep(h4), :deep(h5), :deep(h6) {
          margin: 16px 0 8px;
        }
        
        :deep(table) {
          border-collapse: collapse;
          width: 100%;
          margin: 12px 0;
          
          th, td {
            border: 1px solid #eee;
            padding: 8px;
            text-align: left;
          }
          
          th {
            background-color: #f5f7fa;
          }
        }
        
        :deep(blockquote) {
          border-left: 4px solid #ddd;
          padding-left: 16px;
          color: #666;
          margin: 12px 0;
        }
        
        &.fade-in {
          animation: fadeIn 0.3s ease-in-out;
        }
        
        :deep(a) {
          color: #4080ff;
          text-decoration: none;
          cursor: pointer;
        }
      }
    }
  }
  
  .ai-message-container {
    display: flex;
    flex-direction: column;
    align-items: flex-start;
    width: 100%;
  }
}

@keyframes dot-flashing {
  0% { opacity: 0.2; }
  100% { opacity: 1; }
}

@keyframes fadeIn {
  from { opacity: 0.7; }
  to { opacity: 1; }
}
</style>
