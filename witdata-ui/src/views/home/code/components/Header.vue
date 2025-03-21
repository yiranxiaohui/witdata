<script setup lang="ts">
import Run from '@/components/icons/code/Run.vue';
import Save from '@/components/icons/code/Save.vue';
import Set from '@/components/icons/code/Set.vue';
import Back from '@/components/icons/code/Back.vue';
import Ai from '@/components/icons/code/Ai.vue';
import { router } from '@/router';
import { onUnmounted, ref, Ref, watch } from 'vue';
import { CodeContent } from '@/api/code/type';
import { saveCodeContent } from '@/api/code';
const name = defineModel("name")
const codeContent = defineModel("codeContent") as Ref<CodeContent>;
const codeId = defineModel("codeId") as Ref<string>;
const termContent = defineModel("termContent") as Ref<string>
const timeout = ref({} as NodeJS.Timeout);
const emit = defineEmits(["run"])
const back = () => {
    router.back();
}
const run = () => {
    emit("run");
}
const save = () => {
    codeContent.value.codeId = codeId.value;
    saveCodeContent(codeContent.value);
}
const toSolve = () => {
    router.push({
        name: ""
    })
}

watch(() => codeContent.value.content, () => {
    if (timeout.value) clearTimeout(timeout.value);
    timeout.value = setTimeout(() => {
        save();
    }, 5000);
})

onUnmounted(() => {
    clearTimeout(timeout.value);
})
</script>

<template>
    <div class="content">
        <Back @click="back" style="margin-right: 3%;"></Back>
        <p>{{ name }}</p>
        <div class="right">
            <Run class="run" @click="run"></Run>
            <Save style="margin-left: 10px;" @click="save"></Save>
            <Set style="margin-left: 10px;"></Set>
            <Ai style="margin-left: 10px;margin-top: 1px;" v-model:termContent="termContent" @click="toSolve"></Ai>
        </div>
    </div>
</template>

<style lang="scss" scoped>
p {
    width: 50%;
    color: white;
}

.content {
    display: flex;
    align-items: center;
    width: 94%;
    padding-left: 3%;
    padding-right: 3%;

    .right {
        width: calc(50%);
        display: flex;
        justify-content: right;
    }
}
</style>