<script setup lang="ts">
import { getCourseSubjectsList, deleteCourseSubjects } from '@/api/classroom';
import { ref, onMounted } from 'vue';
import { showToast, showDialog,Empty as VanEmpty, Skeleton as VanSkeleton } from 'vant';
import { useRouter } from 'vue-router';
import CreateSubjectModal from './CreateSubjectModal.vue';

const props = defineProps<{ courseId: string }>();
const router = useRouter();

const examinations = ref<any[]>([]);
const loading = ref(false);
const refreshing = ref(false);
const showCreateModal = ref(false);

const fetchExaminations = async () => {
  if (!props.courseId) return;
  
  try {
    loading.value = true;
    const res = await getCourseSubjectsList(props.courseId);
    
    if (res && res.data) {
      examinations.value = res.data.filter(item => item.type === 'EXAM');
    }
  } catch (error) {
    showToast('获取考试列表失败');
    console.error('获取考试列表失败:', error);
  } finally {
    loading.value = false;
    refreshing.value = false;
  }
};

const onRefresh = () => {
  refreshing.value = true;
  fetchExaminations();
};

const handleDelete = (id: string, title: string) => {
  showDialog({
    title: '删除考试',
    message: `确定要删除"${title}"考试吗？`,
    showCancelButton: true,
    confirmButtonText: '删除',
    confirmButtonColor: '#ee0a24',
  }).then(async () => {
    try {
      await deleteCourseSubjects(id);
      showToast('删除成功');
      fetchExaminations();
    } catch (error) {
      showToast('删除失败');
      console.error('删除考试失败:', error);
    }
  });
};

const viewExamination = (subjectId: string) => {
  router.push({
    name: 'SubjectHome',
    query: { 
      id: subjectId,
      courseId: props.courseId,
      type: 'EXAM'
    }
  });
};

const openCreateModal = () => {
  showCreateModal.value = true;
};

const onCreated = () => {
  showCreateModal.value = false;
  fetchExaminations();
};

const formatDate = (dateString: string) => {
  const date = new Date(dateString);
  return `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}-${String(date.getDate()).padStart(2, '0')} ${String(date.getHours()).padStart(2, '0')}:${String(date.getMinutes()).padStart(2, '0')}`;
};

const getExaminationStatus = (startTime: string, endTime: string) => {
  const now = new Date();
  const start = new Date(startTime);
  const end = new Date(endTime);
  
  if (now < start) return { text: '未开始', color: '#909399' };
  if (now > end) return { text: '已结束', color: '#F56C6C' };
  return { text: '进行中', color: '#67C23A' };
};

onMounted(() => {
  fetchExaminations();
});
</script>

<template>
  <div class="examination-container">
    <div class="header">
      <h3 class="title">考试管理</h3>
      <van-button type="primary" size="small" icon="plus" @click="openCreateModal">添加考试</van-button>
    </div>
    
    <van-pull-refresh v-model="refreshing" @refresh="onRefresh">
      <van-empty v-if="!loading && examinations.length === 0" description="暂无考试" />
      
      <div v-else class="examination-list">
        <van-skeleton title :row="3" :loading="loading" v-for="i in 3" :key="`skeleton-${i}`" v-if="loading" />
        
        <div v-else v-for="item in examinations" :key="item.id" class="examination-item" @click="viewExamination(item.subjectId)">
          <div class="examination-info">
            <div class="examination-title">{{ item.title || '考试' }}</div>
            <div class="examination-time">
              <van-icon name="clock-o" /> {{ formatDate(item.startTime) }} 至 {{ formatDate(item.endTime) }}
            </div>
            <div class="examination-status">
              <van-tag :color="getExaminationStatus(item.startTime, item.endTime).color">
                {{ getExaminationStatus(item.startTime, item.endTime).text }}
              </van-tag>
            </div>
          </div>
          <div class="examination-actions">
            <van-button 
              class="delete-btn" 
              size="mini" 
              icon="delete-o" 
              type="danger" 
              plain 
              @click.stop="handleDelete(item.id, item.title || '考试')"
            />
          </div>
        </div>
      </div>
    </van-pull-refresh>
    
    <CreateSubjectModal 
      v-model:show="showCreateModal" 
      :course-id="props.courseId" 
      type="EXAM" 
      title="添加考试"
      @created="onCreated" 
    />
  </div>
</template>

<style lang="scss" scoped>
.examination-container {
  padding: 16px 0;
  
  .header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 16px;
    
    .title {
      margin: 0;
      font-size: 16px;
      font-weight: 500;
    }
  }
  
  .examination-list {
    .examination-item {
      display: flex;
      align-items: center;
      justify-content: space-between;
      padding: 16px;
      margin-bottom: 12px;
      background-color: white;
      border-radius: 8px;
      box-shadow: 0 2px 6px rgba(0, 0, 0, 0.05);
      transition: transform 0.2s;
      
      &:active {
        transform: scale(0.99);
        background-color: #f9f9f9;
      }
      
      .examination-info {
        flex: 1;
        
        .examination-title {
          font-size: 16px;
          font-weight: 500;
          margin-bottom: 8px;
        }
        
        .examination-time {
          display: flex;
          align-items: center;
          font-size: 13px;
          color: #666;
          margin-bottom: 8px;
          
          .van-icon {
            margin-right: 4px;
          }
        }
      }
      
      .examination-actions {
        margin-left: 16px;
        
        .delete-btn {
          opacity: 0.8;
        }
      }
    }
  }
}
</style>