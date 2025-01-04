<script setup lang="ts">
import { getContainerList, getInstanceList, removeContainer, startContainer, stopContainer } from '@/api/docker';
import type { Container, Instance, UserContainer } from '@/api/docker/type';
import type { TabsPaneContext } from 'element-plus';
import { onMounted, ref } from 'vue';

const instanceList = ref([] as Instance[])
const containerList = ref([] as Container[])
const activeIndex = ref(0)

const handleClick = (tab: TabsPaneContext, event: Event) => {
  console.log(tab, event)
}

onMounted(() => {
    init();
})

const init = async () => {
    const res = await getInstanceList();
    instanceList.value = res.data as Instance[];
    refresh();
}

const refresh = () => {
    const instanceId = instanceList.value[activeIndex.value].id;
    getContainerList(instanceId).then((res) => {
        containerList.value = res.data as Container[];
    })
}

const openEdit = (item: UserContainer) => {

}

const openStart = (container: Container) => {
    const instanceId = instanceList.value[activeIndex.value].id;
    startContainer(instanceId, container.id).then((res) => {
        refresh();
    })
}

const openStop = (container: Container) => {
    const instanceId = instanceList.value[activeIndex.value].id;
    stopContainer(instanceId, container.id).then((res) => {
        container.state = 'exited';
    })
}

const openRemove = (container: Container) => {
    const instanceId = instanceList.value[activeIndex.value].id;
    removeContainer(instanceId, container.id).then((res) => {
        refresh();
    });
}

</script>

<template>
    <div class="content">
        <el-tabs v-model="activeIndex" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane v-for="(item, index) in instanceList" :label="123" :name="index"></el-tab-pane>
        </el-tabs>
        <el-table :data="containerList" style="width: 100%" stripe border>
            <el-table-column prop="id" label="容器ID" />
            <el-table-column prop="names" label="容器名" />
            <el-table-column prop="image" label="镜像名" />
            <el-table-column prop="state" label="状态" >
                <template #default="scope">
                    <div style="display: flex; align-items: center">
                        <el-tag v-if="scope.row.state === 'running'" type="success">运行</el-tag>
                        <el-tag v-else-if="scope.row.state === 'exited'" type="info">停止</el-tag>
                        <el-tag v-else-if="scope.row.status === -1" type="warning">异常</el-tag>
                    </div>
                </template>
            </el-table-column>
            <el-table-column prop="created" label="创建时间" />
            <el-table-column fixed="right" label="操作" min-width="120">
                <template #default="scope: {row: Container}">
                    <!-- <el-button link type="primary" size="small" @click="openEdit(scope.row)">修改</el-button> -->
                    <el-button link type="primary" size="small" @click="openStart(scope.row)"
                        v-if="scope.row.state === 'exited'">运行</el-button>
                    <el-button link type="primary" size="small" @click="openStop(scope.row)"
                        v-if="scope.row.state === 'running'">停止</el-button>
                    <el-button link type="primary" size="small" @click="openRemove(scope.row)">删除</el-button>
                </template>
            </el-table-column>
        </el-table>
    </div>
</template>

<style lang="scss" scoped></style>