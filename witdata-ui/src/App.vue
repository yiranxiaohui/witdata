<script setup lang="ts">
import { onMounted } from 'vue';
import { useAuthStore } from './store/auth';
import { useMessageStore } from './store/message';

onMounted(async () => {
    const authStore = useAuthStore();
    await authStore.init();
    const messageStore = useMessageStore();
    await messageStore.init();
})
</script>

<template>
    <RouterView />
</template>

<style lang="scss">
html, body {
    height: 100%;
    width: 100%;
}
#app {
    display: flex;
    flex-direction: column;
    height: 100%;
    width: 100%;
}
@import "@/assets/iconfont.css";
</style>
