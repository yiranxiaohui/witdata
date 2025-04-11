<script setup lang="ts">
import { reactive } from 'vue';

// 教师列表
const teachers = reactive([
  {
      id: 1,
      name: '张老师',
      title: '前端架构师',
      avatar: 'https://img.yzcdn.cn/vant/cat.jpeg',
  },
  {
      id: 2,
      name: '李老师',
      title: '全栈工程师',
      avatar: 'https://img.yzcdn.cn/vant/cat.jpeg',
  },
]);
</script>

<template>
    <div class="teacher-list">
        <van-cell v-for="teacher in teachers" :key="teacher.id" :title="teacher.name" :label="teacher.title">
            <template #icon>
                <van-image width="50" height="50" :src="teacher.avatar" fit="cover" round />
            </template>
        </van-cell>
    </div>
</template>

<style lang="scss" scoped>
.teacher-list {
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
