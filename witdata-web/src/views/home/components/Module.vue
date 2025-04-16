<script setup lang="ts">
import { RouteLocationAsPathGeneric, RouteLocationAsRelativeGeneric, useRouter } from 'vue-router';

const router = useRouter();

// 导航模块
const modules = [
  { 
    title: '在线编程', 
    icon: 'edit', 
    color: '#1989fa', 
    path: '/user/code/list',
    bgColor: '#1989fa10'
  },
  { 
    title: '刷题测验', 
    icon: 'cluster-o', 
    color: '#07c160', 
    path: '/subject',
    bgColor: '#07c16010'
  },
  { 
    title: 'AI搜索', 
    icon: 'search', 
    color: '#ff9800', 
    path: '/home/ai-search',
    bgColor: '#ff980010'
  },
  { 
    title: '课程中心', 
    icon: 'flower-o', 
    color: '#ee0a24', 
    path: '/classroom',
    bgColor: '#ee0a2410'
  },
  { 
    title: '社区交流', 
    icon: 'friends-o', 
    color: '#7232dd', 
    path: '/community',
    bgColor: '#7232dd10'
  },
  { 
    title: '消息中心', 
    icon: 'chat-o', 
    color: '#1989fa', 
    path: '/message',
    bgColor: '#1989fa10'
  },
];

const navigateTo = (path: string | RouteLocationAsRelativeGeneric | RouteLocationAsPathGeneric) => {
  router.push(path);
};
</script>

<template>
  <div class="module-container">
    <div class="module-grid">
      <div 
        v-for="module in modules" 
        :key="module.title" 
        class="module-item hover-card"
        :style="{ backgroundColor: module.bgColor }"
        @click="navigateTo(module.path)"
      >
        <van-icon :name="module.icon" :color="module.color" size="28" />
        <span>{{ module.title }}</span>
      </div>
    </div>
  </div>
</template>

<style lang="scss" scoped>
.module-container {
  .module-grid {
    display: grid;
    grid-template-columns: repeat(3, 1fr);
    gap: 16px;
    
    .module-item {
      display: flex;
      flex-direction: column;
      align-items: center;
      justify-content: center;
      padding: 20px;
      border-radius: 12px;
      cursor: pointer;
      transition: all 0.3s ease;
      
      span {
        margin-top: 8px;
        font-size: 14px;
        color: #323233;
        font-weight: 500;
      }
      
      &:hover {
        transform: translateY(-3px);
        box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
      }
    }
  }
}

// 响应式设计
@media (max-width: 768px) {
  .module-container .module-grid {
    grid-template-columns: repeat(2, 1fr);
    gap: 12px;
    
    .module-item {
      padding: 16px;
    }
  }
}

@media (max-width: 480px) {
  .module-container .module-grid .module-item {
    padding: 12px;
    
    span {
      font-size: 12px;
    }
  }
}
</style>
