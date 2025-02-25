<script setup lang="ts">
import { getArticleListByTagId, getCommunityTagList } from '@/api/community';
import { ArticleVo } from '@/api/community/type';
import { Tag } from '@/api/system/tag/type';
import Comment from '@/components/icons/community/Comment.vue';
import Dislike from '@/components/icons/community/Dislike.vue';
import Like from '@/components/icons/community/Like.vue';
import Share from '@/components/icons/community/Share.vue';
import { onMounted, Ref, ref } from 'vue';

const communityId = defineModel() as Ref<string>;
const tagList = ref([] as Tag[]);
const articleList = ref([] as ArticleVo[]);
const active = ref(0);
onMounted(async () =>  {
    const res = await getCommunityTagList(communityId.value);
    tagList.value = res.data as Tag[];
    if (tagList.value.length !== 0) {
        getArticleListByTagId(communityId.value, tagList.value[active.value].id).then((res) => {
            articleList.value = res.data;
        });
    }
});

const cut = (data: {name: string, title: string, event: MouseEvent, disabled: boolean}) => {
    getArticleListByTagId(communityId.value, data.name).then((res) => {
        articleList.value = res.data;
    });
}

</script>

<template>
    <div>
        <van-tabs v-model:active="active" @click-tab="cut" swipeable>
            <van-tab v-for="(item, index) in tagList" :title="item.name" :name="item.id">
                <div>
                    <div v-for="item in articleList" class="item">
                        <div class="header">
                            <van-image round width="50" height="50"
                                :src="item.user.avatar"
                            />
                            <p class="text">{{ item.user.nickname }}</p>
                        </div>
                        <div class="content">
                            <p>{{ item.content }}</p>
                        </div>
                        <div class="bottom">
                            <Share></Share>
                            <Comment></Comment>
                            <Like></Like>
                            <Dislike></Dislike>
                        </div>
                    </div>
                </div>
            </van-tab>
        </van-tabs>
    </div>
</template>

<style>
.item {
    background-color: white;
    margin: 3%;
    border-radius: 15px;
    padding: 3%;
    .header {
        display: flex;
        .text {
            margin-left: 3%;
        }
    }
    .content {
    }
    .bottom {
        display: flex;
        justify-content: space-between;
    }
}
</style>