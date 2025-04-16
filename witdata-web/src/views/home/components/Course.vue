<script setup lang="ts">
import { ref } from 'vue';
import { useRouter } from 'vue-router';

const router = useRouter();

// 示例课程数据，实际项目中应该从API获取
const courses = ref([
  {
    id: 1,
    title: '数据库期末冲刺-3小时突击数据库',
    teacher: '梦阳老师',
    image: 'course-1.jpg',
    students: 1520,
    description: '数据库系统概论/数据库系统教程/数据库系统基础教程/数据库原理及应用'
  },
  {
    id: 2,
    title: '数据库原理与应用',
    teacher: '杨丽丽',
    image: 'course-2.jpg',
    students: 980,
    description: '在数字化时代，数据已成为驱动各领域发展的关键要素，而数据库作为数据管理的核心技术，其重要性不言而喻'
  },
  {
    id: 3,
    title: '算法与数据结构进阶',
    teacher: '王教授',
    image: 'https://fastly.jsdelivr.net/npm/@vant/assets/cat.jpeg',
    students: 2134,
    description: '深入学习高级算法和数据结构，掌握面试和实际工作中的核心能力'
  }
]);

const navigateToCourse = (courseId: any) => {
  router.push({
    path: '/classroom/course',
    query: { id: courseId }
  });
};
</script>

<template>
  <div class="course-grid">
    <div 
      v-for="course in courses" 
      :key="course.id" 
      class="course-card hover-card"
      @click="navigateToCourse(course.id)"
    >
      <div class="course-image">
        <img :src="course.image" :alt="course.title">
      </div>
      <div class="course-content">
        <h3 class="course-title">{{ course.title }}</h3>
        <div class="course-info">
          <div class="teacher">
            <van-icon name="manager-o" size="14" />
            <span>{{ course.teacher }}</span>
          </div>
          <div class="students">
            <van-icon name="friends-o" size="14" />
            <span>{{ course.students }}人学习</span>
          </div>
        </div>
        <p class="course-description">{{ course.description }}</p>
      </div>
    </div>
  </div>
</template>

<style lang="scss" scoped>
.course-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
  
  .course-card {
    background-color: #fff;
    border-radius: 12px;
    overflow: hidden;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
    cursor: pointer;
    transition: all 0.3s ease;
    
    .course-image {
      height: 160px;
      overflow: hidden;
      
      img {
        width: 100%;
        height: 100%;
        object-fit: cover;
        transition: transform 0.3s ease;
      }
    }
    
    .course-content {
      padding: 16px;
      
      .course-title {
        margin: 0 0 10px;
        font-size: 16px;
        font-weight: 600;
        color: #323233;
        overflow: hidden;
        text-overflow: ellipsis;
        display: -webkit-box;
        -webkit-line-clamp: 2;
        -webkit-box-orient: vertical;
        line-height: 1.4;
        height: 45px;
      }
      
      .course-info {
        display: flex;
        justify-content: space-between;
        margin-bottom: 8px;
        font-size: 13px;
        color: #646566;
        
        .teacher, .students {
          display: flex;
          align-items: center;
          
          .van-icon {
            margin-right: 4px;
          }
        }
      }
      
      .course-description {
        margin: 0;
        font-size: 13px;
        color: #969799;
        overflow: hidden;
        text-overflow: ellipsis;
        display: -webkit-box;
        -webkit-line-clamp: 2;
        -webkit-box-orient: vertical;
        line-height: 1.4;
      }
    }
    
    &:hover {
      transform: translateY(-4px);
      box-shadow: 0 8px 16px rgba(0, 0, 0, 0.08);
      
      .course-image img {
        transform: scale(1.05);
      }
    }
  }
}

// 响应式适配
@media (max-width: 768px) {
  .course-grid {
    grid-template-columns: repeat(auto-fill, minmax(240px, 1fr));
    gap: 16px;
    
    .course-card .course-image {
      height: 140px;
    }
  }
}

@media (max-width: 480px) {
  .course-grid {
    grid-template-columns: 1fr;
    
    .course-card .course-image {
      height: 180px;
    }
  }
}
</style>