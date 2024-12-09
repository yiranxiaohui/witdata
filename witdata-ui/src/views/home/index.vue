<script setup lang="ts">
import { invoke } from '@tauri-apps/api/core';
import { onMounted, ref } from 'vue';

const value = ref('');

onMounted(() => {
    invoke('greet', {name: 'Rust'}).then((res) => {
        console.log(res);
        value.value = res as string;
    })
})

</script>

<template>
    <div>{{value}}</div>
</template>

<style lang="scss" scoped>

</style>