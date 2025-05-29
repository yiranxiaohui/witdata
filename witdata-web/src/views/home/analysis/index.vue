<script setup lang="ts">
import { ref, onMounted, onBeforeUnmount, watch, computed, defineProps } from 'vue'
import { showToast, Icon, showDialog } from 'vant'
import { useChatStore } from '@/store/chat'
import MessageList from './components/MessageList.vue'
import ChatInput from './components/ChatInput.vue'
import WelcomeMessage from './components/WelcomeMessage.vue'

const props = defineProps({
  embed: { type: Boolean, default: false }
})

type MessageType = {
  type: 'user' | 'ai';
  content: string;
  fileNames?: string[];
} & (
  | { 
      hasThinking: true;
      thinking: {
        content: string;
        done: boolean;
        time: number;
        startTime?: number;
      };
    }
  | {
      hasThinking?: false;
      thinking?: undefined;
    }
);

const chatStore = useChatStore()

const historyMessages = ref<MessageType[]>([])

const sessionId = ref('')
const message = computed(() => chatStore.connectionState.analysisMessage)
const loading = computed(() => chatStore.connectionState.analysisLoading)
const error = computed(() => chatStore.connectionState.error)

const ANALYSIS_PROMPT = `system：我希望你作为一个专业的文件数据分析师，帮助用户分析文件中的内容。
你擅长深度解析文本、数据和复杂信息，能够提取关键见解，识别模式和趋势。
请用专业、准确但通俗易懂的方式回答问题，需要时可以提供分析框架和方法。
风格要求：条理清晰，逻辑性强，分析深入。
提供具体的分析步骤，帮助用户理解分析过程。
对复杂内容进行系统化分解，并逐步引导用户理解分析结果。
如果用户的内容不清晰，可以请求更多信息或澄清。
现在，请根据用户提供的文件内容以及消息，以专业数据分析师的身份提供深度分析。
文件格式为[fileName]<file>fileContent</file>，可能存在多个文件。`

const isFirstMessage = ref(true)

const initSession = () => {
  if (chatStore.currentAnalysisSessionId) {
    sessionId.value = chatStore.currentAnalysisSessionId
    const savedMessages = chatStore.getCurrentAnalysisMessages()
    if (savedMessages && savedMessages.length > 0) {
      historyMessages.value = savedMessages
      isFirstMessage.value = false
    } else {
      isFirstMessage.value = true
    }
  } else {
    sessionId.value = chatStore.generateSessionId()
    chatStore.currentAnalysisSessionId = sessionId.value
    isFirstMessage.value = true
  }
}

initSession()

const handleSendMessage = (messageData: { text: string; model?: string; files: string[]; fileNames: string[] }) => {
  if (!messageData.text.trim()) return
  
  // 构建包含文件内容的完整prompt
  let fullMessage = messageData.text;
  if (messageData.files && messageData.files.length > 0) {
    const fileContents = messageData.files.map((content, index) => {
      const fileName = messageData.fileNames[index] || `文件${index + 1}`;
      return `[${fileName}]<file>\n${content}\n</file>`;
    }).join('\n\n');
    
    fullMessage = `${fileContents}\n\n用户问题：${messageData.text}`;
  }
  
  if (isFirstMessage.value) {
    const promptedMessage = `${ANALYSIS_PROMPT}\n\nuser：${fullMessage}`
    
    historyMessages.value.push({
      type: 'user',
      content: messageData.text,
      fileNames: messageData.fileNames
    })
    
    historyMessages.value.push({
      type: 'ai',
      content: '',
      hasThinking: false
    })
    
    chatStore.sendAnalysisMessage(sessionId.value, promptedMessage, messageData.model)
    isFirstMessage.value = false
  } else {
    historyMessages.value.push({
      type: 'user',
      content: messageData.text,
      fileNames: messageData.fileNames
    })
    
    historyMessages.value.push({
      type: 'ai',
      content: '',
      hasThinking: false
    })
    
    chatStore.sendAnalysisMessage(sessionId.value, fullMessage, messageData.model)
  }
  
  scrollToBottom()
  shouldAutoScroll.value = true
  
  chatStore.saveAnalysisMessages(sessionId.value, historyMessages.value)
}

