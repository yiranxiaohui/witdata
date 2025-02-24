<script setup lang="ts">
import { checkWhetherToJoin, getCommunityInfo, getCommunityMember } from '@/api/community';
import { Community } from '@/api/community/type';
import YHeader from '@/components/YHeader.vue';
import { onMounted, ref } from 'vue';
import { useRoute } from 'vue-router';

const community = ref({} as Community);
const member = ref(0);
const joined = ref(false);

onMounted(() => {
    const route = useRoute();
    const id = route.query.id;
    if (id != undefined && !Array.isArray(id)) {
        getCommunityInfo(id).then(res => {
            console.log(res);
            community.value = res.data;
        })
        getCommunityMember(id).then((res) => {
            member.value = res.data as number;
        })
        checkWhetherToJoin(id).then((res) => {
            joined.value = res.data as boolean;
        })
    }
})

</script>

<template>
    <div class="container">
        <YHeader></YHeader>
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

            </div>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.info {
    display: flex;
    background-color: rgba(81, 102, 194, 0.616);
    .center {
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
}
</style>