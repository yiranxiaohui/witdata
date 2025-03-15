<script setup lang="ts">
import { getQuestionInfo } from '@/api/subject';
import type { Choice, Question } from '@/api/subject/type';
import YHeader from '@/components/YHeader.vue';
import { onMounted, ref } from 'vue';
import { useRoute } from 'vue-router';
import ChoiceAnswer from './components/ChoiceAnswer.vue';
import JudgeAnswer from './components/JudgeAnswer.vue';
import EssayAnswer from './components/EssayAnswer.vue';

const route = useRoute();
const question = ref({} as Question);
const answer = ref('');
const choice = ref({} as Choice);
const title = ref('');
onMounted(() => {
    const id = route.query.id;
    if (id != undefined && !Array.isArray(id)) {
        getQuestionInfo(id).then((res) => {
            question.value = res.data;
            if (question.value.type === "Choice") {
                choice.value = JSON.parse(question.value.answer);
                if (choice.value.isMultiple) {
                    title.value = '多选题'; 
                } else {
                    title.value = '单选题'; 
                }
            } else if (question.value.type === "Judge") {
                title.value = '判断题';
            } else {
                title.value = '简答题';
            }
        })
    }
})
</script>

<template>
    <div class="container">
        <YHeader :name="'答题'"></YHeader>
        <div class="content" v-if="question">
            <div class="question-info">
                <div class="type">
                    <van-tag type="primary">{{ title }}</van-tag>
                </div>
                <div class="title">
                    {{ question.title }}
                </div>
            </div>
            <div class="answer-area">
                <template v-if="question.type === 'Choice'">
                    <ChoiceAnswer v-model="answer" :choice="choice" />
                </template>
                <template v-else-if="question.type === 'Judge'">
                    <JudgeAnswer v-model="answer" />
                </template>
                <template v-else>
                    <EssayAnswer v-model="answer" />
                </template>
            </div>
            <div class="submit">
                <van-button type="primary" block>提交答案</van-button>
            </div>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.container {
    width: 100%;
    height: 100%;
    background-color: #f7f8fa;

    .content {
        padding: 16px;

        .question-info {
            background-color: white;
            border-radius: 8px;
            padding: 16px;
            margin-bottom: 16px;

            .type {
                margin-bottom: 8px;
            }

            .title {
                font-size: 16px;
                font-weight: 500;
                line-height: 1.5;
            }
        }

        .answer-area {
            margin-bottom: 16px;
        }

        .submit {
            position: fixed;
            bottom: 16px;
            left: 16px;
            right: 16px;
        }
    }
}
</style>