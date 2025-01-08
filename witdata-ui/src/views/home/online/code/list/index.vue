<script setup lang="ts">
import { onMounted, ref } from 'vue';
import Create from '../components/Create.vue';
import YHeader from '@/components/YHeader.vue';
import { getUserInstanceList } from '@/api/code';
import { useUserStore } from '@/store/user';
import { UserInstance } from '@/api/code/type';
import { router } from '@/router';

const show = ref(false)
const dataList = ref([] as UserInstance[])
const loading = ref(false);
const finished = ref(false);
const onLoad = () => {

}

onMounted(() => {
    init();
})

const init = () => {
    const userStore = useUserStore();
    const userId = userStore.getId;
    getUserInstanceList(userId).then((res) => {
        dataList.value = res.data as UserInstance[];
    })
    finished.value = true;
    loading.value = true;
}

const toCode = (containerId: string) => {
    router.push({
        name: 'OnlineCode',
        query: {
            'containerId': containerId,
        }
    })
}

</script>

<template>
    <div>
        <YHeader></YHeader>
        <Create v-model="show" v-if="show"></Create>
        <van-list
            v-model:loading="loading"
            :finished="finished"
            finished-text="没有更多了"
            @load="onLoad"
        >
            <van-cell v-for="item in dataList" :key="item.instanceId" :title="item.instanceId" @click="toCode(item.containerId)" />
        </van-list>
        <van-button type="primary" @click="show = true">创建新实例</van-button>
    </div>
</template>

<style lang="scss" scoped>

</style>