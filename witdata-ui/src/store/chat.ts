import { defineStore } from 'pinia'
import { v4 as uuidv4 } from 'uuid'
import { ref } from 'vue'
import type { PersistenceOptions } from 'pinia-plugin-persistedstate'

type MessageType = {
  type: 'user' | 'ai';
  content: string;
} & (
    | {
      hasThinking: true;
      thinking: {
        content: string;
        done: boolean;
        time: number;
        startTime?: number;
      };
      hasReferences?: boolean;
      references?: any[];
      referenceCount?: number;
    }
    | {
      hasThinking?: false;
      thinking?: undefined;
      hasReferences?: boolean;
      references?: any[];
      referenceCount?: number;
    }
  );

import { streamUrl } from '@/api/assistant'
import { fetchEventSource } from '@microsoft/fetch-event-source'
interface Message {
  id: string
  role: 'user' | 'assistant'
  content: string
}

export const usePyChatStore = defineStore('chat', {
  state: () => ({
    messages: [] as Message[],
    loading: false,
    errorMessage: '',
    currentRequestId: '',
    solveText: {} as Message,
  }),

  actions: {
    async sendMessage(content: string) {
      if (this.loading || !content.trim()) return;

      const userMessage: Message = {
        id: uuidv4(),
        role: 'user',
        content,
      };

      this.messages.push(userMessage);
      this.loading = true;

      const request = {
        messages: this.messages,
      };

      const controller = new AbortController();

      try {
        await fetchEventSource(streamUrl, {
          method: 'POST',
          headers: {
            'Content-Type': 'application/json'
          },
          body: JSON.stringify(request),
          signal: controller.signal,
          onmessage: (event) => {
            if (event.data === '[DONE]') {
              controller.abort();
              return;
            }

            try {
              const data = JSON.parse(event.data);
              const delta = data.choices[0]?.delta?.content || '';

              if (delta) {
                const lastMsg = this.messages[this.messages.length - 1];

                if (lastMsg?.role === 'assistant') {
                  lastMsg.content += delta;
                } else {
                  this.messages.push({
                    id: uuidv4(),
                    role: 'assistant',
                    content: delta,
                  });
                }
              }

              this.loading = false;
            } catch (e) {
              this.errorMessage = '消息解析失败';
              console.error(e);
            }
          },
          onclose: () => {
            this.loading = false;
          },
          onerror: (err) => {
            this.errorMessage = '连接异常';
            this.loading = false;
            throw err;
          },
        });
      } catch (error) {
        this.errorMessage = '请求失败';
        this.loading = false;
      }
    },
    async solveProblem(content: string) {
      if (this.loading || !content.trim()) return;

      const userMessage: Message = {
        id: uuidv4(),
        role: 'user',
        content,
      };

      this.messages.push(userMessage);
      this.loading = true;

      const request = {
        messages: this.messages,
      };

      const controller = new AbortController();

      try {
        await fetchEventSource(streamUrl, {
          method: 'POST',
          headers: {
            'Content-Type': 'application/json'
          },
          body: JSON.stringify(request),
          signal: controller.signal,
          onmessage: (event) => {
            if (event.data === '[DONE]') {
              controller.abort();
              return;
            }

            try {
              const data = JSON.parse(event.data);
              const delta = data.choices[0]?.delta?.content || '';

              if (delta) {
                const lastMsg = this.messages[this.messages.length - 1];

                if (lastMsg?.role === 'assistant') {
                  lastMsg.content += delta;
                } else {
                  // this.messages.push({
                  //     id: uuidv4(),
                  //     role: 'assistant',
                  //     content: delta,
                  // });
                  console.log("solveText: ", delta);
                  this.solveText = {
                    id: uuidv4(),
                    role: 'assistant',
                    content: delta,
                  }
                }
              }

              this.loading = false;
            } catch (e) {
              this.errorMessage = '消息解析失败';
              console.error(e);
            }
          },
          onclose: () => {
            this.loading = false;
          },
          onerror: (err) => {
            this.errorMessage = '连接异常';
            this.loading = false;
            throw err;
          },
        });
      } catch (error) {
        this.errorMessage = '请求失败';
        this.loading = false;
      }
    }
  }
});
type ChatSession = {
  id: string;
  messages: MessageType[];
  lastUpdateTime: number;
};

type ConnectionState = {
  socket: WebSocket | null;
  isAssistantConnected: boolean;
  isSearchConnected: boolean;
  assistantSessionId: string;
  searchSessionId: string;
  assistantMessage: string;
  searchMessage: string;
  assistantLoading: boolean;
  searchLoading: boolean;
  error: string;
};

