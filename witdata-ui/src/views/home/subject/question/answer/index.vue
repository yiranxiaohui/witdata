<script setup lang="ts">
import { getQuestionInfo } from '@/api/subject';
import type { Choice, Question } from '@/api/subject/type';
import YHeader from '@/components/YHeader.vue';
import { onMounted, ref } from 'vue';
import { useRoute } from 'vue-router';
import ChoiceAnswer from './components/ChoiceAnswer.vue';
import JudgeAnswer from './components/JudgeAnswer.vue';
import EssayAnswer from './components/EssayAnswer.vue';
import { getAnalysis } from '@/api/code/codeCompletion';
import MarkdownRenderer from '@/views/home/code/components/MarkdownRenderer.vue';
const route = useRoute();
const question = ref({} as Question);
const answer = ref('');
const choice = ref({} as Choice);
const title = ref('');
const isFinish = ref(false);
const isRight = ref(false);
const analysis = ref('AI思考中...');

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
//TODO: 只做了单选题的解析，其他题型的解析需要后续补充
const submitAnswer = async () => {
    isFinish.value = true;
    if (question.value.type === 'Choice') {
        isRight.value = false;
        if(choice.value.isMultiple){
            isRight.value = answer.value.split(',').length === choice.value.options.length && choice.value.options.every(item => answer.value.split(',').includes(item))
        }else{
            isRight.value = answer.value === choice.value.options[choice.value.correctAnswer];
        }
    } else if (question.value.type === 'Judge') {
        isRight.value = answer.value === question.value.answer;
    }
    // 获取AI解析
    try {
        analysis.value = await getAnalysis(question.value.title, answer.value);
    } catch (error) {
        analysis.value = 'AI解析失败';
    }
}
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
            <div class="answer-result" v-if="isFinish">
                <div v-if="isRight">
                    <van-tag type="success">回答正确</van-tag>
                    <h4>你的答案</h4>
                    {{ answer }}
                </div>
                <div v-else>
                    <van-tag type="danger">回答错误</van-tag>
                    <h4>你的答案</h4>
                    {{ answer }}
                </div>
                <div>
                    <h4>正确答案</h4>
                    {{ choice.options[choice.correctAnswer] }}
                </div>
                <div>
                    <h4>AI解析</h4>
                    <MarkdownRenderer style="width: 100%;line-height: 1.6;" :content="analysis" />
                </div>
            </div>
            <div class="submit">
                <van-button type="primary" block v-if="!isFinish" @click="submitAnswer">提交答案</van-button>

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

        .answer-result {
            background-color: white;
            border-radius: 8px;
            padding: 16px;
            margin-bottom: 16px;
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