<script setup lang="ts">
import { User } from '@/api/user/type';
import YInfo from './components/YInfo.vue';
import YIcon from '@/components/YIcon.vue';
import { onMounted, ref } from 'vue';
import { useUserStore } from '@/store/user';

const showTeacher = ref(false);

onMounted(() => {
    checkRole();
})

const checkRole = () => {
    const userStore = useUserStore();
    let userRoleCode = userStore.getRoleCode;
    console.log(userRoleCode);
    if (userRoleCode == 'TEACHER') {
        showTeacher.value = true;
    }else{
        showTeacher.value = false;
    }
}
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
        <div class="row" v-if="showTeacher">
            <YIcon class="icon" name="pinglun" :size="50" text="课堂管理"></YIcon>
            <YIcon class="icon" name="pinglun" :size="50" text="学生管理"></YIcon>
            <YIcon class="icon" name="pinglun" :size="50" text="教师管理"></YIcon>
            <YIcon class="icon" name="pinglun" :size="50" text="一键出题"></YIcon>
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