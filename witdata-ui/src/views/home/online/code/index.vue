<script setup lang="ts">
import YHeader from '@/components/YHeader.vue';
import ExecuteTerm from './components/ExecuteTerm.vue';
import { onMounted } from 'vue';
import { useRoute } from 'vue-router';

onMounted(() => {
    const route = useRoute();
    const containerId = route.query.containerId as string;
})

</script>

<template>
    <div class="container">
        <YHeader></YHeader>
        <ExecuteTerm v-if="false"></ExecuteTerm>
    </div>
</template>

<style lang="scss" scoped>

</style>