<script setup lang="ts">
import { getInstanceList } from '@/api/docker';
import type { Instance } from '@/api/docker/type';
import { onMounted, ref } from 'vue';


const instanceList = ref([] as Instance[])

onMounted(() => {
    getInstanceList().then((res) => {
        instanceList.value = res.data as Instance[];
    })
})

</script>

<template>
    <div>
        <el-table :data="instanceList" style="width: 100%" stripe border>
            <el-table-column prop="id" label="实例ID" />
            <el-table-column prop="ip" label="实例IP" />
            <el-table-column prop="status" label="实例状态" >
                <template #default="scope">
                    <div style="display: flex; align-items: center">
                        <el-tag v-if="scope.row.status === 1" type="success">运行</el-tag>
                        <el-tag v-else-if="scope.row.status === 0" type="info">停止</el-tag>
                        <el-tag v-else-if="scope.row.status === -1" type="warning">异常</el-tag>
                    </div>
                </template>
            </el-table-column>
            <el-table-column prop="updated" label="更新时间" />
        </el-table>
    </div>
</template>

<style lang="scss" scoped>

</style>