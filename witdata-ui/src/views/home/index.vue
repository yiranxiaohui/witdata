<script setup lang="ts">
import OnlineCode from '@/components/icons/OnlineCode.vue';
import { router } from '@/router';
import { invoke } from '@tauri-apps/api/core';
import { onMounted, ref } from 'vue';

const value = ref('');

onMounted(() => {
    invoke('greet', {name: 'Rust'}).then((res) => {
        value.value = res as string;
    })
})

const toOnlineCode = (_event: MouseEvent) => {
    router.push({
        path: '/user/instance/list'
    })
}

</script>

<template>
    <div>
        <div>
            <van-search v-model="value" placeholder="请输入搜索关键词" />
            <van-grid>
                <van-grid-item text="在线编程" @click="toOnlineCode">
                    <template #icon>
                        <OnlineCode></OnlineCode>
                    </template>
                </van-grid-item>
                <van-grid-item icon="photo-o" text="文字" />
                <van-grid-item icon="photo-o" text="文字" />
                <van-grid-item icon="photo-o" text="文字" />
            </van-grid>
        </div>
    </div>
</template>

<style lang="scss" scoped>

</style>