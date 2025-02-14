<script setup lang="ts">
import { onMounted, ref } from 'vue';
import MyCommunity from './components/MyCommunity.vue';
const search = ref('');
onMounted(() => {
    
})
</script>

<template>
    <div class="container">
        <div class="search">
            <van-search v-model="search" shape="round" :clearable="true" :show-action="true"
                placeholder="请输入搜索关键词"
            />
        </div>
        <MyCommunity></MyCommunity>
    </div>
</template>

<style lang="scss" scoped>
.container {
    align-items: center;
}
.search {
    width: 98%;
    border-radius: 15px;
}
</style>