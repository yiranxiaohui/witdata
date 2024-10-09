<script setup lang="ts">
import YBottom from '@/components/YBottom.vue';

</script>

<template>
    <div class="container">
        <RouterView />
        <YBottom></YBottom>
    </div>
</template>

<style>
.container {
    background-color: whitesmoke;
    width: 100%;
    height: 100%;
    display: flex;
    flex-direction: column;
}
</style>