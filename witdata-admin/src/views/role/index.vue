<script setup lang="ts">
import { getRoleList } from '@/api/auth';
import type { Role } from '@/api/auth/type';
import { onMounted, ref } from 'vue';

const onShow = ref(false)

const roleList = ref([] as Role[]);

onMounted(() => {
    getRoleList().then((res) => {
        roleList.value = res.data as Role[];
    })
})

</script>

<template>
    <div class="content">
        <el-table :data="roleList" style="width: 100%" stripe border>
            <el-table-column prop="name" label="权限名" />
            <el-table-column prop="code" label="权限编码" />
        </el-table>
    </div>
</template>

<style lang="scss" scoped>

</style>