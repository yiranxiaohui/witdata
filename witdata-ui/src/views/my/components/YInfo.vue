<script setup lang="ts">
import { User } from '@/api/user/type';
import { router } from '@/router';
import { useUserStore } from '@/store/user';
import { onMounted, onUpdated, ref } from 'vue';

const user = ref({} as User)

onMounted(async () => {
    const useStore = useUserStore();
    user.value = await useStore.doGetUserInfo();
})

onUpdated(async () => {
    const useStore = useUserStore();
    user.value = await useStore.doGetUserInfo();
})

const check = () => {
    const useStore = useUserStore();
    const isLogin = useStore.getIsLogin;
    return isLogin;
}

const goLogin = () => {
    router.push("/login");
}

</script>

<template>
    <div class="container">
        <div class="content" v-if="check()">
            <div class="avatar">
                <VanImage :src="user.avatar" width="80" height="80" :round="true"></VanImage>
            </div>
            <div class="text">
                <p>{{ user.nickname }}</p>
            </div>
        </div>
        <div class="content" v-else @click="goLogin">
            <div class="avatar">
                <VanImage :src="user.avatar" width="80" height="80" :round="true"></VanImage>
            </div>
            <div class="text">
                <p>请你先登录</p>
            </div>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.container {
    flex-basis: 120px;
    display: flex;
    align-items: center;
    justify-content: center;
    .content {
        width: 100%;
        height: 100%;
        display: flex;
        flex-direction: row;
        align-items: center;
        background-image: url('http://web.yunnet.top:12900/witdata/background/my.jpg');
        background-position: center center;
        background-repeat: no-repeat;
        background-size: cover; /* 让背景图基于容器大小伸缩 */
        .avatar {
            padding-left: 10%;
        }
        .text {
            padding-left: 10%;
            color: white;
        }
    }

}
</style>