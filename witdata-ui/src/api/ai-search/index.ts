import { ref } from 'vue'

const API_BASE_URL = "http://114.132.83.76:1699/api/websocket/stream/search"
const WS_BASE_URL = "ws://114.132.83.76:1699/api/websocket"

export function createSearchAPI() {
  const sessionId = ref('')
  const connected = ref(false)
  const message = ref('')
  const loading = ref(false)
  const error = ref('')
  let socket: WebSocket | null = null

  const generateSessionId = () => {
    return 'chat_' + Date.now().toString() + '_' + Math.random().toString(36).substring(2, 11);
  }

  const connectWebSocket = (sid: string) => {
    if (socket) {
      socket.close()
    }
    
    const wsUrl = `${WS_BASE_URL}/${sid}`
    console.log('连接WebSocket:', wsUrl)
    
    try {
      socket = new WebSocket(wsUrl)
      
      socket.onopen = () => {
        console.log('WebSocket已连接')
        connected.value = true
      }
      
      socket.onmessage = (event) => {
        const data = event.data
        handleIncomingMessage(data)
        message.value = message.value
      }
      
      socket.onerror = (event) => {
        console.error('WebSocket错误:', event)
        error.value = 'WebSocket连接出错'
        loading.value = false
      }
      
      socket.onclose = () => {
        console.log('WebSocket连接已关闭')
        connected.value = false
      }
      
      return true
    } catch (err) {
      console.error('创建WebSocket失败:', err)
      error.value = `创建WebSocket失败: ${err instanceof Error ? err.message : String(err)}`
      return false
    }
  }
  
  const handleIncomingMessage = (data: string) => {
    
    if (data && data.trim() === 'END') {
      loading.value = false

      console.log('==================================');
      console.log('📝 完整消息内容:');
      console.log(message.value);
      console.log('==================================');
      
      return
    }
    
    try {
      const cleanData = data.replace(/^START\s*/g, '')
      message.value += cleanData
    } catch (e) {
      console.error('处理消息异常:', e);
      if (data.trim()) {
        message.value += data.trim()
      }
    }
  }

  const closeWebSocket = () => {
    if (socket) {
      try {
        socket.close()
        console.log('WebSocket连接已关闭')
      } catch (error) {
        console.error('关闭WebSocket时出错:', error)
      }
    }
    socket = null
    connected.value = false
  }

  const stopStream = () => {
    console.log('==================================');
    console.log('📝 中断时的消息内容:');
    console.log(message.value);
    console.log('==================================');
    
    closeWebSocket()
    
    loading.value = false
  }
  
  const sendMessage = async (sid: string, messageText: string) => {
    if (!messageText.trim()) {
      error.value = '消息不能为空'
      return
    }
    
    loading.value = true
    message.value = ''
    
    try {
      if (!sid) {
        sid = generateSessionId()
        sessionId.value = sid
      } else {
        sessionId.value = sid
      }
      
      // 先建立WebSocket连接
      const wsConnected = connectWebSocket(sid)
      
      if (!wsConnected) {
        throw new Error('WebSocket连接失败')
      }
      
      // 发送HTTP请求触发流式响应
      console.log('发送POST请求到:', API_BASE_URL)
      const response = await fetch(API_BASE_URL, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json'
        },
        body: JSON.stringify({
          sessionId: sid,
          message: messageText
        })
      })
      
      if (!response.ok) {
        throw new Error(`HTTP错误: ${response.status}`)
      }
    } catch (err) {
      console.error('发送消息失败:', err)
      error.value = `发送消息失败: ${err instanceof Error ? err.message : String(err)}`
      loading.value = false
      closeWebSocket()
    }
  }
  
  const clearMessage = () => {
    message.value = ''
  }
  
  return {
    sessionId,
    connected,
    message,
    loading,
    error,
    sendMessage,
    close: closeWebSocket,
    clearMessage,
    generateSessionId,
    stopStream
  }
}
