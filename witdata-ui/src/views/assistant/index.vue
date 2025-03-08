<script setup lang="ts">
import { ref } from 'vue';
import { NavBar, Toast } from 'vant';
import MessageList from './components/MessageList.vue';
import ChatInput from './components/ChatInput.vue';
import { useChatStore } from '@/store/chat';

const chatStore = useChatStore();
const showBack = ref(false); // 控制返回按钮显示
</script>

<template>
    <div class="app-container">
        <NavBar :left-arrow="showBack" @click-left="$router.back()" title="智能助教" fixed placeholder />

        <div class="chat-content">
            <MessageList />
        </div>

        <ChatInput @send="chatStore.sendMessage" :disabled="chatStore.loading" />
    </div>
</template>

<style>
.app-container {
    max-width: 768px;
    margin: 0 auto;
    height: 100vh;
    display: flex;
    flex-direction: column;
}

.chat-content {
    flex: 1;
    overflow-y: auto;
    padding: 16px;
    background: #f5f5f5;
}
</style>