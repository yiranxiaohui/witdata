<script setup lang="ts">
import { getUserInfoById } from '@/api/user';
import { User } from '@/api/user/type';
import Boy from '@/components/icons/Boy.vue';
import Girl from '@/components/icons/Girl.vue';
import YHeader from '@/components/YHeader.vue';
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

const toEditNickname = () => {
    router.push({
        name: "Nickname",
        query: {
            'userId': userInfo.value.id
        }
    });
}

</script>

<template>
    <div class="container">
        <YHeader></YHeader>
        <div class="content">
            <div class="avatar">
                <van-image :src="userInfo.avatar" round width="100" height="100"/>
            </div>
            <div class="info">
                <div class="row" @click="toEditNickname">
                    <p class="left">昵称</p>
                    <p class="center">{{ userInfo.nickname }}</p>
                    <van-icon class="right" name="arrow" size="20" color="#A6A5AC"/>
                </div>
                <div class="row">
                    <p class="left">签名</p>
                    <p class="center">{{ userInfo.nickname }}</p>
                    <van-icon class="right" name="arrow" size="20" color="#A6A5AC"/>
                </div>
                <div class="row">
                    <p class="left">性别</p>
                    <div class="center">
                        <div class="icon">
                            <Boy :size="18" v-if="userInfo.sex === '男'"></Boy>
                            <Girl :size="18" v-else-if="userInfo.sex === '女'"></Girl>
                        </div>
                        <p class="center">{{ userInfo.sex }}</p>
                    </div>
                    <van-icon class="right" name="arrow" size="20" color="#A6A5AC"/>
                </div>
                <div class="row">
                    <p class="left">生日</p>
                    <p class="center">{{ userInfo.nickname }}</p>
                    <van-icon class="right" name="arrow" size="20" color="#A6A5AC"/>
                </div>
            </div>
            <div class="info">
                <div class="row">
                    <p class="left">学校</p>
                    <p class="center">{{ userInfo.nickname }}</p>
                    <van-icon class="right" name="arrow" size="20" color="#A6A5AC"/>
                </div>
                <div class="row">
                    <p class="left">地区</p>
                    <p class="center">{{ userInfo.nickname }}</p>
                    <van-icon class="right" name="arrow" size="20" color="#A6A5AC"/>
                </div>
            </div>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.container {
    .content {
        height: 93%;
        display: flex;
        flex-direction: column;
        .avatar {
            height: 15%;
            display: flex;
            align-items: center;
            justify-content: center;
            background-color: white;
        }
        .info {
            display: flex;
            flex-direction: column;
            margin-top: 3%;
            display: flex;
            background-color: white;
            .row {
                display: flex;
                .left {
                    width: 30%;
                    text-align: center;
                    color: #A6A5AC;
                }
                .center {
                    .icon {
                        padding-right: 5%;
                    }
                    display: flex;
                    width: 50%;
                    text-align: left;
                }
                .right {
                    display: flex;
                    width: 20%;
                    text-align: center;
                    justify-content: center;
                    align-items: center;
                }
            }
        }
    }
}
</style>