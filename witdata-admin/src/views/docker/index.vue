<script setup lang="ts">
import { getContainerList, removeContainer, startContainer, stopContainer } from '@/api/docker';
import type { UserContainer, UserContainerVO } from '@/api/docker/type';
import { onMounted, ref } from 'vue';

const userContainerList = ref([] as UserContainer[])
const userContainerVOList = ref([] as UserContainerVO[])

onMounted(() => {
    getContainerList().then((res) => {
        userContainerList.value = res.data as UserContainer[];
        userContainerVOList.value = userContainerList.value.map((item) => {
            return {
                id: item.id,
                name: item.name,
                userId: item.userId,
                status: item.status == 0 ? "停止" : "运行",
                created: item.created,
                updated: item.updated
            }
        })
    })
})

const openDelete = (id: string) => {
    removeContainer(id);
}

const openEdit = (item: UserContainer) => {

}

const openStart = (id: string) => {
    startContainer(id);
}

const openStop = (id: string) => {
    stopContainer(id);
}

const openRemove = (id: string) => {
    removeContainer(id);
}

</script>

<template>
    <div class="content">
        <el-table :data="userContainerVOList" style="width: 100%" stripe border>
            <el-table-column prop="id" label="容器ID" />
            <el-table-column prop="name" label="容器名" />
            <el-table-column prop="userId" label="用户ID" />
            <el-table-column prop="status" label="容器状态" />
            <el-table-column prop="created" label="创建时间" />
            <el-table-column prop="updated" label="更新时间" />
            <el-table-column fixed="right" label="操作" min-width="120">
                <template #default="scope">
                    <el-button link type="primary" size="small" @click="openEdit(scope.row)">修改</el-button>
                    <el-button link type="primary" size="small" @click="openStart(scope.row.id)"
                        v-if="scope.row.status != '运行'">启动</el-button>
                    <el-button link type="primary" size="small" @click="openStop(scope.row.id)"
                        v-if="scope.row.status != '停止'">停止</el-button>
                    <el-button link type="primary" size="small" @click="openRemove(scope.row.id)">删除</el-button>
                </template>
            </el-table-column>
        </el-table>
    </div>
</template>

<style lang="scss" scoped></style>