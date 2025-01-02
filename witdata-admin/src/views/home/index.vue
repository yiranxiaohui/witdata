<script setup lang="ts">
import Menu from '@/components/Menu.vue';

import { ref } from 'vue';

const isCollapse = ref(false);
</script>

<template>
    <div class="container">
        <div class="aside">
            <Menu v-model:isCollapse="isCollapse"></Menu>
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
        width: 150px;
        height: 100%;
    }
    .body {
        width: 100%;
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