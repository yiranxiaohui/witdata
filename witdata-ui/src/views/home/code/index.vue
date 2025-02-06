<script setup lang="ts">
import YHeader from '@/components/YHeader.vue';
import ExecuteTerm from './components/ExecuteTerm.vue';
import { onMounted, ref } from 'vue';
import { useRoute } from 'vue-router';
import { Term } from '@/api/docker/type';

const term = ref({} as Term)

onMounted(() => {
    const route = useRoute();
    const id = route.query.id;
    console.log(id);
    term.value =  {
        input: '123',
    } as Term;
})

</script>

<template>
    <div class="container">
        <YHeader></YHeader>
        <ExecuteTerm v-if="true" v-model="term"></ExecuteTerm>
    </div>
</template>

<style lang="scss" scoped>
</style>