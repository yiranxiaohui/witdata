<script setup lang="ts">
import { Subject } from '@/api/subject/type';
import { router } from '@/router';
import { useUserStore } from '@/store/user';
import { onMounted, ref, Ref } from 'vue';

const Subject = defineModel() as Ref<Subject>;
const userId = ref('');
onMounted(() => {
    const userStore = useUserStore();
    userId.value = userStore.getId;
})
const toManage = () => {
    if (Subject.value.id != null && Subject.value.id != undefined) {
        router.push({
            name: 'QuestionManage',
            query: {
                "id": Subject.value.id
            }
        });
    }
}
</script>

<template>
    <div class="top">
        <div class="image">
            <van-image width="100" height="100" round
                :src="Subject.avatar"
            />
            <div class="button" v-if="Subject.creator.id === userId">
                <van-button type="primary" @click="toManage">管理</van-button>
            </div>
        </div>
        <div class="right">
            <p>{{ Subject.name }}</p>
            <p style="font-size: 13px;">创建者：{{ Subject.creator.nickname }}</p>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.top {
    margin: 3%;
    display: flex;
    background-color: white;
    border-radius: 15px;
    padding: 3%;
    .image {
        width: 50%;
        display: flex;
        align-items: center;
        .button {
            margin-left: 10%;
        }
    }
    .right {
        display: flex;
        flex-direction: column;
        align-items: center;
        width: 50%;
        justify-content: center;
    }
}
</style>