<script setup lang="ts">
import { UserVO } from '@/api/user/type';
import { useUserStore } from '@/store/user';
import { onMounted, onUpdated, ref } from 'vue';

let user = ref({} as UserVO)

onMounted(() => {
    const useStore = useUserStore();
    user.value = useStore.getUserVO;
})

onUpdated(() => {
    const useStore = useUserStore();
    user.value = useStore.getUserVO;
})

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
    background-image: url('http://120.25.125.227:19000/yanmeng/background/my.jpg');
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