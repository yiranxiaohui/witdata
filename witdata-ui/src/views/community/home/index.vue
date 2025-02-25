<script setup lang="ts">
import { checkWhetherToJoin, getCommunityInfo, getCommunityMember, joinCommunity } from '@/api/community';
import { Community } from '@/api/community/type';
import Header from './components/Header.vue';
import { onMounted, ref } from 'vue';
import { useRoute } from 'vue-router';
import { useUserStore } from '@/store/user';

const community = ref({} as Community);
const member = ref(0);
const joined = ref(false);

onMounted(() => {
    const route = useRoute();
    const id = route.query.id;
    if (id != undefined && !Array.isArray(id)) {
        getCommunityInfo(id).then(res => {
            community.value = res.data as Community;
        })
        getCommunityMember(id).then((res) => {
            member.value = res.data as number;
        })
        checkWhetherToJoin(id).then((res) => {
            joined.value = res.data as boolean;
        })
    }
})

const join = () => {
    const userStore = useUserStore();
    joinCommunity(community.value.id, userStore.getId).then(() => {
        joined.value = true;
    })
}

</script>

<template>
    <div class="container">
        <Header></Header>
        <div class="info">
            <van-image radius="7px"
                width="100"
                height="100"
                :src="community.url"
            />
            <div class="center">
                <p class="name">{{ community.name }}</p>
                <div class="row">
                    <span style="color: white; margin-right: 10px;">{{ member }}</span>
                    <span style="color: white;">{{ community.title }}</span>
                </div>
            </div>
            <div class="right">
                <van-button size="small" style="width: 100%;" round type="default" v-if="joined">已加入</van-button>
                <van-button size="small" style="width: 100%;" round type="primary" v-else @click="join">加入</van-button>
            </div>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.info {
    display: flex;
    background-color: rgba(81, 102, 194, 0.616);
    width: 94%;
    justify-content: space-between;
    padding: 3%;
    .center {
        width: 44%;
        display: flex;
        flex-direction: column;
        align-items: start;
        margin-left: 3%;
        margin-right: 3%;
        .name {
            font-size: 19px;
            .row {
                display: flex;
            }
        }
        p {
            color: white;
        }
    }
    .right {
        width: 20%;
        display: flex;
        align-items: center;
    }
}
</style>