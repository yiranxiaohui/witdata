<script setup lang="ts">
import { defineComponent, onBeforeUnmount, onMounted, ref, watch } from 'vue'
import * as monaco from 'monaco-editor'

const editor = ref({} as monaco.editor.IStandaloneCodeEditor);
const codeEditBox = ref();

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
    editor.value = monaco.editor.create(codeEditBox.value, {
        value: '',
        wordWrap: 'on'
    })

}

</script>

<template>
    <div ref="codeEditBox" class="codeEditBox"></div>
</template>

<style lang="scss" scoped>
.codeEditBox {
    width: 100%;
    height: 100%;
}
</style>