<script setup lang="ts">
import { Environment } from '@/api/code/environment/type';
import MonacoEditor from './MonacoEditor.vue';
import Header from './Header.vue';
import { ref, Ref, watch } from 'vue';
import * as monaco from 'monaco-editor'
import { runCode } from '@/api/code';
import { listen } from '@tauri-apps/api/event';
import ExecuteTerm from './ExecuteTerm.vue';
const codeId = defineModel("codeId") as Ref<string>;
const environment = defineModel() as Ref<Environment>
const options = ref({} as monaco.editor.IStandaloneEditorConstructionOptions);
const content = ref('');
const show = ref(false);
const showContent = ref('');

watch(environment, () => {
    if (environment.value.type != undefined && environment.value.type != null) {
        options.value.language = environment.value.type;
    }
});

const run = () => {
    console.log(codeId.value, content.value);
    runCode(codeId.value, content.value);
    show.value = true;
}


listen<String>('/execute/message', async (event) => {
    console.log(event);
    showContent.value = showContent.value + event.payload;
})
</script>

<template>
    <div class="container">
        <Header class="header" @run="run"
            v-model:name="environment.name"
        />
        <MonacoEditor v-model:content="content"
            class="editor"
        />
        <van-floating-panel v-if="show">
            <ExecuteTerm v-model="showContent"></ExecuteTerm>
        </van-floating-panel>
    </div>
</template>

<style lang="scss" scoped>
.container {
    height: 100%;
    width: 100%;
    .header {
        height: 50px;
        background-color: black;
    }
    .editor {
        width: calc(100%);
        height: calc(100% - 50px);
    }
    .term {
        position: absolute;
        width: 100%;
        height: 200px;
    }
}
</style>