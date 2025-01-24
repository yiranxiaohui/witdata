<script setup lang="ts">
import { getSessionList } from '@/api/message';
import { SessionInfo } from '@/api/message/type';
import { onMounted, ref } from 'vue';
const active = ref(0)
const list = ref([] as SessionInfo[])
const unreadCounts = ref(0)
const tabbars = ref([
    { url: "/home", title: "主页", icon: "/src/assets/tabbar/index" },
    { url: "/teacher", title: "助手", icon: "/src/assets/tabbar/teacher" },
    { url: "/community", title: "社区", icon: "/src/assets/tabbar/community" },
    { url: "/message", title: "消息", icon: "/src/assets/tabbar/message" },
    { url: "/my", title: "我的", icon: "/src/assets/tabbar/my" }
])



onMounted(() => {
    getSessionList().then((res) => {
        for(let i of res.data as SessionInfo[]) {
            unreadCounts.value += i.unreadCounts
        }
    });
})
</script>


<template>
    <div class="container">
        <van-tabbar route v-model="active">
            <van-tabbar-item v-for="(item, index) in tabbars" replace :to="item.url">
                <span class="title">{{ item.title }}</span>
                <template #icon="" class="icon">
                    <van-badge v-if="index == 3 && unreadCounts > 0" :content="unreadCounts">
                        <img :src="active == index ? item.icon+'-active.png' : item.icon+'.png'"/>
                    </van-badge>
                    <img v-else="index == 3 && unreadCounts > 0" :src="active == index ? item.icon+'-active.png' : item.icon+'.png'"/>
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
