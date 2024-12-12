<script setup lang="ts">
import { onMounted } from 'vue';
import { init } from './utils/system';

onMounted(() => {
    init();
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