const handleStopStream = () => {
  chatStore.stopStream('analysis')
  
  const lastIndex = historyMessages.value.length - 1
  if (lastIndex >= 0 && historyMessages.value[lastIndex].type === 'ai') {
    const lastAIMessage = historyMessages.value[lastIndex]
    
    if (lastAIMessage.hasThinking && lastAIMessage.thinking) {
      const thinkingMessage = lastAIMessage as Extract<MessageType, { hasThinking: true }>;
      thinkingMessage.thinking.done = true;
      if (!thinkingMessage.thinking.time || thinkingMessage.thinking.time <= 0) {
        if (thinkingMessage.thinking.startTime) {
          const elapsedTime = Date.now() - thinkingMessage.thinking.startTime;
          thinkingMessage.thinking.time = Math.max(1, Math.round(elapsedTime / 1000));
        } else {
          thinkingMessage.thinking.time = 1;
        }
      }
    }
    if (!lastAIMessage.content && (!lastAIMessage.hasThinking || 
        (lastAIMessage.hasThinking && !lastAIMessage.thinking?.content))) {
      lastAIMessage.content = '分析已中断'
    }
  }
}

const clearHistory = () => {
  showDialog({
    title: '清空确认',
    message: '确定要清空当前会话的所有消息吗？',
    showCancelButton: true,
    cancelButtonText: '取消',
    confirmButtonText: '确定',
    confirmButtonColor: '#4080ff',
  }).then(() => {
    if (loading.value) {
      handleStopStream()
    }
    
    historyMessages.value = []
    chatStore.clearAnalysisMessage()
    
    chatStore.clearAnalysisMessages(sessionId.value)
    
    sessionId.value = chatStore.generateSessionId()
    chatStore.currentAnalysisSessionId = sessionId.value
    
    // 重置为新会话
    isFirstMessage.value = true
    
    showToast('会话已清空')
  }).catch(() => {})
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
      })
    }
  })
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

const parseAIMessage = (msg: string) => {
  const result = {
    content: '',
    thinking: '',
    thinkingDone: false
  }
  
  try {
    let originalMsg = msg;
    
    // 使用正则表达式找到完整的<think></think>标签对
    const thinkTagRegex = /<think>([\s\S]*?)<\/think>/;
    const thinkTagMatch = originalMsg.match(thinkTagRegex);
    
    // 检查是否有完整的思考标签对
    if (thinkTagMatch) {
      // 有完整的标签对
      result.thinking = thinkTagMatch[1].trim();
      result.thinkingDone = true;
      // 移除完整的思考标签及其内容
      originalMsg = originalMsg.replace(thinkTagRegex, '');
    } else {
      // 没有完整的标签对，检查是否有开始标签
      const thinkOpenIndex = originalMsg.indexOf('<think>');
      
      if (thinkOpenIndex !== -1) {
        // 有开始标签，提取开始标签之后的所有内容作为思考内容
        result.thinking = originalMsg.substring(thinkOpenIndex + 7).trim();
        result.thinkingDone = false;
        originalMsg = originalMsg.substring(0, thinkOpenIndex).trim();
      } else {
        // 检查是否有不完整的开始标签（如<think、<th等）
        const partialOpenTagRegex = /<th(?:ink)?(?!\w)/i;
        const partialOpenMatch = originalMsg.match(partialOpenTagRegex);
        
        if (partialOpenMatch) {
          // 找到了不完整的开始标签，从该位置开始的内容都应该被当作思考内容的一部分
          const partialIndex = originalMsg.indexOf(partialOpenMatch[0]);
          // 将整个不完整标签及后续内容都视为思考内容的一部分
          // 但此时将其作为content的一部分，等待完整标签出现时再处理
          originalMsg = originalMsg.substring(0, partialIndex).trim();
        }
      }
    }
    
    // 去除任何可能残留的不完整标签
    originalMsg = originalMsg
      .replace(/<\/?th(?:ink)?(?!\w)[^>]*>/gi, '') // 移除任何不完整的开始或结束标签
      .replace(/<think>/g, '')
      .replace(/<\/think>/g, '');
    
    result.content = originalMsg.trim();
    
  } catch (e) {
    console.error('解析AI消息失败:', e);
  }
  
  return result;
}

