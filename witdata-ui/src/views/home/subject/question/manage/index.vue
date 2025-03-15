<script setup lang="ts">
import { getQuestionListBySubjectId } from '@/api/subject';
import { Question } from '@/api/subject/type';
import YHeader from '@/components/YHeader.vue';
import { router } from '@/router';
import { onMounted, ref } from 'vue';
import { useRoute } from 'vue-router';

const subjectId = ref('');
const questionList = ref([] as Question[]);

onMounted(() => {
    const route = useRoute();
    const id = route.query.id;
    if (!Array.isArray(id)) {
        subjectId.value = id as string;
        getQuestionListBySubjectId(subjectId.value).then((res) => {
            questionList.value = res.data;
        })
    }
})
const toCreate = () => {
    router.push({
        name: "QuestionCreate",
        query: {
            "id": subjectId.value
        }
    });
}
</script>

<template>
    <div class="container">
        <YHeader></YHeader>
        <div class="content">
            <div class="top">
                <div class="row">
                    <van-button class="button" type="primary">导入题目</van-button>
                    <van-button class="button" type="primary" @click="toCreate">创建题目</van-button>
                </div>
            </div>
            <div class="list">
                <div v-for="(item, index) in questionList" :key="index" class="item">
                    <div>
                        <p>{{ item.title }}</p>
                    </div>
                </div>
            </div>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.content {
    display: flex;
    flex-direction: column;
    .top {
        display: flex;
        flex-direction: column;
        margin: 3%;
        .row {
            display: flex;
            .button {
                margin-left: 3%;
            }
        }
    }
    .list {
        display: flex;
        flex-direction: column;
        .item {
            display: flex;
        }
    }
}
</style>