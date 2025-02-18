<script setup lang="ts">
import { defineComponent, onBeforeMount, onBeforeUnmount, onMounted, onWatcherCleanup, Ref, ref, watch } from 'vue'
import * as monaco from 'monaco-editor'

// const editor = defineModel("editor") as Ref<monaco.editor.IStandaloneCodeEditor>;
const codeEditBox = ref<HTMLElement | null>(null);
// const content = defineModel("content") as Ref<string>;
const content = defineModel("content") as Ref<string>;
const options = ref({} as monaco.editor.IStandaloneEditorConstructionOptions);
let editor = {} as monaco.editor.IStandaloneCodeEditor;

onMounted(() => {
    init();
})

const init = () => {
    monaco.languages.typescript.javascriptDefaults.setDiagnosticsOptions({
        noSemanticValidation: true,
        noSyntaxValidation: false
    })
    monaco.languages.typescript.javascriptDefaults.setCompilerOptions({
        target: monaco.languages.typescript.ScriptTarget.ES2020,
        allowNonTsExtensions: true
    })
    options.value.value = content.value;
    options.value.wordWrap = 'on';
    options.value.theme = 'vs-dark';
    options.value.automaticLayout = true;
    options.value.suggest = {
        snippetsPreventQuickSuggestions: false,
        showWords: true,
        showKeywords: true
    }
    if (codeEditBox.value != null) {
        editor = monaco.editor.create(codeEditBox.value, options.value)
    }
    editor.onDidChangeModelContent(() => {
        const now = editor.getValue();
        content.value = now;
    })
}
</script>

<template>
    <div ref="codeEditBox" class="codeEditBox"></div>
</template>

<style lang="scss" scoped>
</style>