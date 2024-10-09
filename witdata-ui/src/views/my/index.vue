<script setup lang="ts">
import YInfo from './components/y-info.vue';

</script>

<template>
    <div class="container">
        <YInfo></YInfo>
        <RouterLink to="/login">登录</RouterLink>
    </div>
</template>

<style lang="scss" scoped>
.container {
    display: flex;

}
</style>