<script setup lang="ts">
import { ref, onMounted, onBeforeUnmount, watch } from 'vue'
import { createSearchAPI } from '@/api/ai-search'
import { useRouter } from 'vue-router'
import { showToast, showDialog } from 'vant'
import MarkdownIt from 'markdown-it'
import hljs from 'highlight.js'
import 'highlight.js/styles/github.css'
import ReferenceMaterial from './components/ReferenceMaterial.vue'
import ThinkingProcess from './components/ThinkingProcess.vue'
import WebBrowser from './components/WebBrowser.vue'

const router = useRouter()
const searchText = ref('')
const historyMessages = ref<{ type: 'user' | 'ai', content: string }[]>([])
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

const {
  sessionId,
  connected,
  message,
  loading,
  error,
  sendMessage,
  close,
  clearMessage,
  generateSessionId,
  stopStream
} = createSearchAPI()

sessionId.value = generateSessionId()

const goBack = () => {
  router.back()
}

const handleSearch = () => {
  if (!searchText.value.trim()) {
    showToast('请输入搜索内容')
    return
  }
  
  // 添加用户消息到历史记录
  historyMessages.value.push({
    type: 'user',
    content: searchText.value
  })
  
  // 添加一个空的AI消息占位
  const aiMessage = {
    type: 'ai' as 'ai',
    content: ''
  }
  historyMessages.value.push(aiMessage)
  sendMessage(sessionId.value, searchText.value)
  searchText.value = ''
  scrollToBottom()
  shouldAutoScroll.value = true
}

const handleStopStream = () => {
  stopStream()
  loading.value = false
}

const clearHistory = () => {
  historyMessages.value = []
  clearMessage()
  hasReferences.value = false
  hasThinking.value = false
  thinking.value = false
  thinkingContent.value = ''
  thinkingTime.value = 0
  thinkingDone.value = false
  references.value = []
  referenceCount.value = 0
  sessionId.value = generateSessionId()
}

const shouldAutoScroll = ref(true)
const isUserScrolling = ref(false)
const scrollTimer = ref<ReturnType<typeof setTimeout> | null>(null)
const chatContent = ref<HTMLDivElement>()

const scrollToBottom = () => {
  requestAnimationFrame(() => {
    if (chatContent.value) {
      chatContent.value.scrollTo({
        top: chatContent.value.scrollHeight,
        behavior: 'auto'
      });
    }
  });
}

const isScrolledToBottom = (): boolean => {
  if (!chatContent.value) return true
  
  const { scrollTop, scrollHeight, clientHeight } = chatContent.value
  return scrollHeight - scrollTop - clientHeight < 20
}

const handleScroll = () => {
  if (scrollTimer.value) {
    clearTimeout(scrollTimer.value)
  }
  isUserScrolling.value = true
  shouldAutoScroll.value = isScrolledToBottom()
  scrollTimer.value = setTimeout(() => {
    isUserScrolling.value = false
  }, 150)
}

// 监听消息变化
const watchMessage = (): void => {
  if (message.value) {
    // 查找最后一条AI消息
    const lastAIMessages = historyMessages.value.filter(msg => msg.type === 'ai')
    const lastAIMessage = lastAIMessages[lastAIMessages.length - 1]
    
    if (lastAIMessage) {
      const hasThinkStartTag = message.value.includes('<think>');
      const hasThinkEndTag = message.value.includes('</think>');
      const parsedMessage = parseAIMessage(message.value)
      if (parsedMessage.references.length > 0) {
        references.value = parsedMessage.references
        hasReferences.value = true
        referenceCount.value = parsedMessage.references.length
      }
      if (hasThinkStartTag) {
        hasThinking.value = true
        thinking.value = !hasThinkEndTag
        thinkingContent.value = parsedMessage.thinking
        thinkingDone.value = hasThinkEndTag
        if (hasThinkEndTag && !thinkingTime.value) {
          thinkingTime.value = Math.floor(Math.random() * 5) + 2
        }
      }
      if (!hasThinkStartTag || hasThinkEndTag) {
        lastAIMessage.content = parsedMessage.content
      } else {
        lastAIMessage.content = ''
      }
      if (shouldAutoScroll.value && !isUserScrolling.value) {
        scrollToBottom()
      }
    }
  }
}

