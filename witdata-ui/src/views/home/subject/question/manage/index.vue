<script setup lang="ts">
import { onMounted, ref } from 'vue';
import { useRoute } from 'vue-router';

const SubjectId = ref('');

onMounted(() => {
    const route = useRoute();
    const id = route.query.id;
    if (!Array.isArray(id)) {
        SubjectId.value = id as string;
    }
})

</script>

<template>
    <div class="container">

    </div>
</template>

<style lang="scss" scoped>

</style>