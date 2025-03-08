// src/stores/chat.ts
import { defineStore } from 'pinia'
import { fetchEventSource } from '@microsoft/fetch-event-source'
import { v4 as uuidv4 } from 'uuid'
import { streamUrl } from '@/api/assistant'

interface Message {
    id: string
    role: 'user' | 'assistant'
    content: string
}

export const useChatStore = defineStore('chat', {
    state: () => ({
        messages: [] as Message[],
        loading: false,
        errorMessage: '',
        currentRequestId: ''
    }),

    actions: {
        // src/stores/chat.ts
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
        }
    }
})