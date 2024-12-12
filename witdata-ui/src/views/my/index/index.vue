<script setup lang="ts">
import { getUserInfoById } from '@/api/user';
import { User } from '@/api/user/type';
import YHeader from '@/components/YHeader.vue';
import YIcon from '@/components/YIcon.vue';
import { router } from '@/router';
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

const toChat = () => {
    router.push({
        name: "MessageChat",
        query: {
            receiverId: userInfo.value.id
        }
    });
}

</script>

<template>
    <div class="container">
        <YHeader></YHeader>
        <div class="content">
            <div class="info">
                <div class="left">
                    <van-image :src="userInfo.avatar" round width="80" height="80"/>
                    <div class="row">
                        <p class="text">{{ userInfo.nickname }}</p>
                        <YIcon class="icon" name="xingbie-nv" v-if="userInfo.sex == '女'"></YIcon>
                        <YIcon class="icon" name="xingbie-nan" v-else></YIcon>
                    </div>
                </div>
                <div class="right">
                    <van-button @click="toChat" type="primary" style="margin-right: 5%;">私信</van-button>
                    <van-button type="primary">关注</van-button>
                </div>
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
            flex-direction: row;
            justify-content: center;
            align-items: center;
            width: 100%;
            .left {
                flex-grow: 1;
                display: flex;
                flex-direction: column;
                align-items: center;
                .row {
                    width: 100%;
                    display: flex;
                    justify-content: center;
                    .text {
                        margin: 0%;
                    }
                }
            }
            .right {
                flex-grow: 1;
                display: flex;
                flex-direction: row;
                justify-content: center;
            }
        }
    }
}
</style>