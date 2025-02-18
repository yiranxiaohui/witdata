<script setup lang="ts">
import { onMounted, ref } from 'vue';
import { useRoute } from 'vue-router';
import Editor from './components/Editor.vue';
import { Environment } from '@/api/code/environment/type';
import { getEnvironmentInfoByCodeId } from '@/api/code';

const environment = ref({} as Environment)
const codeId = ref('');

onMounted(() => {
    const route = useRoute();
    const id = route.query.id;
    if (id != null && !Array.isArray(id)) {
        codeId.value = id;
        getEnvironmentInfoByCodeId(id as string).then((res) => {
            environment.value = res.data as Environment;
        })
    }
})
</script>

<template>
    <div class="container">
        <Editor class="editor" v-model:codeId="codeId"
            v-model="environment"
        />
    </div>
</template>

<style lang="scss" scoped>
.container {
    width: 100%;
    height: 100%;
    .editor {
        height: calc(100%);
    }
}
</style>