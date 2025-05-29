import { defineStore } from 'pinia'
import { v4 as uuidv4 } from 'uuid'
import { ref } from 'vue'
import type { PersistenceOptions } from 'pinia-plugin-persistedstate'
import { useUserStore } from './user';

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

type ChatSession = {
  id: string;
  messages: MessageType[];
  lastUpdateTime: number;
};

type ConnectionState = {
  socket: WebSocket | null;
  isAssistantConnected: boolean;
  isSearchConnected: boolean;
  isAnalysisConnected: boolean;
  assistantSessionId: string;
  searchSessionId: string;
  analysisSessionId: string;
  assistantMessage: string;
  searchMessage: string;
  analysisMessage: string;
  assistantLoading: boolean;
  searchLoading: boolean;
  analysisLoading: boolean;
  references: FileReference[];
  error: string;
};

type FileReference = {
  fileName: string
  type: 'code' | 'document' | 'image'
  content: string
}

const WS_BASE_URL = import.meta.env.VITE_WS_BASE_URL;
const ASSISTANT_API_URL = import.meta.env.VITE_ASSISTANT_API_URL;
const ANALYSIS_API_URL = import.meta.env.VITE_ANALYSIS_API_URL;
const SEARCH_API_URL = import.meta.env.VITE_SEARCH_API_URL;
const DIFY_API_KEY = 'app-zfSg9FueN3i8dwwtbaGeD8vK';
const DIFY_API_URL = import.meta.env.VITE_DIFY_API_URL;

