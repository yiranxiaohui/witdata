<script setup>
import { reactive, ref } from 'vue';
import YHeader from '@/components/YHeader.vue';
import { useRoute } from 'vue-router';


const router = useRoute();
const rawLog = ref(router.query.rawLog);
</script>

<template>
    <YHeader></YHeader>
    ai纠错模块
    日志内容：{{ rawLog }}
</template>

<style lang="scss" scoped></style>