import { useChatStore } from '@/store/chat';

export function createAssistantAPI() {
    const chatStore = useChatStore();

    return {
        get sessionId() { return { value: chatStore.connectionState.assistantSessionId } },
        get connected() { return { value: chatStore.connectionState.isAssistantConnected } },
        get message() { return { value: chatStore.connectionState.assistantMessage } },
        get loading() { return { value: chatStore.connectionState.assistantLoading } },
        get error() { return { value: chatStore.connectionState.error } },

        sendMessage: (sessionId: string, message: string) => chatStore.sendAssistantMessage(sessionId, message),
        close: () => { },
        clearMessage: () => chatStore.clearAssistantMessage(),
        generateSessionId: () => chatStore.generateSessionId(),
        stopStream: () => chatStore.stopStream('assistant')
    };
}

export const getApiUrl = (endpoint: string): string => {
    const baseUrl = "http://localhost:12800";
    return `${baseUrl}/oneapi${endpoint}`;
};

export const streamUrl = getApiUrl('/chat/stream');
