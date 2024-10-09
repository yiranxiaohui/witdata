<script setup lang="ts">
import { ref } from 'vue';
const active = ref(0)
const tabbars = ref([
    { url: "/home", title: "主页", icon: "/tabbar/index" },
    { url: "/teacher", title: "助教", icon: "/tabbar/teacher" },
    { url: "/community", title: "社区", icon: "/tabbar/community" },
    { url: "/message", title: "消息", icon: "/tabbar/message" },
    { url: "/my", title: "我的", icon: "/tabbar/my" }
])
</script>


<template>
    <div class="container">
        <van-tabbar route v-model="active">
            <van-tabbar-item v-for="(item, index) in tabbars" replace :to="item.url">
                <span class="title">{{ item.title }}</span>
                <template #icon="" class="icon">
                    <img :src="active == index ? item.icon+'-active.png' : item.icon+'.png'"/>
                </template>
            </van-tabbar-item>
        </van-tabbar>
    </div>
</template>

<style scoped lang="scss">
.container {
    display: flex;
    flex-basis: 50px;
}
</style>
