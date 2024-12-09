<script setup lang="ts">
import { getUserInfo, getUserInfoById } from '@/api/user';
import { User } from '@/api/user/type';
import YHeader from '@/components/YHeader.vue';
import { onMounted, ref } from 'vue';

const props = defineProps({
    id: String
})

const userInfo = ref({} as User);

onMounted(() => {
    if (props.id != undefined) {
        getUserInfoById(props.id).then((res) => {
            userInfo.value = res.data as User;
        });
    }
})

</script>

<template>
    <div class="container">
        <YHeader></YHeader>
        <div class="content">
            <div class="info">
                <van-image :src="userInfo.avatar" round width="80" height="80"/>
                <p style="margin: 0%;">{{ userInfo.nickname }}</p>
            </div>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.container {
    .content {
        width: 90%;
        display: flex;
        flex-direction: column;
        .info {
            display: flex;
            flex-direction: column;
            justify-content: center;
            align-items: center;
            width: 30%;
        }
    }
}
</style>