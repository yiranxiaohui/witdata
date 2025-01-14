<script setup lang="ts">
import { getInstanceList } from '@/api/docker';
import type { Instance } from '@/api/docker/type';
import { onMounted, ref } from 'vue';


const instanceList = ref([] as Instance[])

// const dialogVisible = ref(false);
// const instanceName = ref('')

onMounted(() => {
    getInstanceList().then((res) => {
        instanceList.value = res.data as Instance[];
    })
})

</script>

<template>
    <div>
        <!-- <el-button type="primary" @Click="dialogVisible = true">注册实例</el-button> -->
        <el-table :data="instanceList" style="width: 100%" stripe border>
            <el-table-column prop="id" label="实例ID" />
            <el-table-column prop="name" label="实例Name" />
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
            <el-table-column prop="created" label="创建时间" />
            <el-table-column prop="updated" label="更新时间" />
        </el-table>
        <!-- <el-dialog v-model="dialogVisible" title="注册实例" width="500">
            <div>
                实例名：
                <el-input v-model="instanceName" style="width: 240px" placeholder="Please input" />
            </div>
            <template #footer>
                <div class="dialog-footer">
                    <el-button @click="dialogVisible = false">Cancel</el-button>
                    <el-button type="primary" @click="dialogVisible = false">
                    Confirm
                    </el-button>
                </div>
            </template>
        </el-dialog> -->
    </div>
</template>

<style lang="scss" scoped>

</style>