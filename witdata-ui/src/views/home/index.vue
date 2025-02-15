<script setup lang="ts">
import { invoke } from '@tauri-apps/api/core';
import { onMounted, ref } from 'vue';
import Course from './components/Course.vue';
import Resource from './components/Resource.vue';
import Article from './components/Article.vue';
import Module from './components/Module.vue';

const value = ref('');

onMounted(() => {
    invoke('greet').then((res) => {
        value.value = res as string;
    })
})

</script>

<template>
    <div class="content">
        <van-search v-model="value" placeholder="请输入搜索关键词" />
        <div class="swipe">
            <van-swipe class="my-swipe" :autoplay="3000" indicator-color="white">
                <van-swipe-item>
                    <van-image :src="'0.png'" fit="contain"/>
                </van-swipe-item>
            </van-swipe>
        </div>
        <Module style="margin-bottom: 3%;"></Module>
        <Course style="padding-bottom: 3%;"></Course>
        <Resource style="padding-bottom: 3%;"></Resource>
        <Article></Article>
    </div>
</template>

<style lang="scss" scoped>
.content {
    height: 100%;
    display: flex;
    flex-direction: column;
    .swipe {
        margin: 3%;
        display: flex;
    }
}
.course {
    width: 88%;
    background-color: white;
}
</style>