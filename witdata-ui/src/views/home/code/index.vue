<script setup lang="ts">
import YHeader from '@/components/YHeader.vue';
import { onMounted, ref } from 'vue';
import { useRoute } from 'vue-router';
import { Term } from '@/api/docker/type';
import Editor from './components/Editor.vue';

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
        <Editor></Editor>
    </div>
</template>

<style lang="scss" scoped>
.container {
    width: 100%;
    height: 100%;
}
</style>