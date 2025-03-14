<script setup lang="ts">
import { getSubjectList } from '@/api/subject';
import { Subject } from '@/api/subject/type';
import MySubject from '@/components/icons/subject/MySubject.vue';
import { router } from '@/router';
import { onMounted, ref } from 'vue';

const subjectList = ref([] as Subject[]);

const toCreate = () => {
    router.push({name: 'SubjectCreate'});
}

onMounted(() => {
    getSubjectList().then((res) => {
        subjectList.value = res.data;
    });
})

const toHome = (id: string) => {
    router.push({
        name: "SubjectHome",
        query: {
            "id": id
        }
    });
}

</script>

<template>
    <div class="mySubjectList">
        <div class="row">
            <div class="my">
                <MySubject></MySubject>
                <div class="text">
                    <p>我的题目集</p>
                </div>
            </div>
            <div class="create">
                <van-button icon="plus" type="primary" round size="small" plain @click="toCreate">创建题目集</van-button>
            </div>
        </div>
        <div class="list">
            <div v-for="(item, index) in subjectList" class="item" :key="index" @click="toHome(item.id)">
                <div class="avatar">
                    <van-image :src="item.avatar" width="80px" height="80px" fit="contain"></van-image>
                </div>
                <div class="name">
                    <p>{{ item.name }}</p>
                </div>
            </div>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.mySubjectList {
    height: 30%;
    width: 90%;
    justify-content: start;
    background-color: white;
    border-radius: 15px;
    margin-top: 3%;
    .row {
        margin-left: 10px;
        margin-right: 10px;
        display: flex;
        align-items: center;
        .my {
            width: 60%;
            display: flex;
            align-items: center;
            .text {
                margin-left: 3%;
            }
        }
        .create {
            width: 40%;
            display: flex;
            justify-content: right;
            align-items: center;
        }
    }
    .list {
        display: flex;
        flex-direction: column;
        .item {
            display: flex;
            padding: 3%;
            .avatar {
                width: 40%;
            }
            .name {
                margin-left: 3%;
            }
        }
    }
}

</style>