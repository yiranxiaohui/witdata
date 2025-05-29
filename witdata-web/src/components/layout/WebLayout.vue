<script setup lang="ts">
import { useAuthStore } from '@/store/auth';
import { useUserStore } from '@/store/user';
import { useRouter } from 'vue-router';
import { ref, computed } from 'vue';

const authStore = useAuthStore();
const userStore = useUserStore();
const router = useRouter();
const isLoggedIn = computed(() => authStore.getIsLogin);
const userAvatar = computed(() => userStore.user?.avatar || '');
const username = computed(() => userStore.user?.nickname || userStore.user?.username || '用户');

// 导航菜单项
const menuItems = [
//   { name: '首页', path: '/home', icon: 'home-o' },
  // { name: 'AI助教', path: '/assistant', icon: 'bulb-o' },
  { name: '知识图谱', path: '/knowledge-graph', icon: 'cluster-o' },
  { name: '智能编程', path: '/user/code/list', icon: 'edit' },
  { name: '刷题测验', path: '/subject', icon: 'orders-o' },
  { name: '智能教学', path: '/smart-teaching', icon: 'star-o' },
  { name: '学习社区', path: '/community', icon: 'friends-o' },
  // { name: '消息', path: '/message', icon: 'chat-o' },
//   { name: '我的', path: '/my', icon: 'user-o' }
];

const activeKey = computed(() => {
  const path = router.currentRoute.value.path;
  for (const item of menuItems) {
    if (path.startsWith(item.path)) {
      return item.path;
    }
  }
  return '/home';
});

const onMenuSelect = (path: string) => {
  router.push(path);
};

const logout = () => {
  authStore.logout();
};
</script>

<template>
  <div class="web-layout">
    <!-- 顶部导航栏 -->
    <header class="header">
      <div class="logo" @click="router.push('/')">
        <van-icon name="apps-o" size="24" />
        <span>WitData</span>
      </div>
      
      <nav class="main-nav">
        <template v-for="item in menuItems" :key="item.path">
          <a 
            :class="['nav-item', activeKey === item.path ? 'active' : '']" 
            @click="onMenuSelect(item.path)"
          >
            <van-icon :name="item.icon" />
            <span>{{ item.name }}</span>
          </a>
        </template>
      </nav>
      
      <div class="user-actions">
        <template v-if="isLoggedIn">
          <div class="user-menu">
            <div class="avatar-wrapper">
              <img v-if="userAvatar" :src="userAvatar" class="user-avatar" alt="用户头像" />
              <van-icon v-else name="user-circle-o" size="24" class="default-avatar" />
              
              <div class="dropdown-menu">
                <div class="dropdown-arrow"></div>
                <div class="dropdown-header">
                  <img v-if="userAvatar" :src="userAvatar" class="menu-avatar" alt="用户头像" />
                  <van-icon v-else name="user-circle-o" size="36" class="menu-default-avatar" />
                  <div class="user-info">
                    <div class="username">{{ username }}</div>
                    <div class="view-profile" @click="router.push('/user/info')">查看个人资料</div>
                  </div>
                </div>
                <div class="dropdown-divider"></div>
                <div class="dropdown-items">
                  <!-- <div class="menu-item" @click="router.push('/user/info')">
                    <van-icon name="user-o" />
                    <span>个人信息</span>
                  </div> -->
                  <!-- <div class="menu-item" @click="router.push('/setting')">
                    <van-icon name="setting-o" />
                    <span>设置</span>
                  </div> -->
                  <div class="menu-item" @click="router.push('/message')">
                    <van-icon name="chat-o" />
                    <span>我的消息</span>
                  </div>
                  <!-- <div class="menu-item" @click="router.push('/user/code/list')">
                    <van-icon name="edit" />
                    <span>在线编程</span>
                  </div>
                  <div class="menu-item" @click="router.push('/subject')">
                    <van-icon name="cluster-o" />
                    <span>刷题测验</span>
                  </div> -->
                  <div class="menu-item" @click="router.push('/classroom')">
                    <van-icon name="flower-o" />
                    <span>课堂列表</span>
                  </div>
                </div>
                <div class="dropdown-divider"></div>
                <div class="dropdown-footer">
                  <div class="menu-item logout" @click="logout">
                    <van-icon name="revoke" />
                    <span>退出登录</span>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </template>
        <template v-else>
          <div class="login-actions">
            <van-button plain type="primary" size="small" @click="router.push('/login')">
              登录
            </van-button>
          </div>
        </template>
      </div>
    </header>
    
    <!-- 主内容区域 -->
    <main class="main-content">
      <router-view />
    </main>
  </div>
</template>

