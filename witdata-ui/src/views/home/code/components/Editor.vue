<script setup lang="ts">
import { Environment } from '@/api/code/environment/type';
import MonacoEditor from './MonacoEditor.vue';
import Header from './Header.vue';
import { ref, Ref, watch } from 'vue';
import * as monaco from 'monaco-editor'
import { runCode } from '@/api/code';
const codeId = defineModel("codeId") as Ref<string>;
const environment = defineModel() as Ref<Environment>
const options = ref({} as monaco.editor.IStandaloneEditorConstructionOptions);

watch(environment, () => {
    if (environment.value.type != undefined && environment.value.type != null) {
        options.value.language = environment.value.type;
    }
});

const run = () => {
    console.log(options.value.value);
}
</script>

<template>
    <div class="container">
        <Header class="header" @run="run"
            v-model:name="environment.name"
        />
        <MonacoEditor v-model="options" class="editor"></MonacoEditor>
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
}
</style>