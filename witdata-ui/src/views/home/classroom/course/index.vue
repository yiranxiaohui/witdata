<template>
    
    <div class="classroom-manage">
      <!-- <y-header title="课堂管理" left-arrow @click-left="onBack" /> -->
      <YHeader></YHeader>
      <div class="course-info">
        <div class="course-avatar">
          <van-image
            round
            width="60"
            height="60"
            :src="courseInfo.coverImage || 'https://fastly.jsdelivr.net/npm/@vant/assets/cat.jpeg'"
          />
        </div>
        <div class="course-detail">
            <h3>{{ courseInfo.name || '未命名课程' }}</h3>
            <p>教师：{{ courseInfo.teacher?.nickname || '未知' }}</p>
            <p>学生数：{{ courseInfo.studentCount || 0 }}</p>
            <!-- 教师列表 -->
            <!-- <Divider content-position="left">授课教师</Divider>
            <Grid :column-num="3" :border="false">
                <GridItem v-for="teacher in teachers" :key="teacher.id">
                    <VanImage round width="60" height="60" :src="teacher.avatar" />
                    <div class="teacher-name">{{ teacher.name }}</div>
                    <div class="teacher-title">{{ teacher.title }}</div>
                </GridItem>
            </Grid> -->

            <!-- 学生列表 -->
            <!-- <Divider content-position="left">班级成员</Divider>
            <List>
                <Cell v-for="student in students" :key="student.id" :title="student.name" :label="student.studentId">
                    <template #icon>
                        <VanImage round width="40" height="40" :src="student.avatar" style="margin-right: 12px" />
                    </template>
                </Cell>
            </List> -->
        </div>
        
      </div>
      
      <van-grid :column-num="2" :gutter="10" square v-if="isTeacher">
        <van-grid-item 
          v-for="(item, index) in managementOptions" 
          :key="index"
          :icon="item.icon"
          :text="item.text"
          @click="navigateTo(item.path)"
        />
      </van-grid>
      
      <div class="course-code-section" v-if="courseInfo.code && isTeacher">
        <div class="code-title">邀请码</div>
        <div class="code-content">
          <span class="code">{{ courseInfo.code }}</span>
          <van-button size="small" type="primary" @click="copyCode">复制</van-button>
        </div>
        <p class="code-tip">分享此邀请码给学生，让他们加入课程</p>
      </div>
    </div>
  </template>
  
  <script setup lang="ts">
  import { ref, onMounted, reactive } from 'vue';
  import { useRouter, useRoute } from 'vue-router';
  import { showToast } from 'vant';
  import YHeader from '@/components/YHeader.vue';
  import type { Course } from '@/api/classroom/type';
  import { useUserStore } from '@/store/user';
  import { v4 as uuidv4 } from 'uuid';
  // 模拟数据，实际应该从API获取
  const courseInfo = ref<Course>({
    id: uuidv4(),
    name: '高级Web开发',
    description: '学习现代Web开发技术和框架',
    coverImage: '',
    teacher: {
      id: '1',
      nickname: '张教授',
      avatar: ''
    },
    studentCount: 42,
    createTime: new Date().toISOString(),
    code: 'WEBDEV2023'
  });
  
  const managementOptions = [
    { 
      text: '学生管理', 
      icon: 'friends-o', 
      path: '/classroom/manage/students' 
    },
    { 
      text: '教师管理', 
      icon: 'manager-o', 
      path: '/classroom/manage/teachers' 
    },
    { 
      text: '作业管理', 
      icon: 'bookmark-o', 
      path: '/classroom/manage/assignments' 
    },
    { 
      text: '考试管理', 
      icon: 'todo-list-o', 
      path: '/classroom/manage/exams' 
    }
  ];
  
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

  const router = useRouter();
  const isTeacher = ref(false);

  const checkRole = () => {
    const userStore = useUserStore();
    let userRoleCode = userStore.getRoleCode;
    if (userRoleCode == 'TEACHER') {
        isTeacher.value = true;
    }else{
        isTeacher.value = false;
    }
}
  
  onMounted(async () => {
    // 实际项目中应该从API获取课程信息
    // const courseId = route.query.id as string;
    // if (courseId) {
    //   try {
    //     const res = await getCourseDetail(courseId);
    //     courseInfo.value = res.data;
    //   } catch (error) {
    //     console.error('获取课程信息失败', error);
    //   }
    // }
    checkRole();
  });
  
  
  const navigateTo = (path: string) => {
    router.push({
      path,
      query: { courseId: courseInfo.value.id }
    });
  };
  
  const copyCode = () => {
    if (courseInfo.value.code) {
      navigator.clipboard.writeText(courseInfo.value.code)
        .then(() => {
          showToast('邀请码已复制');
        })
        .catch(err => {
          console.error('复制失败', err);
          showToast('复制失败');
        });
    }
  };
  </script>
  
  <style scoped lang="scss">
  .classroom-manage {
    background-color: #f7f8fa;
    min-height: 100vh;
    padding-bottom: 20px;
  }
  
  .course-info {
    margin: 16px;
    padding: 16px;
    background-color: #fff;
    border-radius: 8px;
    display: flex;
    align-items: center;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
  }
  
  .course-avatar {
    margin-right: 16px;
  }
  
  .course-detail h3 {
    margin: 0 0 8px 0;
    font-size: 18px;
    font-weight: 600;
  }
  
  .course-detail p {
    margin: 4px 0;
    color: #646566;
    font-size: 14px;
  }
  
  .course-code-section {
    margin: 20px 16px;
    padding: 16px;
    background-color: #fff;
    border-radius: 8px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
  }
  
  .code-title {
    font-size: 16px;
    font-weight: 500;
    margin-bottom: 12px;
  }
  
  .code-content {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 8px;
  }
  
  .code {
    font-size: 20px;
    font-weight: 600;
    letter-spacing: 1px;
    color: #1989fa;
  }
  
  .code-tip {
    font-size: 13px;
    color: #969799;
    margin: 8px 0 0 0;
  }

  .classroom-page {
    height: 80%;
    padding: 5px;

    .class-card {
        margin-bottom: 20px;
        border-radius: 8px;
        box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);

        .class-desc {
            margin-top: 8px;
            color: #666;
            line-height: 1.5;
        }

        .header-container {
            display: flex;
            justify-content: space-between;
            align-items: center;
            width: 100%;

            h3 {
                margin: 0;
                flex: 1;
            }

            .join-btn {
                margin-left: 16px;
            }
        }
    }

    .teacher-name {
        margin: 8px 0 4px;
        font-weight: 500;
        text-align: center;
    }

    .teacher-title {
        color: #999;
        font-size: 12px;
        text-align: center;
    }

    .van-list {
        .van-cell {
            padding: 12px;
            align-items: center;
        }
    }
}
  </style>