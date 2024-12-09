<script setup lang="ts">
import { router } from '@/router';


const back = () => {
    router.back();
}

</script>

<template>
    <div class="container">
        <div class="icon">
            <van-icon @click="back" name="arrow-left" size="32" />
        </div>
    </div>
</template>

<style lang="scss" scoped>
.container {
    display: flex;
    background-color: white;
    flex-basis: 50px;
    flex-direction: column;
    justify-content: center;
    border-bottom: 1px rgba(0, 0, 0, 0.13) solid;
    .icon {
        display: flex;
        align-items: center;
        padding: 1%;
    }
}
</style>