// 解析AI消息
const parseAIMessage = (msg: string) => {
  const result = {
    content: '',
    references: [] as any[],
    thinking: '',
    thinkingDone: false
  }
  
  try {
    // 保存原始消息
    let originalMsg = msg;
    
    // 解析引用资料
    const refMatch = originalMsg.match(/联网搜索结果: (.+?)(?=<think>|$)/s);
    if (refMatch && refMatch[1]) {
      try {
        // 提取JSON字符串
        let jsonText = refMatch[1].trim();
        
        // 使用正则表达式直接解析引用资料
        const refRegex = /\{title="([^"]*)"\s*,\s*url="([^"]*)"\s*,\s*content="([^"]*)"\}/g;
        let match;
        const refs = [];
        
        while ((match = refRegex.exec(jsonText)) !== null) {
          refs.push({
            title: match[1] || '',
            url: match[2] || '',
            content: match[3] || ''
          });
        }

        if (refs.length > 0) {
          result.references = refs;
          console.log('成功解析引用资料:', refs.length, '条');
        } else {
          console.log('使用备用方案解析引用资料');
          // 备用方案：尝试标准JSON解析
          try {
            // 替换带引号的属性名中的等号为冒号
            jsonText = jsonText.replace(/(\w+)="([^"]*)"/g, '"$1":"$2"');
            
            // 确保属性名有引号
            jsonText = jsonText.replace(/(\{|\,)\s*(\w+)\s*\:/g, '$1"$2":');
            
            // 处理内部的转义引号
            jsonText = jsonText.replace(/\\"/g, '"').replace(/"{/g, '{').replace(/}"/g, '}');
            
            // 处理双引号问题
            jsonText = jsonText.replace(/=\s*"/g, ':"').replace(/"\s*,/g, '",');
            
            // 在解析前检查是否符合JSON格式
            if (jsonText.startsWith('[{') && jsonText.endsWith('}]')) {
              const parsedRefs = JSON.parse(jsonText);
              
              if (Array.isArray(parsedRefs) && parsedRefs.length > 0) {
                result.references = parsedRefs.map(ref => ({
                  title: ref.title || '',
                  url: ref.url || '',
                  content: ref.content || ''
                }));
              }
            }
          } catch (jsonErr) {
            console.error('备用JSON解析也失败:', jsonErr);
          }
        }
      } catch (e) {
        console.error('解析引用资料JSON失败:', e, '\n原始文本:', refMatch[1]);
      }
      
      // 从原始消息中移除引用资料部分，无论解析成功与否
      originalMsg = originalMsg.replace(/联网搜索结果: .+?(?=<think>|$)/s, '');
    }
    
    // 解析思考过程
    const thinkOpenTag = originalMsg.indexOf('<think>');
    const thinkCloseTag = originalMsg.indexOf('</think>');
    
    if (thinkOpenTag !== -1) {
      if (thinkCloseTag !== -1) {
        // 提取完整的思考内容
        result.thinking = originalMsg.substring(thinkOpenTag + 7, thinkCloseTag).trim();
        result.thinkingDone = true;
        
        // 从原始消息中移除思考过程部分
        originalMsg = originalMsg.replace(/<think>.*?<\/think>/s, '');
      } else {
        // 思考尚未完成，提取部分内容
        result.thinking = originalMsg.substring(thinkOpenTag + 7).trim();
        result.thinkingDone = false;
        
        // 此时还没有最终回答，清空原始消息
        originalMsg = '';
      }
    }
    
    // 剩余的内容就是最终的AI回答
    result.content = originalMsg.trim();
    
  } catch (e) {
    console.error('解析AI消息失败:', e);
  }
  
  return result;
}

// 监听错误
const watchError = (): void => {
  if (error.value) {
    showToast(error.value)
    // 清除错误，防止重复显示
    setTimeout(() => {
      error.value = ''
    }, 100)
  }
}

// 组件挂载时添加滚动事件监听
onMounted(() => {
  if (chatContent.value) {
    chatContent.value.addEventListener('scroll', handleScroll)
  }
})

// 组件卸载前关闭WebSocket
onBeforeUnmount(() => {
  close()
  if (chatContent.value) {
    chatContent.value.removeEventListener('scroll', handleScroll)
  }
  if (scrollTimer.value) {
    clearTimeout(scrollTimer.value)
  }
})

// 直接监听消息变化
watch(message, (newVal) => {
  watchMessage();
});

// 监听错误变化
watch(error, (newVal) => {
  if (newVal) {
    watchError()
  }
})
watch(loading, (newVal: boolean, oldVal: boolean) => {
  if (newVal === false && oldVal === true) {
    // 加载完成时，应重置滚动状态
    shouldAutoScroll.value = true
    // scrollToBottom()
  }
})

// 引用资料状态
const references = ref<any[]>([])
const showReferences = ref(false)
const selectedReference = ref<any>(null)
const showExternalSite = ref(false)
const hasReferences = ref(false)
const referenceCount = ref(0)

// 思考过程状态
const thinking = ref(false)
const thinkingContent = ref('')
const thinkingTime = ref(0)
const thinkingDone = ref(false)
const hasThinking = ref(false)

// 显示引用资料弹出层
const openReferences = () => {
  showReferences.value = true
}

// 选择引用资料
const selectReference = (ref: any) => {
  selectedReference.value = ref
  showDialog({
    title: '您即将离开witdata，跳转到第三方网站',
    message: 'witdata出于为您提供便利的目的向您提供第三方链接，我们不对第三方网站的内容负责，请您审慎访问，保护好您的信息及财产安全。',
    showCancelButton: true,
    cancelButtonText: '取消',
    confirmButtonText: '继续访问',
    confirmButtonColor: '#4080ff',
  }).then(() => {
    showExternalSite.value = true
    showReferences.value = false
  }).catch(() => {
  })
}

// 关闭外部网站浏览
const closeExternalSite = () => {
  showExternalSite.value = false
}
</script>

<template>
  <div class="ai-search-container">
    <div class="header">
      <div class="back-button" @click="goBack">
        <van-icon name="arrow-left" size="24" />
      </div>
      <div class="title">AI搜索</div>
      <div class="right-button" @click="clearHistory">
        <van-icon name="delete" size="20" />
      </div>
    </div>

    <div class="chat-content" ref="chatContent">
      <div v-if="historyMessages.length === 0" class="welcome-wrapper">
        <div class="welcome-message">
          <div class="welcome-icon">
            <van-icon name="search" size="48" color="#4080ff" />
          </div>
          <div class="welcome-text">
            <h2>欢迎使用AI搜索</h2>
            <p>请输入想要搜索的内容，AI将为您提供智能回答</p>
          </div>
        </div>
      </div>
      
      <div v-else class="message-list">
        <div 
          v-for="(msg, index) in historyMessages" 
          :key="index" 
          :class="['message-item', msg.type === 'user' ? 'user-message' : 'ai-message']"
        >
          <template v-if="msg.type === 'user'">
            <div class="message-bubble user-bubble">
              {{ msg.content }}
            </div>
          </template>
          
          <template v-else>
            <div class="ai-message-container">
              <div 
                v-if="hasReferences && index === historyMessages.length - 1" 
                class="references-header" 
                @click="openReferences"
              >
                找到{{ referenceCount }}篇资料作为参考 <van-icon name="arrow" />
              </div>
              
              <div class="message-bubble ai-bubble">
                <div v-if="loading && !hasThinking && msg.content === ''" class="loading-dots">
                  <span></span>
                  <span></span>
                  <span></span>
                </div>
                
                <ThinkingProcess
                  v-if="hasThinking && index === historyMessages.length - 1"
                  :thinking="thinking"
                  :content="thinkingContent"
                  :time="thinkingTime"
                  :done="thinkingDone"
                />
                
                <div v-if="hasThinking && thinkingDone && msg.content" class="separator"></div>
                
                <div 
                  v-if="msg.content" 
                  class="markdown-content typing-effect"
                  v-html="md.render(msg.content)"
                ></div>
              </div>
            </div>
          </template>
        </div>
      </div>
    </div>
    
    <div class="input-area">
      <van-field
        v-model="searchText"
        placeholder="请输入您想要搜索的内容"
        class="search-input"
        :disabled="loading"
        @keyup.enter="handleSearch"
      >
        <template #button>
          <van-button 
            v-if="!loading"
            type="primary" 
            size="small" 
            :disabled="!searchText.trim()" 
            @click="handleSearch"
          >
            搜索
          </van-button>
          <van-button 
            v-else
            type="danger" 
            size="small" 
            @click="handleStopStream"
          >
            <van-icon name="stop" /> 停止
          </van-button>
        </template>
      </van-field>
    </div>

    <ReferenceMaterial
      :show="showReferences"
      @update:show="showReferences = $event"
      :references="references"
      @select="selectReference"
    />
    
    <van-popup
      v-model:show="showExternalSite"
      position="right"
      :style="{ width: '100%', height: '100%' }"
    >
      <WebBrowser
        v-if="showExternalSite"
        :title="selectedReference?.title"
        :url="selectedReference?.url"
        @close="closeExternalSite"
      />
    </van-popup>
  </div>
</template>

<style lang="scss" scoped>
.ai-search-container {
  display: flex;
  flex-direction: column;
  height: 100vh;
  background-color: #f7f8fa;
  position: relative;
  overflow: hidden;
  
  .header {
    display: flex;
    align-items: center;
    padding: 12px 16px;
    background-color: #ffffff;
    box-shadow: 0 1px 4px rgba(0, 0, 0, 0.1);
    position: sticky;
    top: 0;
    left: 0;
    right: 0;
    z-index: 10;
    
    .back-button {
      padding: 4px;
    }
    
    .title {
      flex: 1;
      text-align: center;
      font-size: 18px;
      font-weight: 500;
    }
    
    .right-button {
      padding: 4px;
    }
  }
  
  .chat-content {
    flex: 1;
    overflow-y: auto;
    padding: 16px;
    padding-bottom: 30px;
    
    .welcome-wrapper {
      position: absolute;
      top: 0;
      left: 0;
      right: 0;
      bottom: 80px;
      display: flex;
      align-items: center;
      justify-content: center;
      overflow: hidden;
      
      .welcome-message {
        display: flex;
        flex-direction: column;
        align-items: center;
        justify-content: center;
        padding: 20px;
        text-align: center;
        max-width: 100%;
        
        .welcome-icon {
          margin-bottom: 20px;
          background-color: rgba(64, 128, 255, 0.1);
          border-radius: 50%;
          width: 80px;
          height: 80px;
          display: flex;
          align-items: center;
          justify-content: center;
        }
        
        .welcome-text {
          h2 {
            margin-bottom: 8px;
            color: #333;
          }
          
          p {
            color: #666;
            font-size: 14px;
          }
        }
      }
    }
    
    .message-list {
      display: flex;
      flex-direction: column;
      gap: 16px;
      
      .message-item {
        display: flex;
        margin-bottom: 16px;
        
        &.user-message {
          justify-content: flex-end;
        }
        
        &.ai-message {
          justify-content: flex-start;
        }
        
        .message-bubble {
          max-width: 90%;
          padding: 12px 16px;
          border-radius: 16px;
          word-break: break-word;
          
          &.user-bubble {
            background-color: #4080ff;
            color: white;
            border-top-right-radius: 4px;
            max-width: 80%;
          }
          
          &.ai-bubble {
            background-color: white;
            color: #333;
            border-top-left-radius: 4px;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
            width: 90%;
            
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
              
              &.typing-effect {
                position: relative;
                overflow: hidden;
                
                &::after {
                  content: '|';
                  position: absolute;
                  right: -4px;
                  bottom: 0;
                  color: transparent;
                  animation: cursor-blink 0.8s infinite;
                }
              }
              
              :deep(a) {
                color: #4080ff;
                text-decoration: none;
                cursor: pointer;
              }
              
              :deep(.reference-link) {
                color: #4080ff;
                cursor: pointer;
                font-weight: 500;
                padding: 4px 0;
                display: inline-block;
              }
            }
          }
        }
        
        .ai-message-container {
          display: flex;
          flex-direction: column;
          align-items: flex-start;
          width: 100%;
          
          .references-header {
            background-color: rgba(64, 128, 255, 0.1);
            color: #4080ff;
            padding: 8px 12px;
            border-radius: 16px;
            font-size: 14px;
            cursor: pointer;
            display: flex;
            align-items: center;
            gap: 6px;
            margin-bottom: 8px;
            
            &:hover {
              background-color: rgba(64, 128, 255, 0.15);
            }
            
            .van-icon {
              font-size: 12px;
              margin-left: 2px;
            }
          }
        }
      }
    }
  }
  
  .input-area {
    padding: 12px 16px;
    background-color: white;
    border-top: 1px solid #eee;
    position: fixed;
    bottom: 0;
    left: 0;
    right: 0;
    z-index: 10;
    
    .search-input {
      background-color: #f5f7fa;
      border-radius: 20px;
      
      :deep(.van-field__body) {
        padding-right: 8px;
      }
    }
  }
}

@keyframes dot-flashing {
  0% {
    opacity: 0.2;
  }
  100% {
    opacity: 1;
  }
}

@keyframes fadeIn {
  from { opacity: 0.7; }
  to { opacity: 1; }
}

@keyframes cursor-blink {
  0%, 100% { opacity: 0; }
  50% { opacity: 1; color: #333; }
}
</style>
