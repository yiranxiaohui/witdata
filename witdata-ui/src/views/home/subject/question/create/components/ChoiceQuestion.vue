<script setup lang="ts">
import { Question } from '@/api/subject/type';
import { ref } from 'vue';

const question = ref({} as Question);
const emit = defineEmits(["submit"]);
const isMultipleChoice = ref(false);
const options = ref(['']);
const checkbox = ref([false]);
const radiobox = ref('');
const addOption = () => {
    options.value.push('');
    checkbox.value.push(false);
}

const removeOption = (index: number) => {
    options.value.splice(index, 1);
}

const submit = () => {
    if (isMultipleChoice.value) {
        question.value.answer = JSON.stringify({
            isMultiple: isMultipleChoice.value,
            options: options.value,
            correctAnswer: checkbox.value
        });
    } else {
        question.value.answer = JSON.stringify({
            isMultiple: isMultipleChoice.value,
            options: options.value,
            correctAnswer: radiobox.value
        });
    }
    question.value.type = 'Essay';
    emit('submit', question.value);
}
</script>

<template>
    <div class="form">
        <van-field v-model="question.title" label="题目描述" type="textarea" rows="3" placeholder="请输入题目描述" />
        <van-field name="questionType" label="题目类型">
            <template #input>
                <van-radio-group v-model="isMultipleChoice" direction="horizontal">
                    <van-radio :name="false">单选题</van-radio>
                    <van-radio :name="true">多选题</van-radio>
                </van-radio-group>
            </template>
        </van-field>
        <div class="options">
            <div v-for="(_option, index) in options" :key="index" class="option-item">
                <van-field
                    v-model="options[index]"
                    :label="'选项' + String.fromCharCode(65 + index)"
                    placeholder="请输入选项内容"
                >
                    <template #button>
                        <van-button size="small" type="danger" @click="removeOption(index)">删除</van-button>
                    </template>
                </van-field>
            </div>
            <div class="add-option">
                <van-button type="primary" block @click="addOption">添加选项</van-button>
            </div>
        </div>
        <van-field name="correctAnswer" label="正确答案">
            <template #input>
                <van-checkbox-group v-if="isMultipleChoice" v-model="checkbox" direction="horizontal">
                    <van-checkbox v-for="(_, index) in options" :key="index" :name="index.toString()">
                        {{ String.fromCharCode(65 + index) }}
                    </van-checkbox>
                </van-checkbox-group>
                <van-radio-group v-else v-model="radiobox" direction="horizontal">
                    <van-radio
                        v-for="(_, index) in options"
                        :key="index"
                        :name="index.toString()"
                    >
                        {{ String.fromCharCode(65 + index) }}
                    </van-radio>
                </van-radio-group>
            </template>
        </van-field>
        <div class="submit">
            <van-button type="primary" block @click="submit">提交</van-button>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.options {
    margin: 16px 0;
    .option-item {
        margin-bottom: 8px;
    }
    .add-option {
        margin-top: 16px;
    }
}
.submit {
    margin-top: 24px;
}
</style>