export const useChatStore = defineStore(
  'chat',
  () => {
    const assistantSessions = ref<Record<string, ChatSession>>({});
    const aiSearchSessions = ref<Record<string, ChatSession>>({});
    const analysisSessions = ref<Record<string, ChatSession>>({});

    const currentAssistantSessionId = ref<string>('');
    const currentSearchSessionId = ref<string>('');
    const currentAnalysisSessionId = ref<string>('');

    const connectionState = ref<ConnectionState>({
      socket: null,
      isAssistantConnected: false,
      isSearchConnected: false,
      isAnalysisConnected: false,
      assistantSessionId: '',
      searchSessionId: '',
      analysisSessionId: '',
      assistantMessage: '',
      searchMessage: '',
      analysisMessage: '',
      assistantLoading: false,
      searchLoading: false,
      analysisLoading: false,
      references: [],
      error: ''
    });

    const difyConnectionState = ref<ConnectionState>({
      socket: null,
      isAssistantConnected: false,
      isSearchConnected: false,
      isAnalysisConnected: false,
      assistantSessionId: '',
      searchSessionId: '',
      analysisSessionId: '',
      assistantMessage: '',
      searchMessage: '',
      analysisMessage: '',
      assistantLoading: false,
      searchLoading: false,
      analysisLoading: false,
      error: '',
      references: []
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

    const getCurrentAnalysisMessages = () => {
      if (!currentAnalysisSessionId.value || !analysisSessions.value[currentAnalysisSessionId.value]) {
        return [];
      }
      return analysisSessions.value[currentAnalysisSessionId.value].messages;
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

    const saveAnalysisMessages = (sessionId: string, messages: MessageType[]) => {
      analysisSessions.value[sessionId] = {
        id: sessionId,
        messages: [...messages],
        lastUpdateTime: Date.now()
      };
      currentAnalysisSessionId.value = sessionId;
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

    const clearAnalysisMessages = (sessionId: string) => {
      if (analysisSessions.value[sessionId]) {
        delete analysisSessions.value[sessionId];
      }
      if (currentAnalysisSessionId.value === sessionId) {
        currentAnalysisSessionId.value = '';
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

    const getAnalysisSessionList = () => {
      return Object.values(analysisSessions.value).sort((a, b) => b.lastUpdateTime - a.lastUpdateTime);
    };

    const connectWebSocket = (sessionId: string, type: 'assistant' | 'search' | 'analysis') => {
      closeWebSocket();

      const wsUrl = `${WS_BASE_URL}/${sessionId}`;
      // const wsUrl = `${WS_BASE_URL}`;
      console.log('连接WebSocket:', wsUrl);

      try {
        const socket = new WebSocket(wsUrl);
        connectionState.value.socket = socket;

        socket.onopen = () => {
          console.log(`${type} WebSocket已连接`);
          if (type === 'assistant') {
            connectionState.value.isAssistantConnected = true;
            connectionState.value.assistantSessionId = sessionId;
          } else if (type === 'search') {
            connectionState.value.isSearchConnected = true;
            connectionState.value.searchSessionId = sessionId;
          } else if (type === 'analysis') {
            connectionState.value.isAnalysisConnected = true;
            connectionState.value.analysisSessionId = sessionId;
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
          } else if (type === 'search') {
            connectionState.value.searchLoading = false;
          } else if (type === 'analysis') {
            connectionState.value.analysisLoading = false;
          }
        };

        socket.onclose = () => {
          console.log(`${type} WebSocket连接已关闭`);
          if (type === 'assistant') {
            connectionState.value.isAssistantConnected = false;
          } else if (type === 'search') {
            connectionState.value.isSearchConnected = false;
          } else if (type === 'analysis') {
            connectionState.value.isAnalysisConnected = false;
          }
        };

        return true;
      } catch (err) {
        console.error('创建WebSocket失败:', err);
        connectionState.value.error = `创建WebSocket失败: ${err instanceof Error ? err.message : String(err)}`;
        return false;
      }
    };

    const handleIncomingMessage = (data: string, type: 'assistant' | 'search' | 'analysis') => {
      if (data && data.trim() === 'END') {
        if (type === 'assistant') {
          connectionState.value.assistantLoading = false;
          console.log('AI助教完整消息内容:', connectionState.value.assistantMessage);
        } else if (type === 'search') {
          connectionState.value.searchLoading = false;
          console.log('AI搜索完整消息内容:', connectionState.value.searchMessage);
        } else if (type === 'analysis') {
          connectionState.value.analysisLoading = false;
          console.log('AI分析完整消息内容:', connectionState.value.analysisMessage);
        }
        return;
      }

      try {
        const cleanData = data.replace(/^START\s*/g, '');
        if (type === 'assistant') {
          connectionState.value.assistantMessage += cleanData;
        } else if (type === 'search') {
          connectionState.value.searchMessage += cleanData;
        } else if (type === 'analysis') {
          connectionState.value.analysisMessage += cleanData;
        }
      } catch (e) {
        console.error('处理消息异常:', e);
        if (data.trim()) {
          if (type === 'assistant') {
            connectionState.value.assistantMessage += data.trim();
          } else if (type === 'search') {
            connectionState.value.searchMessage += data.trim();
          } else if (type === 'analysis') {
            connectionState.value.analysisMessage += data.trim();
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
      connectionState.value.isAnalysisConnected = false;
    };

    const stopStream = (type: 'assistant' | 'search' | 'analysis') => {
      if (type === 'assistant') {
        console.log('中断AI助教消息:', connectionState.value.assistantMessage);
        connectionState.value.assistantLoading = false;
      } else if (type === 'search') {
        console.log('中断AI搜索消息:', connectionState.value.searchMessage);
        connectionState.value.searchLoading = false;
      } else if (type === 'analysis') {
        console.log('中断AI分析消息:', connectionState.value.analysisMessage);
        connectionState.value.analysisLoading = false;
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
    const sendDifyMessage = async (sessionId: string, messageText: string) => {
      if (!messageText.trim()) {
        connectionState.value.error = '消息不能为空';
        return;
      }

      connectionState.value.assistantLoading = true;
      connectionState.value.assistantMessage = '';

      try {
        // const wsConnected = connectWebSocket(sessionId, 'assistant');
        // if (!wsConnected) {
        //   throw new Error('WebSocket连接失败');
        // }

        console.log('发送AI助教POST请求到:', DIFY_API_URL);
        const response = await fetch(`${DIFY_API_URL}/chat-messages`, {
          method: 'POST',
          headers: {
            'Authorization': `Bearer ${DIFY_API_KEY}`,
            'Content-Type': 'application/json',
          },
          body: JSON.stringify({
            conversation_id: "",
            inputs: {},
            query: messageText,
            response_mode: 'streaming',
            user: useUserStore().user.id ? useUserStore().user.id : '1234567890',
          }),
        })

        if (!response.ok) {
          throw new Error(`HTTP错误: ${response.status}`);
        }

        const reader = response.body?.getReader()
        let assistantMessage = ''
        let references: FileReference[] = []
        while (reader) {
          const { done, value } = await reader.read()
          if (done) break
    
          const chunk = new TextDecoder().decode(value)
          const lines = chunk.split('\n').filter(line => line.trim())
    
          for (const line of lines) {
            if (line.startsWith('data: ')) {
              try {
                const data = JSON.parse(line.slice(5))
                if (data.event === 'message') {
                  assistantMessage += data.answer
                  // 更新最后一条消息
                  connectionState.value.assistantMessage = assistantMessage
                } else if (data.event === 'message_end') {
                  connectionState.value.assistantSessionId = data.conversation_id
                  // 处理文件引用（这里使用示例数据，实际应该从 API 响应中获取）
                  if (data.metadata) {
                    // references = data.metadata.retriever_resources
                    const retriever_resources = data.metadata.retriever_resources   
                    references = retriever_resources.map((resource: any) => ({
                      fileName: resource.document_name,
                      type: resource.data_source_type,
                      content: resource.content
                    }))
                  }
                }
                // 完成思考，更新消息
                connectionState.value.assistantLoading = false
                connectionState.value.references = references
              } catch (e) {
                console.error('解析响应数据失败:', e)
              }
            }
          }
        }
      } catch (err) {
        console.error('发送AI助教消息失败:', err);
        connectionState.value.error = `发送消息失败: ${err instanceof Error ? err.message : String(err)}`;
        connectionState.value.assistantLoading = false;
        // closeWebSocket();
      }
    };

    const sendSearchMessage = async (sessionId: string, messageText: string, model?: string, onReferencesFound?: (references: any[]) => void) => {
      if (!messageText.trim()) {
        connectionState.value.error = '消息不能为空';
        return;
      }

      connectionState.value.searchLoading = true;
      connectionState.value.searchMessage = '';

      try {
        // 首先调用搜索API获取参考资料
        console.log('调用搜索API获取参考资料');
        const searchUrl = `${import.meta.env.VITE_BASE_URL}/api/tools/search/tavily?message=${encodeURIComponent(messageText)}&maxResults=5`;
        
        const searchResponse = await fetch(searchUrl, {
          method: 'GET',
          headers: {
            'Content-Type': 'application/json'
          }
        });

        let references: any[] = [];
        if (searchResponse.ok) {
          const rawReferences = await searchResponse.json();
          console.log('搜索结果:', rawReferences);
          
          // 清理搜索结果中的双引号
          references = rawReferences.map((ref: any) => ({
            title: (ref.title || '').replace(/^"(.*)"$/, '$1'),
            url: (ref.url || '').replace(/^"(.*)"$/, '$1'),
            content: (ref.content || '').replace(/^"(.*)"$/, '$1')
          }));
          
          // 通过回调将参考资料传递给前端
          if (onReferencesFound && references.length > 0) {
            onReferencesFound(references);
          }
        } else {
          console.warn('搜索API调用失败:', searchResponse.status);
        }

        // 构建包含参考资料的prompt
        let enhancedMessage = messageText;
        if (references && references.length > 0) {
          const referenceText = references.map((ref, index) => 
            `参考资料${index + 1}:\n标题: ${ref.title}\n链接: ${ref.url}\n内容: ${ref.content}\n`
          ).join('\n');
          
          enhancedMessage = `用户问题: ${messageText}\n\n以下是相关的参考资料，请基于这些资料来回答用户的问题:\n\n${referenceText}\n\n请根据以上参考资料回答用户的问题。`;
        }

        const wsConnected = connectWebSocket(sessionId, 'search');
        if (!wsConnected) {
          throw new Error('WebSocket连接失败');
        }

        console.log('发送AI搜索POST请求到:', SEARCH_API_URL);
        
        const requestBody: any = {
          sessionId: sessionId,
          message: enhancedMessage
        };
        
        if (model) {
          requestBody.model = model;
        }
        
        const response = await fetch(SEARCH_API_URL, {
          method: 'POST',
          headers: {
            'Content-Type': 'application/json'
          },
          body: JSON.stringify(requestBody)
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

    const sendAnalysisMessage = async (sessionId: string, messageText: string, model?: string) => {
      if (!messageText.trim()) {
        connectionState.value.error = '消息不能为空';
        return;
      }

      connectionState.value.analysisLoading = true;
      connectionState.value.analysisMessage = '';

      try {
        const wsConnected = connectWebSocket(sessionId, 'analysis');
        if (!wsConnected) {
          throw new Error('WebSocket连接失败');
        }

        console.log('发送AI分析POST请求到:', ANALYSIS_API_URL);
        
        const requestBody: any = {
          sessionId: sessionId,
          message: messageText
        };
        
        if (model) {
          requestBody.model = model;
        }
        
        const response = await fetch(ANALYSIS_API_URL, {
          method: 'POST',
          headers: {
            'Content-Type': 'application/json'
          },
          body: JSON.stringify(requestBody)
        });

        if (!response.ok) {
          throw new Error(`HTTP错误: ${response.status}`);
        }
      } catch (err) {
        console.error('发送AI分析消息失败:', err);
        connectionState.value.error = `发送消息失败: ${err instanceof Error ? err.message : String(err)}`;
        connectionState.value.analysisLoading = false;
        closeWebSocket();
      }
    };

    const clearAssistantMessage = () => {
      connectionState.value.assistantMessage = '';
    };

    const clearSearchMessage = () => {
      connectionState.value.searchMessage = '';
    };

    const clearAnalysisMessage = () => {
      connectionState.value.analysisMessage = '';
    };

    return {
      assistantSessions,
      aiSearchSessions,
      analysisSessions,
      currentAssistantSessionId,
      currentSearchSessionId,
      currentAnalysisSessionId,
      connectionState,
      difyConnectionState,

      generateSessionId,
      getCurrentAssistantMessages,
      getCurrentSearchMessages,
      getCurrentAnalysisMessages,
      saveAssistantMessages,
      saveSearchMessages,
      saveAnalysisMessages,
      clearAssistantMessages,
      clearSearchMessages,
      clearAnalysisMessages,
      clearAllSessions,
      getAssistantSessionList,
      getSearchSessionList,
      getAnalysisSessionList,

      sendAssistantMessage,
      sendDifyMessage,
      sendSearchMessage,
      sendAnalysisMessage,
      stopStream,
      closeWebSocket,
      clearAssistantMessage,
      clearSearchMessage,
      clearAnalysisMessage
    };
  },
  {
    persist: {
      key: 'witdata-chat-store',
      storage: localStorage,
      paths: ['assistantSessions', 'aiSearchSessions', 'analysisSessions', 'currentAssistantSessionId', 'currentSearchSessionId', 'currentAnalysisSessionId'],
    } as PersistenceOptions
  }
);
