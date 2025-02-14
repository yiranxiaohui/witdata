<script setup lang="ts">
import OnlineCode from '@/components/icons/OnlineCode.vue';
import Search from '@/components/icons/Search.vue';
import Topic from '@/components/icons/Topic.vue';
import { router } from '@/router';
import { invoke } from '@tauri-apps/api/core';
import { onMounted, ref } from 'vue';
import Course from './components/Course.vue';
import Resource from './components/Resource.vue';
import Class from '@/components/icons/Class.vue';
import Article from './components/Article.vue';

const value = ref('');

onMounted(() => {
    invoke('greet').then((res) => {
        value.value = res as string;
    })
})

const toUserCode = (_event: MouseEvent) => {
    router.push({
        name: 'UserCodeList'
    })
}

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
        <van-grid class="margin">
            <van-grid-item text="在线编程" @click="toUserCode">
                <template #icon>
                    <OnlineCode></OnlineCode>
                </template>
            </van-grid-item>
            <van-grid-item icon="photo-o" text="刷题测验">
                <template #icon>
                    <Topic></Topic>
                </template>
            </van-grid-item>
            <van-grid-item icon="photo-o" text="AI搜索">
                <template #icon>
                    <Search></Search>
                </template>
            </van-grid-item>
            <van-grid-item text="课堂管理">
                <template #icon>
                    <Class></Class>
                </template>
            </van-grid-item>
        </van-grid>
        <Course style="padding-bottom: 3%;"></Course>
        <Resource style="padding-bottom: 3%;"></Resource>
        <Article></Article>
    </div>
</template>

<style lang="scss" scoped>
.margin {
    margin: 3%;
    border-radius: 15px;
}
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