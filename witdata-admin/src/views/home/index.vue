<script setup lang="ts">
import { ref } from 'vue';

const isCollapse = ref(false)

const handleOpen = () => {

}

const handleClose = () => {

}


</script>

<template>
    <div class="container">
        <div class="aside">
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
        <div class="body">
            <div class="header">
                <div class="icon" @click="isCollapse = !isCollapse" style="cursor:pointer;">
                    <el-icon v-if="isCollapse" size="40"><Expand /></el-icon>
                    <el-icon v-else size="40"><Fold /></el-icon>
                </div>
                <el-breadcrumb class="breadcrumb" separator="/">
                    <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
                    <el-breadcrumb-item>
                    <a href="/">promotion management</a>
                    </el-breadcrumb-item>
                    <el-breadcrumb-item>promotion list</el-breadcrumb-item>
                    <el-breadcrumb-item>promotion detail</el-breadcrumb-item>
                </el-breadcrumb>
            </div>
            <div class="main">
                <RouterView />
            </div>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.container {
    height: 100%;
    width: 100%;
    display: flex;
    .aside {
        min-width: 125px;
        width: 13%;
        height: 100%;
        .el-menu-vertical {
            height: 100%;
        }
    }
    .body {
        width: 87%;
        display: flex;
        flex-direction: column;
        height: 100%;
        .header {
            height: 6%;
            display: flex;
            background-color: white;
            .icon {
                display: flex;
                align-items: center;
                justify-content: center;
                margin-left: 2%;
                margin-right: 2%;
            }
            .breadcrumb {
                display: flex;

            }
        }
        .main {
            height: 94%;
            background-color: #F5F8FD;
            padding: 2%;
        }
    }
}
</style>