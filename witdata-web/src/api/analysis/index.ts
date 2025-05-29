import { useChatStore } from '@/store/chat';

export function createAnalysisAPI() {
    const chatStore = useChatStore();

    return {
        get sessionId() { return { value: chatStore.connectionState.analysisSessionId } },
        get connected() { return { value: chatStore.connectionState.isAnalysisConnected } },
        get message() { return { value: chatStore.connectionState.analysisMessage } },
        get loading() { return { value: chatStore.connectionState.analysisLoading } },
        get error() { return { value: chatStore.connectionState.error } },

        sendMessage: (sessionId: string, message: string) => chatStore.sendAnalysisMessage(sessionId, message),
        close: () => { },
        clearMessage: () => chatStore.clearAnalysisMessage(),
        generateSessionId: () => chatStore.generateSessionId(),
        stopStream: () => chatStore.stopStream('analysis')
    };
} 