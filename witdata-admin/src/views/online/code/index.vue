<script setup lang="ts">
import { getUserInstanceList } from '@/api/online/code';
import { onMounted, ref } from 'vue';
const userId = '132032039250694144';
onMounted(() => {
    init();
})
const init = () => {
    getUserInstanceList(userId).then((res) => {

    })
}
const dataList = ref([]);

</script>

<template>
    <div>
        <el-table :data="dataList" style="width: 100%" stripe border>
            <el-table-column prop="instanceId" label="实例ID" />
            <el-table-column prop="containerId" label="容器ID" />
            <el-table-column prop="userId" label="用户ID" />
            <el-table-column prop="created" label="创建时间" />
        </el-table>
    </div>
</template>

<style lang="scss" scoped>

</style>