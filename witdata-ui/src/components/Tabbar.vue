<script setup lang="ts">
import { getSessionList } from '@/api/message';
import { SessionInfo } from '@/api/message/type';
import { onMounted, ref } from 'vue';
import Index from './icons/tabbar/Index.vue';
import ActiveIndex from './icons/tabbar/ActiveIndex.vue';
import Teacher from './icons/tabbar/Teacher.vue';
import ActiveTeacher from './icons/tabbar/ActiveTeacher.vue';
import Community from './icons/tabbar/Community.vue';
import ActiveCommunity from './icons/tabbar/ActiveCommunity.vue';
import Message from './icons/tabbar/Message.vue';
import ActiveMessage from './icons/tabbar/ActiveMessage.vue';
import My from './icons/tabbar/My.vue';
import ActiveMy from './icons/tabbar/ActiveMy.vue';

const active = ref(0)
const list = ref([] as SessionInfo[])
const unreadCounts = ref(0)
const tabbars = ref([
    { url: "/home", title: "主页", icon: Index, activeIcon: ActiveIndex },
    { url: "/teacher", title: "助手", icon: Teacher, activeIcon: ActiveTeacher },
    { url: "/community", title: "社区", icon: Community, activeIcon: ActiveCommunity },
    { url: "/message", title: "消息", icon: Message, activeIcon: ActiveMessage },
    { url: "/my", title: "我的", icon: My, activeIcon: ActiveMy }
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
                    <div>
                        <div v-if="active === index">
                            <component :is="item.activeIcon"></component>
                        </div>
                        <div v-else>
                            <component :is="item.icon"></component>
                        </div>
                    </div>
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
