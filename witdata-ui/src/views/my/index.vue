<script setup lang="ts">
import YInfo from './components/YInfo.vue';
import YIcon from '@/components/YIcon.vue';

</script>

<template>
    <div class="container">
        <YInfo></YInfo>
        <div class="row">
            <YIcon name="tiezi" :size="50" text="帖子"></YIcon>
            <YIcon name="pinglun" :size="50" text="评论"></YIcon>
            <YIcon name="shoucangjia" :size="50" text="收藏"></YIcon>
            <YIcon name="zanguo" :size="50" text="赞过"></YIcon>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.container {
    display: flex;
    .row {
		height: 10%;
        display: flex;
        background-color: white;
        margin: 3%;
        border-radius: 10px;
    }
}
</style>