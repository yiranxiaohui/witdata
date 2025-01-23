<script setup lang="ts">
import YInfo from './components/YInfo.vue';
import YIcon from '@/components/YIcon.vue';
import { onMounted } from 'vue';

onMounted(() => {
})

</script>

<template>
    <div class="container">
        <YInfo></YInfo>
        <div class="row">
            <YIcon class="icon" name="tiezi" :size="50" text="帖子"></YIcon>
            <YIcon class="icon" name="pinglun" :size="50" text="评论"></YIcon>
            <YIcon class="icon" name="shoucangjia" :size="50" text="收藏"></YIcon>
            <YIcon class="icon" name="zanguo" :size="50" text="赞过"></YIcon>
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
        .icon {
            width: 100%;
        }
    }
}
</style>