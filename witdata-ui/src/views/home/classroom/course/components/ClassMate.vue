<script setup lang="ts">
import { reactive } from 'vue';
import getUserList from '@/api/user/getUserList';
// 学生列表

const props = defineProps<{ courseId: string }>();
const students = reactive([

]);

const handleAddStudent = () => {
  // 此处简单打印日志，根据实际需求可以实现打开弹窗、页面跳转或调用添加接口逻辑
  console.log("添加学生按钮点击，课程ID：", props.courseId);
  // 示例：调用API添加学生、打开弹窗选择学生等
};
</script>

<template>
    <div class="student-list">
        <van-cell v-for="student in students" :key="student.id" :title="student.name" :label="student.studentId">
            <template #icon>
                <van-image width="50" height="50" :src="student.avatar" fit="cover" round />
            </template>
        </van-cell>
        <div class="add-student-container">
      <van-button type="primary" block @click="handleAddStudent">添加学生</van-button>
    </div>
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
.add-student-container {
  margin-top: 20px;
  padding: 0 10px;
}
</style>
