<script setup lang="ts">
import { defineComponent, onBeforeMount, onBeforeUnmount, onMounted, onWatcherCleanup, Ref, ref, watch } from 'vue'
import * as monaco from 'monaco-editor'

const options = defineModel() as Ref<monaco.editor.IStandaloneEditorConstructionOptions>;
const editor = ref({} as monaco.editor.IStandaloneCodeEditor);
const codeEditBox = ref();

onMounted(() => {
    init();
})

watch(options, () => {
    if(options.value.language && options.value.value) {
        const model = editor.value.getModel();
        if (model) {
            monaco.editor.setModelLanguage(model, options.value.language);
            editor.value.setValue(options.value.value);
        }
    }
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
    options.value.wordWrap = 'on';
    options.value.theme = 'vs-dark';
    options.value.automaticLayout = true;
    options.value.suggest = {
        snippetsPreventQuickSuggestions: false,
        showWords: true,
        showKeywords: true
    }
    editor.value = monaco.editor.create(codeEditBox.value, options.value)
}
</script>

<template>
    <div ref="codeEditBox" class="codeEditBox"></div>
</template>

<style lang="scss" scoped>
</style>