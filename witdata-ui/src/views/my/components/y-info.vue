<script setup lang="ts">
import { User } from '@/api/user/type';
import { useUserStore } from '@/store/user';
import { onMounted, onUpdated, ref } from 'vue';

let user = ref({} as User)

onMounted(async () => {
    console.log("-----");
    const useStore = useUserStore();
    user.value = await useStore.getUser;
    console.log(user.value);
})

// onUpdated(async () => {
//     const useStore = useUserStore();
//     user.value = await useStore.getUser;
// })

</script>

<template>
    <div class="container">
        <div class="avatar">
            <VanImage :src="user.avatar" width="80" height="80" :round="true"></VanImage>
        </div>
        <div class="text">
            <p>{{ user.nickname }}</p>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.container {
    display: flex;
    flex-direction: row;
    flex-basis: 120px;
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
    }
}
</style>