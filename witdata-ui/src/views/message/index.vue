<script setup lang="ts">
import { onMounted, ref } from 'vue';
import YHeader from './components/YHeader.vue';
import { getSessionList } from '@/api/message';
import { Session } from '@/api/message/type';

const list = ref([] as Session[])

onMounted(() => {
    getSessionList().then((res) => {
        console.log(res);
        list.value = res.data as Session[];
    });
})

</script>

<template>
    <div>
        <YHeader></YHeader>
        <van-list>
            <div v-for="item in list">
                <div>
                    <p>{{ item.sessionId }}</p>
                </div>
            </div>
        </van-list>
    </div>
</template>

<style lang="scss" scoped>

</style>