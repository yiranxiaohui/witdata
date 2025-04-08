<template>
    <div class="create-classroom">
      <y-header title="创建课程" left-arrow @click-left="onBack" />
      
      <van-form @submit="onSubmit" class="create-form">
        <!-- 基本信息部分 -->
        <div class="form-section">
          <div class="section-title">基本信息</div>
          <van-cell-group inset>
            <van-field
              v-model="formData.name"
              name="name"
              label="课程名称"
              placeholder="请输入课程名称"
              :rules="[{ required: true, message: '请输入课程名称' }]"
            />
            
            <van-field
              v-model="formData.code"
              name="code"
              label="课程代码"
              placeholder="请输入课程代码（选填）"
            />
            
            <van-field
              name="category"
              label="课程分类"
              is-link
              readonly
              :model-value="formData.category?.name"
              placeholder="请选择课程分类"
              @click="showCategoryPicker = true"
            />
            
            <van-field name="term" label="学期">
              <template #input>
                <van-radio-group v-model="formData.term" direction="horizontal">
                  <van-radio name="first">第一学期</van-radio>
                  <van-radio name="second">第二学期</van-radio>
                </van-radio-group>
              </template>
            </van-field>
            
            <van-field
              readonly
              name="time"
              label="上课时间"
              :model-value="getTimeText"
              placeholder="请选择上课时间"
              is-link
              @click="showTimePicker = true"
            />
          </van-cell-group>
        </div>
        
        <!-- 课程封面部分 -->
        <div class="form-section">
          <div class="section-title">课程封面</div>
          <div class="cover-upload">
            <van-uploader
              v-model="formData.coverImage"
              :max-count="1"
              :after-read="afterCoverRead"
              :before-read="beforeCoverRead"
            >
              <div class="upload-area" :class="{ 'has-image': formData.coverImage.length > 0 }">
                <template v-if="formData.coverImage.length === 0">
                  <van-icon name="photograph" />
                  <div class="upload-text">上传课程封面</div>
                  <div class="upload-tip">建议尺寸 800x400，JPG、PNG格式</div>
                </template>
                <img v-else :src="formData.coverImage[0].content || formData.coverImage[0].url" alt="课程封面">
              </div>
            </van-uploader>
          </div>
        </div>
        
        <!-- 课程简介部分 -->
        <div class="form-section">
          <div class="section-title">课程简介</div>
          <van-cell-group inset>
            <van-field
              v-model="formData.description"
              name="description"
              type="textarea"
              rows="4"
              placeholder="请输入课程简介，介绍课程内容、目标等"
              :rules="[{ required: true, message: '请输入课程简介' }]"
            />
            
            <van-field
              v-model="formData.requirements"
              name="requirements"
              type="textarea"
              rows="3"
              placeholder="请输入学习要求（选填）"
            />
          </van-cell-group>
        </div>
        
        <!-- 课程设置部分 -->
        <div class="form-section">
          <div class="section-title">课程设置</div>
          <van-cell-group inset>
            <van-cell title="允许学生自由加入" center>
              <template #right-icon>
                <van-switch v-model="formData.allowFreeJoin" size="20" />
              </template>
            </van-cell>
            
            <van-cell title="开启作业评分" center>
              <template #right-icon>
                <van-switch v-model="formData.enableAssignmentGrading" size="20" />
              </template>
            </van-cell>
            
            <van-cell title="开启考试功能" center>
              <template #right-icon>
                <van-switch v-model="formData.enableExam" size="20" />
              </template>
            </van-cell>
            
            <van-field
              v-if="!formData.allowFreeJoin"
              v-model="formData.joinCode"
              center
              label="加课验证码"
            >
              <template #button>
                <van-button size="small" type="primary" @click="generateJoinCode">生成</van-button>
              </template>
            </van-field>
            
            <van-field
              v-model.number="formData.maxStudents"
              type="digit"
              label="人数上限"
              placeholder="不填则不限制"
            />
          </van-cell-group>
        </div>
        
        <!-- 提交按钮 -->
        <div class="submit-bar">
          <van-button round block type="primary" native-type="submit" :loading="isSubmitting">
            创建课程
          </van-button>
        </div>
      </van-form>
      
      <!-- 分类选择弹窗 -->
      <van-popup v-model:show="showCategoryPicker" position="bottom">
        <van-picker
          :columns="categoryColumns"
          @confirm="onCategoryConfirm"
          @cancel="showCategoryPicker = false"
          :default-index="categoryDefaultIndex"
        />
      </van-popup>
      
      <!-- 时间选择弹窗 -->
      <van-popup v-model:show="showTimePicker" position="bottom">
        <van-picker
          :columns="timeColumns"
          @confirm="onTimeConfirm"
          @cancel="showTimePicker = false"
          :default-index="timeDefaultIndex"
        />
      </van-popup>
    </div>
  </template>
  
  <script setup lang="ts">
  import { ref, computed } from 'vue';
  import { useRouter } from 'vue-router';
  import { showToast, showSuccessToast } from 'vant';
  import YHeader from '@/components/YHeader.vue';
  import type { UploaderFileListItem } from 'vant';
  
  interface Category {
    id: string;
    name: string;
  }
  
  interface CourseTime {
    day: number;
    startTime: string;
    endTime: string;
  }
  
  const router = useRouter();
  const isSubmitting = ref(false);
  
  // 表单数据
  const formData = ref({
    name: '',
    code: '',
    category: null as Category | null,
    term: 'first',
    time: null as CourseTime | null,
    coverImage: [] as UploaderFileListItem[],
    description: '',
    requirements: '',
    allowFreeJoin: true,
    enableAssignmentGrading: true,
    enableExam: true,
    joinCode: '',
    maxStudents: ''
  });
  
  // 分类选择相关
  const showCategoryPicker = ref(false);
  const categoryColumns = [
    { text: '计算机科学', value: '1' },
    { text: '软件工程', value: '2' },
    { text: '人工智能', value: '3' },
    { text: '数据科学', value: '4' },
    { text: '网络安全', value: '5' }
  ];
  const categoryDefaultIndex = ref(0);
  
  // 时间选择相关
  const showTimePicker = ref(false);
  const weekdays = ['周一', '周二', '周三', '周四', '周五'];
  const timeSlots = [
    '08:00-09:40',
    '10:00-11:40',
    '14:00-15:40',
    '16:00-17:40',
    '19:00-20:40'
  ];
  
  const timeColumns = [
    {
      values: weekdays,
      defaultIndex: 0
    },
    {
      values: timeSlots,
      defaultIndex: 0
    }
  ];
  const timeDefaultIndex = ref(0);
  
  // 计算属性：显示的时间文本
  const getTimeText = computed(() => {
    if (!formData.value.time) return '';
    const weekday = weekdays[formData.value.time.day];
    return `${weekday} ${formData.value.time.startTime}-${formData.value.time.endTime}`;
  });
  
  // 返回上一页
  const onBack = () => {
    router.back();
  };
  
  // 分类选择确认
  const onCategoryConfirm = (value: { text: string; value: string }) => {
    formData.value.category = {
      id: value.value,
      name: value.text
    };
    showCategoryPicker.value = false;
  };
  
  // 时间选择确认
  const onTimeConfirm = (values: string[]) => {
    const [weekday, timeSlot] = values;
    const weekdayIndex = weekdays.indexOf(weekday);
    const [startTime, endTime] = timeSlot.split('-');
    
    formData.value.time = {
      day: weekdayIndex,
      startTime,
      endTime
    };
    showTimePicker.value = false;
  };
  
  // 封面上传前的验证
  const beforeCoverRead = (file: File) => {
    // 验证文件类型
    const allowedTypes = ['image/jpeg', 'image/png'];
    if (!allowedTypes.includes(file.type)) {
      showToast('请上传 JPG 或 PNG 格式的图片');
      return false;
    }
    
    // 验证文件大小（最大 2MB）
    const maxSize = 2 * 1024 * 1024;
    if (file.size > maxSize) {
      showToast('图片大小不能超过 2MB');
      return false;
    }
    
    return true;
  };
  
  // 封面上传后的处理
  const afterCoverRead = (file: UploaderFileListItem) => {
    // 实际项目中这里应该调用API上传图片
    console.log('上传图片:', file);
  };
  
  // 生成加课验证码
  const generateJoinCode = () => {
    const code = Math.random().toString(36).substr(2, 6).toUpperCase();
    formData.value.joinCode = code;
  };
  
  // 表单提交
  const onSubmit = async () => {
    // 表单验证
    if (!formData.value.category) {
      showToast('请选择课程分类');
      return;
    }
    
    if (!formData.value.time) {
      showToast('请选择上课时间');
      return;
    }
    
    if (formData.value.coverImage.length === 0) {
      showToast('请上传课程封面');
      return;
    }
    
    if (!formData.value.allowFreeJoin && !formData.value.joinCode) {
      showToast('请生成加课验证码');
      return;
    }
    
    try {
      isSubmitting.value = true;
      
      // 实际项目中这里应该调用API创建课程
      await new Promise(resolve => setTimeout(resolve, 1000));
      
      showSuccessToast('课程创建成功');
      
      // 跳转到课程列表页
      router.push({
        path: '/classroom/list'
      });
    } catch (error) {
      console.error('创建课程失败:', error);
      showToast('创建失败，请重试');
    } finally {
      isSubmitting.value = false;
    }
  };
  </script>
  
  <style scoped>
  .create-classroom {
    background-color: #f7f8fa;
    min-height: 100vh;
    padding-bottom: 80px;
  }
  
  .create-form {
    padding: 16px;
  }
  
  .form-section {
    margin-bottom: 24px;
  }
  
  .section-title {
    margin-bottom: 12px;
    padding-left: 8px;
    font-size: 16px;
    font-weight: 500;
    color: #323233;
    position: relative;
  }
  
  .section-title::before {
    content: '';
    position: absolute;
    left: 0;
    top: 4px;
    bottom: 4px;
    width: 3px;
    background-color: #1989fa;
    border-radius: 1px;
  }
  
  .cover-upload {
    padding: 16px;
    background-color: #fff;
    border-radius: 8px;
  }
  
  .upload-area {
    width: 100%;
    height: 200px;
    border: 2px dashed #dcdee0;
    border-radius: 8px;
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    cursor: pointer;
    transition: all 0.3s;
  }
  
  .upload-area:hover {
    border-color: #1989fa;
  }
  
  .upload-area.has-image {
    border: none;
  }
  
  .upload-area.has-image img {
    width: 100%;
    height: 100%;
    object-fit: cover;
    border-radius: 8px;
  }
  
  .upload-area .van-icon {
    font-size: 48px;
    color: #969799;
  }
  
  .upload-text {
    margin-top: 12px;
    font-size: 16px;
    color: #323233;
  }
  
  .upload-tip {
    margin-top: 8px;
    font-size: 12px;
    color: #969799;
  }
  
  .submit-bar {
    position: fixed;
    bottom: 0;
    left: 0;
    right: 0;
    padding: 16px;
    background-color: #fff;
    box-shadow: 0 -2px 8px rgba(0, 0, 0, 0.05);
  }
  
  :deep(.van-field__label) {
    width: 80px;
  }
  
  :deep(.van-cell-group) {
    margin: 0;
  }
  </style>