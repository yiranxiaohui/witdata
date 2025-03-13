<script setup lang="ts">
import { getSubjectInfo } from '@/api/subject';
import { Subject } from '@/api/subject/type';
import { onBeforeMount, ref } from 'vue';
import { useRoute } from 'vue-router';
import Top from './components/Top.vue';
import Body from './components/Body.vue';
import Header from './components/Header.vue';
const id = ref('');
const Subject = ref({
    creator: {
        nickname: ''
    }
} as Subject);

onBeforeMount(() => {
    const route = useRoute();
    if (!Array.isArray(route.query.id)) {
        id.value = route.query.id as string;
        init();
    }
})

const init = () => {
    getSubjectInfo(id.value).then((res) => {
        Subject.value = res.data;
    })
}

</script>

<template>
    <div class="container">
        <Header></Header>
        <div class="content">
            <Top v-model="Subject"></Top>
            <Body v-model="Subject"></Body>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.container {
    width: 100%;
}
.content {
    display: flex;
    flex-direction: column;
    width: 100%;
}
</style>