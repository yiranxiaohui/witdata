<script setup lang="ts">
import { getRoleList } from '@/api/auth';
import type { Role } from '@/api/auth/type';
import { onMounted, ref } from 'vue';
import YAddRole from './components/YAddRole.vue';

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
        <div class="header">
            <el-button @click="onShow = true" type="primary">添加</el-button>
        </div>
        <el-table :data="roleList" style="width: 100%" stripe border>
            <el-table-column prop="name" label="权限名" />
            <el-table-column prop="code" label="权限编码" />
        </el-table>
    </div>
    <YAddRole v-model:on-show="onShow"></YAddRole>
</template>

<style lang="scss" scoped>
.content {
    background-color: white;
    padding: 1%;
    .header {
        padding: 1%;
    }
}
</style>