<script setup lang="ts">
import MyCommunityIcon from '@/components/icons/MyCommunityIcon.vue';
</script>

<template>
    <div class="header">
        <div class="more">
            <MyCommunityIcon></MyCommunityIcon>
            <p style="font-weight: bold;">更多社区</p>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.header {
    display: flex;
    align-items: center;
    .more {
        width: 50%;
        display: flex;
        align-items: center;
    }
}
</style>