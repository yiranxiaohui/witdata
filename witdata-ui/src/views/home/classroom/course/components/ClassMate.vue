<script setup lang="ts">
import { reactive } from 'vue';

// 学生列表
const students = reactive([
  {
      id: 101,
      name: '王同学',
      studentId: 'S001',
      avatar: 'https://img.yzcdn.cn/vant/cat.jpeg',
  },
  {
      id: 102,
      name: '陈同学',
      studentId: 'S002',
      avatar: 'https://img.yzcdn.cn/vant/cat.jpeg',
  },
]);
</script>

<template>
    <div class="student-list">
        <van-cell v-for="student in students" :key="student.id" :title="student.name" :label="student.studentId">
            <template #icon>
                <van-image width="50" height="50" :src="student.avatar" fit="cover" round />
            </template>
        </van-cell>
    </div>
</template>

<style lang="scss" scoped>
.student-list {
    padding: 10px;
}

.title {
    font-size: 18px;
    font-weight: bold;
    margin-bottom: 20px;
}

.van-cell {
    margin-bottom: 10px;
}

.van-image {
    margin-right: 10px;
}
</style>
