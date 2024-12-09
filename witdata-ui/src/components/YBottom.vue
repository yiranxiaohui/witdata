<script setup lang="ts">
import { ref } from 'vue';
const active = ref(0)
const tabbars = ref([
    { url: "/home", title: "主页", icon: "/src/assets/tabbar/index" },
    { url: "/teacher", title: "助手", icon: "/src/assets/tabbar/teacher" },
    { url: "/community", title: "社区", icon: "/src/assets/tabbar/community" },
    { url: "/message", title: "消息", icon: "/src/assets/tabbar/message" },
    { url: "/my", title: "我的", icon: "/src/assets/tabbar/my" }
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