const watchMessage = () => {
  if (!message.value) return
  
  const lastIndex = historyMessages.value.length - 1
  if (lastIndex >= 0 && historyMessages.value[lastIndex].type === 'ai') {
    const lastAIMessage = historyMessages.value[lastIndex];
    const parsedMessage = parseAIMessage(message.value);
    const hasThinkStartTag = message.value.includes('<think>');
    const hasThinkEndTag = message.value.includes('</think>');
    
    if (hasThinkStartTag && parsedMessage.thinking.trim() !== '') {
      if (!lastAIMessage.hasThinking) {
        const thinkingMessage: Extract<MessageType, { hasThinking: true }> = {
          ...lastAIMessage,
          hasThinking: true,
          thinking: {
            content: parsedMessage.thinking,
            done: hasThinkEndTag,
            time: 0,
            startTime: Date.now()
          }
        };
        historyMessages.value[lastIndex] = thinkingMessage;
      } else {
        const thinkingMessage = lastAIMessage as Extract<MessageType, { hasThinking: true }>;
        thinkingMessage.thinking.content = parsedMessage.thinking;
        if (hasThinkEndTag && !thinkingMessage.thinking.done) {
          thinkingMessage.thinking.done = true;
          if (thinkingMessage.thinking.startTime) {
            const elapsedTime = Date.now() - thinkingMessage.thinking.startTime;
            thinkingMessage.thinking.time = Math.max(1, Math.round(elapsedTime / 1000));
          } else {
            thinkingMessage.thinking.time = 3; 
          }
        }
      }
    } else if (!hasThinkStartTag && lastAIMessage.hasThinking) {
      const nonThinkingMessage: Extract<MessageType, { hasThinking?: false }> = {
        ...lastAIMessage,
        hasThinking: false,
        thinking: undefined
      };
      
      historyMessages.value[lastIndex] = nonThinkingMessage;
    }
    
    if (!hasThinkStartTag || hasThinkEndTag) {
      historyMessages.value[lastIndex].content = parsedMessage.content;
    }
    
    chatStore.saveAnalysisMessages(sessionId.value, historyMessages.value)
    
    if (shouldAutoScroll.value && !isUserScrolling.value) {
      scrollToBottom()
    }
  }
}

const watchError = (): void => {
  if (error.value) {
    showToast(error.value)
    setTimeout(() => {
      chatStore.connectionState.error = ''
    }, 100)
  }
}

onMounted(() => {
  if (chatContent.value) {
    chatContent.value.addEventListener('scroll', handleScroll)
  }
})

onBeforeUnmount(() => {
  if (chatContent.value) {
    chatContent.value.removeEventListener('scroll', handleScroll)
  }
  if (scrollTimer.value) {
    clearTimeout(scrollTimer.value)
  }
})

watch(message, () => {
  watchMessage()
})

watch(error, (newVal) => {
  if (newVal) {
    watchError()
  }
})

watch(loading, (newVal: boolean, oldVal: boolean) => {
  if (newVal === false && oldVal === true) {
    shouldAutoScroll.value = true
  }
})
</script>

<template>
  <div class="analysis-container" :class="{ embed: props.embed }">
    <div class="web-header">
      <div class="title">深度分析</div>
      <div class="actions">
        <div class="clear-button" @click="clearHistory">
          <Icon name="delete-o" size="16" />
          <span>清空会话</span>
        </div>
      </div>
    </div>
    
    <div class="chat-content" ref="chatContent">
      <WelcomeMessage v-if="historyMessages.length === 0" />
      
      <MessageList
        v-else
        :messages="historyMessages"
        :loading="loading"
      />
    </div>

    <ChatInput 
      :loading="loading"
      @send="handleSendMessage"
      @stop="handleStopStream"
    />
  </div>
</template>

<style lang="scss" scoped>
.analysis-container {
  display: flex;
  flex-direction: column;
  height: 100%;
  min-height: 600px;
  background-color: #fff;
  position: relative;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  width: 100%;
  max-width: 100%;
  margin: 0;
  
  .web-header {
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: 16px 24px;
    border-bottom: 1px solid #ebeef5;
    background-color: #fff;
    position: fixed;
    top: 60px;
    left: 0;
    right: 0;
    z-index: 100;
    box-shadow: 0 2px 6px rgba(0, 0, 0, 0.05);

    .title {
      font-size: 18px;
      font-weight: 500;
      color: #333;
    }
    
    .actions {
      .clear-button {
        display: flex;
        align-items: center;
        gap: 6px;
        padding: 8px 16px;
        background-color: #f5f5f5;
        border-radius: 4px;
        color: #606266;
        font-size: 14px;
        cursor: pointer;
        transition: all 0.2s;
        
        &:hover {
          background-color: #e8e8e8;
        }
      }
    }
  }
  
  .chat-content {
    flex: 1;
    overflow-y: auto;
    padding: 24px;
    margin-top: 60px;
    padding-bottom: 80px;
    background-color: #f7f8fa;
    
    &::-webkit-scrollbar {
      width: 6px;
    }
    
    &::-webkit-scrollbar-thumb {
      background-color: #c0c4cc;
      border-radius: 3px;
    }
    
    &::-webkit-scrollbar-track {
      background-color: #f5f7fa;
    }
  }
  
  &.embed {
    .web-header {
      position: static !important;
      width: 100% !important;
      box-shadow: none;
      border-radius: 0;
      top: 0;
      left: 0;
      right: 0;
      z-index: auto;
    }
    .chat-content {
      margin-top: 0 !important;
      padding-bottom: 80px;
    }
    :deep(.input-area) {
      position: static !important;
      width: 100% !important;
      left: 0;
      right: 0;
      bottom: 0;
      z-index: auto;
      border-top: 1px solid #eee;
      border-radius: 0;
    }
  }
}
</style>