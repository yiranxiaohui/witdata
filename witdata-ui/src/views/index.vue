<script setup lang="ts">
import Tabbar from '@/components/Tabbar.vue';

</script>

<template>
    <div class="container">
        <RouterView />
        <Tabbar></Tabbar>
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