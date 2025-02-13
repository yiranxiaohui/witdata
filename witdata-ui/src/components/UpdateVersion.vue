<script setup lang="ts">
import { getLatestVersion } from '@/api/system/version';
import { Version } from '@/api/system/version/type';
import { doCheckUpdate } from '@/utils/system';
import { onMounted, Ref, ref } from 'vue';

const isMounted = defineModel() as Ref<boolean>;
const show = ref(false);
const version = ref({} as Version);
const check = () => {
    doCheckUpdate().then((res) => {
        if (res) {
            getLatestVersion().then((res) => {
                console.log(res);
                version.value = res.data;
                show.value = true;
            })
        } else {
        }
    })
}
onMounted(() => {
    check();
})
const close = () => {
    show.value = false;
    isMounted.value = false;
}
const doUpdate = () => {

}
</script>

<template>
    <div>
        <van-dialog v-model:show="show" title="更新内容" 
            @cancel=""
            :show-confirm-button="true"
            :show-cancel-button="true"
        >
            <div class="content">
                <p>{{ version.content }}</p>
            </div>
            <template #footer>
                <div class="row">
                    <div class="half">
                        <van-button style="width: 100%;" @click="close">取消</van-button>
                    </div>
                    <div class="half">
                        <van-button style="width: 100%;" @click="doUpdate">确认</van-button>
                    </div>
                </div>
            </template>
        </van-dialog>
    </div>
</template>

<style lang="scss" scoped>
.row {
    display: flex;
    width: 100%;
    justify-content: space-between;
    .half {
        width: 50%;
        align-items: center;
    }
}
.content {
    display: flex;
    justify-content: center;
    margin: 3%;
    height: 200px;
}
</style>