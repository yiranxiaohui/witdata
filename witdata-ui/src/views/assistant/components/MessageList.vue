<template>
    <div class="message-list-container" ref="container">
        <van-list v-model:loading="isLoading" :finished="!loading" :finished-text="finishedText">
            <div v-for="msg in formattedMessages" :key="msg.id" class="message-item">
                <van-cell :class="['message-cell', msg.role]" :label="msg.formattedContent">
                    <template #title>
                        <div class="message-content" v-html="msg.formattedContent"></div>
                    </template>
                </van-cell>
            </div>
        </van-list>

        <!-- <van-loading v-if="loading" size="24px" vertical class="loading-indicator">
            AI正在思考...
        </van-loading> -->
    </div>
</template>

<script setup lang="ts">
import { ref, computed, watch, onUpdated } from 'vue';
import { Cell, List, Loading } from 'vant';
import { storeToRefs } from 'pinia';
import { useChatStore } from '@/store/chat';

const chatStore = useChatStore();
const { messages, loading } = storeToRefs(chatStore);
const container = ref<HTMLDivElement | null>(null);
const finishedText = ref("")

// 格式化消息内容（处理换行符和流式增量）
const formattedMessages = computed(() => {
    finishedText.value = messages.value.length === 0 ? "您好，智能助教为您服务！" : "还有什么想问的吗？"
    return messages.value.map(msg => ({
        ...msg,
        formattedContent: msg.content.replace(/\n/g, '<br>')
    }));
});

// 自动滚动到底部
const scrollToBottom = () => {
    if (container.value) {
        container.value.scrollTop = container.value.scrollHeight;
    }
};

// 监听消息变化自动滚动
watch(messages, () => {
    scrollToBottom();
}, { deep: true });

// 组件更新后滚动（处理流式传输）
onUpdated(() => {
    scrollToBottom();
});

// 加载状态映射
const isLoading = computed(() => loading.value);
</script>

<style scoped lang="scss">
.message-list-container {
    width: 100%;
    flex: 1;
    overflow-y: auto;
    padding: 16px;
    background: #f5f5f5;
    position: relative;
    // 隐藏滚动条核心样式
    scrollbar-width: none; // Firefox
    -ms-overflow-style: none; // IE/Edge
    overflow: -moz-scrollbars-none; // Older Firefox
    overflow-y: auto; // 保持垂直滚动功能

    // WebKit浏览器（Chrome/Safari）滚动条隐藏
    &::-webkit-scrollbar {
        display: none;
    }
}

.message-item {
    margin-bottom: 16px;
}

.message-cell {
    border-radius: 8px;
    margin: 0;
    padding: 12px;

    &.user {
        background: #e8f4ff;
        margin-left: 20%;
    }

    &.assistant {
        background: #fff;
        margin-right: 20%;
    }
}

.message-content {
    word-break: break-word;
    white-space: pre-wrap;
    line-height: 1.6;
}

.loading-indicator {
    position: sticky;
    bottom: 0;
    padding: 16px;
    background: #f5f5f5;
    text-align: center;
}

:deep(.van-cell__value) {
    color: #999;
    font-size: 12px;
    margin-top: 4px;
}

:deep(.van-cell__label) {
    display: none;
}

// 过渡动画
.message-item {
    transition: all 0.3s ease;

    &:last-child {
        margin-bottom: 60px;
    }
}
</style>