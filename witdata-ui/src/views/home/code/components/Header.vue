<script setup lang="ts">
import Run from '@/components/icons/code/Run.vue';
import Save from '@/components/icons/code/Save.vue';
import Set from '@/components/icons/code/Set.vue';
import Back from '@/components/icons/code/Back.vue';
import { router } from '@/router';
const name = defineModel("name")
const emit = defineEmits(["run"])
const back = () => {
    router.back();
}
const run = () => {
    emit("run");
}
</script>

<template>
    <div class="content">
        <Back @click="back" style="margin-right: 3%;"></Back>
        <p>{{ name }}</p>
        <div class="right">
            <Run class="run" @click="run"></Run>
            <Save style="margin-left: 10px;"></Save>
            <Set style="margin-left: 10px;"></Set>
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