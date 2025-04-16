<script setup lang="ts">
import { Question } from '@/api/subject/type';
import { showToast } from 'vant';
import { ref } from 'vue';

const question = ref({} as Question);
const emit = defineEmits(["submit"]);
const submit = () => {
    question.value.type = 'Essay';
    if (!question.value.title || !question.value.title.trim()) {
    showToast('题目描述不能为空');
    return;
  }
    if (!question.value.answer || !question.value.answer.trim()) {
    showToast('答案不能为空');
    return;
  }
    emit('submit', question.value);
}
</script>

<template>
    <div class="form">
        <van-field v-model="question.title" label="题目描述" type="textarea" rows="3" placeholder="请输入题目描述" />
        <van-field v-model="question.answer" label="参考答案" type="textarea" rows="4" placeholder="请输入参考答案" />
        <div class="submit">
            <van-button type="primary" block @click="submit">提交</van-button>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.submit {
    margin-top: 24px;
}
</style>