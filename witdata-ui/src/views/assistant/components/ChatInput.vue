<!-- src/components/ChatInput.vue -->
<script setup lang="ts">
import { ref } from 'vue';
import { Field, Button } from 'vant';

const props = defineProps<{
    disabled: boolean;
}>();

const emit = defineEmits<{
    (e: 'send', content: string): void;
}>();

const message = ref('');
</script>

<template>
    <div class="chat-input">
        <Field v-model="message" placeholder="请输入..." type="textarea" autosize :disabled="disabled"
            @keyup.enter="emit('send', message)" rows="1" />
        <Button type="primary" :disabled="disabled || !message.trim()" @click="emit('send', message)">
            发送
        </Button>
    </div>
</template>

<style scoped>
.chat-input {
    display: flex;
    gap: 10px;
    padding: 10px;
    background: #fff;
    border-top: 1px solid #eee;
}

:deep(.van-field__control) {
    border-radius: 4px;
    padding: 8px;
    background: #f5f5f5;
}

.van-button {
    white-space: nowrap;
    padding: 0 20px;
}
</style>