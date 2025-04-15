<script setup lang="ts">
import { getInstanceList } from '@/api/docker';
import { Instance } from '@/api/docker/type';
import { Numeric } from 'vant/lib/utils';
import { onMounted, ref, Ref } from 'vue';

const show = ref(false);
const instance = defineModel() as Ref<Instance>;
const instanceList = ref([] as Instance[]);
const pickerValue = ref<Numeric[]>([]);
const columns = ref([] as {
    text: string, value: string
}[]);
const loading = ref(true);

onMounted(async () => {
    try {
        const res = await getInstanceList();
        instanceList.value = res.data;
        
        instanceList.value.forEach((item, index) => {
            columns.value.push({
                text: `${item.name} (${item.id.substring(0, 8)})`, 
                value: index.toString()
            });
        });
    } catch (error) {
        console.error('加载实例列表失败:', error);
    } finally {
        loading.value = false;
    }
})

const onConfirm = (data : { selectedValues: number, selectedOptions: string}) => {
    show.value = false;
    instance.value = instanceList.value[data.selectedValues];
}
</script>

<template>
    <div>
        <van-field
            v-model="instance.name"
            is-link
            readonly
            label="运行实例"
            placeholder="请选择运行实例"
            @click="show = true"
            :rules="[{ required: true, message: '请选择运行实例' }]"
            :loading="loading"
        />
        <van-popup v-model:show="show" destroy-on-close round position="bottom">
            <div class="picker-header">
                <div class="picker-title">选择运行实例</div>
            </div>
            <van-picker
                :model-value="pickerValue"
                :columns="columns"
                @cancel="show = false"
                @confirm="onConfirm"
                title="选择运行实例"
                :loading="loading"
            />
        </van-popup>
    </div>
</template>

<style lang="scss" scoped>
.picker-header {
    padding: 16px;
    text-align: center;
    border-bottom: 1px solid #f2f3f5;
    
    .picker-title {
        font-size: 16px;
        font-weight: 500;
        color: #323233;
    }
}
</style>