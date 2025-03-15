<script setup lang="ts">
import type { Choice } from '@/api/subject/type';
import { ref } from 'vue';

const props = defineProps<{
    choice: Choice;
    modelValue: string;
}>();

const emit = defineEmits(['update:modelValue']);

const answer = ref(props.modelValue);

const updateAnswer = (value: string) => {
    answer.value = value;
    emit('update:modelValue', value);
};
</script>

<template>
    <van-radio-group v-model="answer" @change="updateAnswer">
        <van-cell-group inset>
            <van-cell v-for="(option, index) in choice.options" :key="index">
                <template #title>
                    <van-radio :name="option">{{ option }}</van-radio>
                </template>
            </van-cell>
        </van-cell-group>
    </van-radio-group>
</template>