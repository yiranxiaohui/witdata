<script setup lang="ts">
import YHeader from '@/components/YHeader.vue';
import { computed, onMounted, ref } from 'vue';
import { useUserStore } from '@/store/user';
import { showToast } from 'vant';
import { router } from '@/router';

const showTeacher = ref(false);
const list = ref([] as any[]); // 列表数据
const loading = ref(false); // 加载状态
const finished = ref(false); // 是否加载完成
const isLoading = ref(false); // 下拉刷新状态
const searchKeyword = ref(''); // 搜索关键词

onMounted(() => {
    checkRole();
})

const back = () => {
    console.log("我要准备返回了嘛？")
    router.push('/home');
}
const checkRole = () => {
    const userStore = useUserStore();
    let userRoleCode = userStore.getRoleCode;
    if (userRoleCode == 'TEACHER') {
        showTeacher.value = true;
    } else {
        showTeacher.value = false;
    }
}

// 计算属性：根据搜索关键词过滤列表
const filteredList = computed(() => {
    if (!searchKeyword.value) {
        return list.value; // 如果没有搜索关键词，返回完整列表
    }
    return list.value.filter((item) =>
        item.title.includes(searchKeyword.value)
    );
});

// 模拟异步加载数据
const onLoad = () => {
    setTimeout(() => {
        for (let i = 0; i < 5; i++) {
            list.value.push({
                image: 'https://tse2-mm.cn.bing.net/th/id/OIP-C.Ko3rLErQKPke4WpPgvdBBAHaHa?rs=1&pid=ImgDetMain',
                title: `我的课堂 ${list.value.length + 1}`,
                description: '这是课堂描述',
                icon: 'fire-o',
            });
        }
        loading.value = false; // 结束加载

        // 如果列表长度大于等于 5，标记为加载完成
        if (list.value.length >= 5) {
            finished.value = true;
        }
    }, 1000);
};

// 下拉刷新
const onRefresh = () => {
    setTimeout(() => {
        list.value = []; // 清空列表
        onLoad(); // 重新加载数据
        isLoading.value = false; // 结束刷新
        showToast('刷新成功');
    }, 1000);
};

// 进入课堂按钮点击事件
const enterClassroom = (item) => {
    showToast(`进入课堂：${item.title}`);
    router.push({ name: 'course', query: { t: item.title, d: item.description } })
    // 这里可以添加跳转到课堂页面的逻辑
    // 例如：this.$router.push({ name: 'Classroom', params: { id: item.id } });
};

// 搜索事件
const onSearch = () => {
    showToast(`搜索关键词：${searchKeyword.value}`);
};

// 取消搜索事件
const onCancel = () => {
    searchKeyword.value = ''; // 清空搜索关键词
    showToast('已取消搜索');
};

defineExpose({
    list,
    searchKeyword,
    filteredList,
    loading,
    finished,
    isLoading,
    onLoad,
    onRefresh,
    enterClassroom,
    onSearch,
    onCancel,
});
</script>

<template>
    <div class="container">
        <!-- <YHeader></YHeader> -->
        <div class="container-icon">
        <div class="icon">
            <van-icon @click="back" name="arrow-left" size="32" />
        </div>
    </div>
        <div class="list-container">
            <!-- 搜索框 -->
            <!-- <van-search v-model="searchKeyword" placeholder="请输入课堂名称" show-action @search="onSearch"
                @cancel="onCancel" /> -->
            <div class="classroom-list">
                <!-- 下拉刷新 -->
                <van-pull-refresh v-model="isLoading" @refresh="onRefresh">
                    <!-- 列表 -->
                    <van-list v-model="loading" :finished="finished" finished-text="没有更多了" @load="onLoad">
                        <van-cell v-for="(item, index) in list" :key="index" :title="item.title"
                            :label="item.description" :icon="item.icon">
                            <template #icon>
                                <van-image width="50" height="50" :src="item.image" fit="cover" round />
                            </template>
                            <template #extra>
                                <van-button type="primary" size="small" @click="enterClassroom(item)">
                                    进入课堂
                                </van-button>
                            </template>
                        </van-cell>
                    </van-list>
                </van-pull-refresh>
            </div>
        </div>
    </div>

</template>

<style lang="scss" scoped>
.list-container {
    height: 80%;
    padding: 5px;
}

.classroom-list {
    height: calc(100vh - 80px);
    /* 减去顶部导航栏高度 */
    overflow: auto;
    /* 允许滚动 */
}

.van-cell {
    align-items: center;
}

.van-image {
    margin-right: 10px;
}
</style>