<style lang="scss" scoped>
.web-layout {
  display: flex;
  flex-direction: column;
  min-height: 100vh;
  background-color: #f7f8fa;
  
  .header {
    height: 60px;
    background-color: #fff;
    box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
    display: flex;
    align-items: center;
    padding: 0 24px;
    position: sticky;
    top: 0;
    z-index: 1000;
    
    .logo {
      display: flex;
      align-items: center;
      font-size: 20px;
      font-weight: bold;
      color: #1989fa;
      margin-right: 48px;
      cursor: pointer;
      
      span {
        margin-left: 8px;
      }
    }
    
    .main-nav {
      display: flex;
      flex: 1;
      // justify-content: center;
      gap: 8px;
      
      @media (max-width: 768px) {
        display: none;
      }
      
      .nav-item {
        display: flex;
        align-items: center;
        padding: 0 32px;
        height: 40px;
        color: #646566;
        cursor: pointer;
        transition: all 0.3s ease;
        border-radius: 8px;
        margin: 8px 4px;
        font-size: 16px;
        font-weight: 500;
        position: relative;
        overflow: hidden;
        
        &::before {
          content: '';
          position: absolute;
          top: 0;
          left: 0;
          right: 0;
          bottom: 0;
          // background: linear-gradient(135deg, #1989fa, #4fc3f7);
          background: #1989fa;
          opacity: 0;
          transition: all 0.3s ease;
          z-index: -1;
        }
        
        &:hover {
          color: #1989fa;
          background-color: rgba(25, 137, 250, 0.08);
          transform: translateY(-1px);
          box-shadow: 0 4px 12px rgba(25, 137, 250, 0.15);
          
          &::before {
            opacity: 0.05;
          }
        }
        
        &.active {
          color: #fff;
          // background: linear-gradient(135deg, #1989fa, #4fc3f7);
          background: #1989fa;
          font-weight: 600;
          transform: translateY(-1px);
          box-shadow: 0 6px 16px rgba(25, 137, 250, 0.3);
          
          &::before {
            opacity: 1;
          }
          
          .van-icon {
            transform: scale(1.1);
          }
        }
        
        .van-icon {
          transition: all 0.3s ease;
        }
        
        span {
          margin-left: 8px;
          font-size: 16px;
          letter-spacing: 0.5px;
        }
      }
    }
    
    .user-actions {
      margin-left: auto;
      
      .user-menu {
        .avatar-wrapper {
          position: relative;
          
          .user-avatar, .default-avatar {
            display: flex;
            align-items: center;
            justify-content: center;
            width: 36px;
            height: 36px;
            border-radius: 50%;
            background-color: #f2f3f5;
            color: #1989fa;
            cursor: pointer;
            object-fit: cover;
            border: 2px solid transparent;
            transition: all 0.2s ease;
            
            &:hover {
              border-color: #1989fa;
              box-shadow: 0 2px 8px rgba(25, 137, 250, 0.2);
            }
          }
          
          .dropdown-menu {
            position: absolute;
            top: calc(100% + 10px);
            right: 0;
            width: 200px;
            background-color: #fff;
            border-radius: 8px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
            opacity: 0;
            visibility: hidden;
            transform: translateY(-10px);
            transition: all 0.25s ease;
            z-index: 1000;
            overflow: hidden;
            
            .dropdown-arrow {
              position: absolute;
              top: -8px;
              right: 10px;
              width: 16px;
              height: 16px;
              background-color: #fff;
              transform: rotate(45deg);
              box-shadow: -2px -2px 5px rgba(0, 0, 0, 0.04);
            }
            
            .dropdown-header {
              display: flex;
              align-items: center;
              padding: 16px;
              background-color: #f8f9fa;
              
              .menu-avatar, .menu-default-avatar {
                width: 48px;
                height: 48px;
                border-radius: 50%;
                object-fit: cover;
                background-color: #f2f3f5;
                color: #1989fa;
              }
              
              .user-info {
                margin-left: 12px;
                
                .username {
                  font-weight: 500;
                  font-size: 16px;
                  color: #323233;
                  margin-bottom: 4px;
                }
                
                .view-profile {
                  font-size: 12px;
                  color: #1989fa;
                  cursor: pointer;
                  
                  &:hover {
                    text-decoration: underline;
                  }
                }
              }
            }
            
            .dropdown-divider {
              height: 1px;
              background-color: #f2f3f5;
              margin: 0;
            }
            
            .dropdown-items {
              padding: 8px 0;
            }
            
            .dropdown-footer {
              padding: 8px 0;
            }
            
            .menu-item {
              display: flex;
              align-items: center;
              padding: 10px 16px;
              color: #323233;
              cursor: pointer;
              font-size: 14px;
              transition: all 0.15s ease;
              
              &:hover {
                background-color: #f7f8fa;
                color: #1989fa;
              }
              
              span {
                margin-left: 10px;
              }
              
              &.logout {
                color: #ee0a24;
                
                &:hover {
                  background-color: rgba(238, 10, 36, 0.05);
                  color: #ee0a24;
                }
              }
            }
          }
          
          &:hover .dropdown-menu {
            opacity: 1;
            visibility: visible;
            transform: translateY(0);
          }
        }
      }
      
      .login-actions {
        .van-button {
          padding: 0 16px;
          height: 32px;
          border-radius: 16px;
          font-weight: 500;
          
          &:hover {
            opacity: 0.9;
          }
        }
      }
    }
  }
  
  .main-content {
    flex: 1;
    padding: 24px;
    overflow-y: auto;
    margin: 0 auto;
    width: 100%;
    max-width: 1280px;
    
    @media (max-width: 768px) {
      padding: 16px;
    }
  }
}

@media (max-width: 768px) {
  .web-layout .layout-container .main-content {
    margin-left: 0;
  }
}
</style>
