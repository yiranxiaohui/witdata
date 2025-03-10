<script setup lang="ts">
import YHeader from '@/components/YHeader.vue';
import { onMounted } from 'vue';
import MySubjectList from './components/MySubjectList.vue';

onMounted(() => {
    
})

</script>

<template>
    <div class="container">
        <YHeader></YHeader>
        <MySubjectList></MySubjectList>
        <p>题单列表</p>
    </div>
</template>

<style lang="scss" scoped>
.container {
    display: flex;
    align-items: center;
}
</style>