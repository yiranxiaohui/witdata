<script setup lang="ts">
import { Ref } from 'vue';

const avatar = defineModel() as Ref<string>;
</script>

<template>
    <div>
        <van-image :src="avatar" round width="80" height="80"/>
    </div>
</template>

<style lang="scss" scoped>

</style>