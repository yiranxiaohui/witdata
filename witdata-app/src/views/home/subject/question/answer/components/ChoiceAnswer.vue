<script setup lang="ts">
import type { Choice } from '@/api/subject/type';
import { ref, watch } from 'vue';

const props = defineProps<{
  choice: Choice;
  modelValue: string | string[]; 
}>();

const emit = defineEmits(['update:modelValue']);

const answer = ref(props.modelValue);

// 更新答案
const updateAnswer = (value: string | string[]) => {
  answer.value = value;
  emit('update:modelValue', value);
};

watch(() => props.modelValue, (newValue) => {
  answer.value = newValue; // 同步更新答案
});
</script>


<template>
  <van-cell-group inset>
    <!-- 判断是否为多选 -->
    <van-radio-group v-if="!choice.isMultiple" v-model="answer" @change="updateAnswer">
      <van-cell v-for="(option, index) in choice.options" :key="index">
        <template #title>
          <van-radio :name="option">{{ option }}</van-radio>
        </template>
      </van-cell>
    </van-radio-group>

    <van-checkbox-group v-else v-model="answer" @change="val => updateAnswer(val)">
      <van-cell v-for="(option, index) in choice.options" :key="index">
        <template #title>
          <van-checkbox :name="option">{{ option }}</van-checkbox>
        </template>
      </van-cell>
    </van-checkbox-group>
  </van-cell-group>
</template>
