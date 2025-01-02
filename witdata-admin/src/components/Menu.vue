<script setup lang="ts">
import { ref } from 'vue';

const isCollapse = defineModel("isCollapse");

const handleOpen = () => {

}

const handleClose = () => {

}

</script>

<template>
    <div class="container">
        <el-menu :router="true" default-active="2"
            class="el-menu-vertical"
            active-text-color="#ffd04b"
            background-color="#263445"
            text-color="#fff"
            :collapse="isCollapse"
            @open="handleOpen"
            @close="handleClose"
        >
            <el-menu-item index="/">
                <el-icon><House /></el-icon>
                <span>首页</span>
            </el-menu-item>
            <el-menu-item index="user">
                <el-icon><User /></el-icon>
                <span>用户管理</span>
            </el-menu-item>
            <el-menu-item index="perm">
                <el-icon><View /></el-icon>
                <span>权限管理</span>
            </el-menu-item>
            <el-menu-item index="role">
                <el-icon><Place /></el-icon>
                <span>角色管理</span>
            </el-menu-item>
            <el-menu-item index="docker">
                <el-icon><TakeawayBox /></el-icon>
                <span>Docker管理</span>
            </el-menu-item>
        </el-menu>
    </div>
</template>

<style lang="scss" scoped>
.container {
    display: flex;
    height: 100%;
    width: 100%;
    .el-menu-vertical {
        width: 100%;
        display: flex;
        flex-direction: column;
        align-items: start;
    }
}

</style>