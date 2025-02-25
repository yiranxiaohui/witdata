<script setup lang="ts">
import { getArticleListByTagId, getCommunityTagList } from '@/api/community';
import { Tag } from '@/api/system/tag/type';
import { onMounted, Ref, ref } from 'vue';

const communityId = defineModel() as Ref<string>;
const tagList = ref([] as Tag[]);

const active = ref(0);
onMounted(() => {
    getCommunityTagList(communityId.value).then((res) => {
        tagList.value = res.data as Tag[];
    })
});

const cut = (name: string, title: string, event: MouseEvent, disabled: boolean) => {
    getArticleListByTagId(communityId.value, name).then(() => {

    });
}

</script>

<template>
    <div>
        <van-tabs v-model:active="active" @click-tab="cut" swipeable>
            <van-tab v-for="(item, index) in tagList" :title="item.name" :name="item.id">
                <div>
                    
                </div>
            </van-tab>
        </van-tabs>
    </div>
</template>