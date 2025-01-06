<script setup lang="ts">
import { getImageList, getInstanceList } from '@/api/docker';
import type {Image, Instance} from '@/api/docker/type';
import type { TabsPaneContext } from 'element-plus';
import { onMounted, ref } from 'vue';

const instanceList = ref([] as Instance[])
const imageList = ref([] as Image[])
const activeIndex = ref(0)
const handleClick = (tab: TabsPaneContext, event: Event) => {
  console.log(tab, event)
  activeIndex.value
}
const init = async () => {
    const res = await getInstanceList();
    instanceList.value = res.data as Instance[];
    refresh();
}
onMounted(() => {
    init();
})
const refresh = () => {
    const instanceId = instanceList.value[activeIndex.value].id;
    getImageList(instanceId).then((res) => {
        imageList.value = res.data as Image[];
    })
}
</script>

<template>
    <div class="content">
        <el-tabs v-model="activeIndex" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane v-for="(item, index) in instanceList" :label="123" :name="index"></el-tab-pane>
        </el-tabs>
        <el-table :data="imageList" style="width: 100%" stripe border>
            <el-table-column prop="id" label="镜像ID" />
            <el-table-column prop="repoTags" label="镜像TAG" />
            <el-table-column prop="created" label="创建时间" />
        </el-table>
    </div>
</template>

<style lang="scss" scoped>

</style>