<script setup lang="ts">
import { useAuthStore } from '@/store/auth';
import YInfo from './components/YInfo.vue';
import YIcon from '@/components/YIcon.vue';
import { onMounted } from 'vue';

const onLogout = () => {
    const authStore = useAuthStore();
    authStore.logout();
    authStore.goLogin();
}

onMounted(() => {
})

</script>

<template>
    <div class="container">
        <YInfo></YInfo>
        <div class="row">
            <YIcon class="icon" name="tiezi" :size="50" text="帖子"></YIcon>
            <YIcon class="icon" name="pinglun" :size="50" text="评论"></YIcon>
            <YIcon class="icon" name="shoucangjia" :size="50" text="收藏"></YIcon>
            <YIcon class="icon" name="zanguo" :size="50" text="赞过"></YIcon>
        </div>
        <div>
            <VanButton @click="onLogout" type="primary">退出登录</VanButton>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.container {
    display: flex;
    .row {
		height: 10%;
        display: flex;
        background-color: white;
        margin: 3%;
        border-radius: 10px;
        .icon {
            width: 100%;
        }
    }
}
</style>