const WS_BASE_URL = "ws://114.132.83.76:1699/api/websocket";
const ASSISTANT_API_URL = "http://114.132.83.76:1699/api/websocket/stream";
const SEARCH_API_URL = "http://114.132.83.76:1699/api/websocket/stream/search";

export const useChatStore = defineStore(
  'chat',
  () => {
    const assistantSessions = ref<Record<string, ChatSession>>({});
    const aiSearchSessions = ref<Record<string, ChatSession>>({});

    const currentAssistantSessionId = ref<string>('');
    const currentSearchSessionId = ref<string>('');

    const connectionState = ref<ConnectionState>({
      socket: null,
      isAssistantConnected: false,
      isSearchConnected: false,
      assistantSessionId: '',
      searchSessionId: '',
      assistantMessage: '',
      searchMessage: '',
      assistantLoading: false,
      searchLoading: false,
      error: ''
    });

    const generateSessionId = (): string => {
      return uuidv4();
    };

    const getCurrentAssistantMessages = () => {
      if (!currentAssistantSessionId.value || !assistantSessions.value[currentAssistantSessionId.value]) {
        return [];
      }
      return assistantSessions.value[currentAssistantSessionId.value].messages;
    };

    const getCurrentSearchMessages = () => {
      if (!currentSearchSessionId.value || !aiSearchSessions.value[currentSearchSessionId.value]) {
        return [];
      }
      return aiSearchSessions.value[currentSearchSessionId.value].messages;
    };

    const saveAssistantMessages = (sessionId: string, messages: MessageType[]) => {
      assistantSessions.value[sessionId] = {
        id: sessionId,
        messages: [...messages],
        lastUpdateTime: Date.now()
      };
      currentAssistantSessionId.value = sessionId;
    };

    const saveSearchMessages = (sessionId: string, messages: MessageType[]) => {
      aiSearchSessions.value[sessionId] = {
        id: sessionId,
        messages: [...messages],
        lastUpdateTime: Date.now()
      };
      currentSearchSessionId.value = sessionId;
    };

    const clearAssistantMessages = (sessionId: string) => {
      if (assistantSessions.value[sessionId]) {
        delete assistantSessions.value[sessionId];
      }
      if (currentAssistantSessionId.value === sessionId) {
        currentAssistantSessionId.value = '';
      }
    };

    const clearSearchMessages = (sessionId: string) => {
      if (aiSearchSessions.value[sessionId]) {
        delete aiSearchSessions.value[sessionId];
      }
      if (currentSearchSessionId.value === sessionId) {
        currentSearchSessionId.value = '';
      }
    };

    const clearAllSessions = () => {
      assistantSessions.value = {};
      aiSearchSessions.value = {};
      currentAssistantSessionId.value = '';
      currentSearchSessionId.value = '';
    };

    const getAssistantSessionList = () => {
      return Object.values(assistantSessions.value).sort((a, b) => b.lastUpdateTime - a.lastUpdateTime);
    };

    const getSearchSessionList = () => {
      return Object.values(aiSearchSessions.value).sort((a, b) => b.lastUpdateTime - a.lastUpdateTime);
    };

    const connectWebSocket = (sessionId: string, type: 'assistant' | 'search') => {
      closeWebSocket();

      const wsUrl = `${WS_BASE_URL}/${sessionId}`;
      console.log('连接WebSocket:', wsUrl);

      try {
        const socket = new WebSocket(wsUrl);
        connectionState.value.socket = socket;

        socket.onopen = () => {
          console.log(`${type} WebSocket已连接`);
          if (type === 'assistant') {
            connectionState.value.isAssistantConnected = true;
            connectionState.value.assistantSessionId = sessionId;
          } else {
            connectionState.value.isSearchConnected = true;
            connectionState.value.searchSessionId = sessionId;
          }
        };

        socket.onmessage = (event) => {
          const data = event.data;
          handleIncomingMessage(data, type);
        };

        socket.onerror = (event) => {
          console.error('WebSocket错误:', event);
          connectionState.value.error = 'WebSocket连接出错';
          if (type === 'assistant') {
            connectionState.value.assistantLoading = false;
          } else {
            connectionState.value.searchLoading = false;
          }
        };

        socket.onclose = () => {
          console.log(`${type} WebSocket连接已关闭`);
          if (type === 'assistant') {
            connectionState.value.isAssistantConnected = false;
          } else {
            connectionState.value.isSearchConnected = false;
          }
        };

        return true;
      } catch (err) {
        console.error('创建WebSocket失败:', err);
        connectionState.value.error = `创建WebSocket失败: ${err instanceof Error ? err.message : String(err)}`;
        return false;
      }
    };

    const handleIncomingMessage = (data: string, type: 'assistant' | 'search') => {
      if (data && data.trim() === 'END') {
        if (type === 'assistant') {
          connectionState.value.assistantLoading = false;
          console.log('AI助教完整消息内容:', connectionState.value.assistantMessage);
        } else {
          connectionState.value.searchLoading = false;
          console.log('AI搜索完整消息内容:', connectionState.value.searchMessage);
        }
        return;
      }

      try {
        const cleanData = data.replace(/^START\s*/g, '');
        if (type === 'assistant') {
          connectionState.value.assistantMessage += cleanData;
        } else {
          connectionState.value.searchMessage += cleanData;
        }
      } catch (e) {
        console.error('处理消息异常:', e);
        if (data.trim()) {
          if (type === 'assistant') {
            connectionState.value.assistantMessage += data.trim();
          } else {
            connectionState.value.searchMessage += data.trim();
          }
        }
      }
    };

    const closeWebSocket = () => {
      if (connectionState.value.socket) {
        try {
          connectionState.value.socket.close();
          console.log('WebSocket连接已关闭');
        } catch (error) {
          console.error('关闭WebSocket时出错:', error);
        }
      }
      connectionState.value.socket = null;
      connectionState.value.isAssistantConnected = false;
      connectionState.value.isSearchConnected = false;
    };

    const stopStream = (type: 'assistant' | 'search') => {
      if (type === 'assistant') {
        console.log('中断AI助教消息:', connectionState.value.assistantMessage);
        connectionState.value.assistantLoading = false;
      } else {
        console.log('中断AI搜索消息:', connectionState.value.searchMessage);
        connectionState.value.searchLoading = false;
      }
      closeWebSocket();
    };

    const sendAssistantMessage = async (sessionId: string, messageText: string) => {
      if (!messageText.trim()) {
        connectionState.value.error = '消息不能为空';
        return;
      }

      connectionState.value.assistantLoading = true;
      connectionState.value.assistantMessage = '';

      try {
        const wsConnected = connectWebSocket(sessionId, 'assistant');
        if (!wsConnected) {
          throw new Error('WebSocket连接失败');
        }

        console.log('发送AI助教POST请求到:', ASSISTANT_API_URL);
        const response = await fetch(ASSISTANT_API_URL, {
          method: 'POST',
          headers: {
            'Content-Type': 'application/json'
          },
          body: JSON.stringify({
            sessionId: sessionId,
            message: messageText,
            type: 'assistant'
          })
        });

        if (!response.ok) {
          throw new Error(`HTTP错误: ${response.status}`);
        }
      } catch (err) {
        console.error('发送AI助教消息失败:', err);
        connectionState.value.error = `发送消息失败: ${err instanceof Error ? err.message : String(err)}`;
        connectionState.value.assistantLoading = false;
        closeWebSocket();
      }
    };

    const sendSearchMessage = async (sessionId: string, messageText: string) => {
      if (!messageText.trim()) {
        connectionState.value.error = '消息不能为空';
        return;
      }

      connectionState.value.searchLoading = true;
      connectionState.value.searchMessage = '';

      try {
        const wsConnected = connectWebSocket(sessionId, 'search');
        if (!wsConnected) {
          throw new Error('WebSocket连接失败');
        }

        console.log('发送AI搜索POST请求到:', SEARCH_API_URL);
        const response = await fetch(SEARCH_API_URL, {
          method: 'POST',
          headers: {
            'Content-Type': 'application/json'
          },
          body: JSON.stringify({
            sessionId: sessionId,
            message: messageText
          })
        });

        if (!response.ok) {
          throw new Error(`HTTP错误: ${response.status}`);
        }
      } catch (err) {
        console.error('发送AI搜索消息失败:', err);
        connectionState.value.error = `发送消息失败: ${err instanceof Error ? err.message : String(err)}`;
        connectionState.value.searchLoading = false;
        closeWebSocket();
      }
    };

    const clearAssistantMessage = () => {
      connectionState.value.assistantMessage = '';
    };

    const clearSearchMessage = () => {
      connectionState.value.searchMessage = '';
    };

    return {
      assistantSessions,
      aiSearchSessions,
      currentAssistantSessionId,
      currentSearchSessionId,
      connectionState,

      generateSessionId,
      getCurrentAssistantMessages,
      getCurrentSearchMessages,
      saveAssistantMessages,
      saveSearchMessages,
      clearAssistantMessages,
      clearSearchMessages,
      clearAllSessions,
      getAssistantSessionList,
      getSearchSessionList,

      sendAssistantMessage,
      sendSearchMessage,
      stopStream,
      closeWebSocket,
      clearAssistantMessage,
      clearSearchMessage
    };
  },
  {
    persist: {
      key: 'witdata-chat-store',
      storage: localStorage,
      paths: ['assistantSessions', 'aiSearchSessions', 'currentAssistantSessionId', 'currentSearchSessionId'],
    } as PersistenceOptions
  }
);
