<script setup lang="ts">
import { addOneRole } from '@/api/auth';
import type { Role } from '@/api/auth/type';
import { ElMessage } from 'element-plus';
import { ref } from 'vue';


const onShow = defineModel("onShow");

const formData = ref({} as Role);

const onSubmit = () => {
    addOneRole(formData.value).then((res) => {
        if (res.code === 5200) {
            onShow.value = false;
            ElMessage.success(res.msg);
        } else {
            ElMessage.error("错误码:"+res.code+"\n错误信息: "+res.msg);
        }
    });
    onShow.value = false;
}

</script>

<template>
    <div class="content">
        <el-dialog v-model="onShow" title="添加角色" width="500">
            <el-form :model="formData" label-width="auto" style="max-width: 600px">
                <el-form-item label="角色名">
                    <el-input v-model="formData.name" />
                </el-form-item>
                <el-form-item label="角色编码">
                    <el-input v-model="formData.code" />
                </el-form-item>
            </el-form>
            <div class="row">
                <el-button @click="onSubmit()" type="primary">提交</el-button>
                <el-button @click="onShow = false" type="primary">取消</el-button>
            </div>
        </el-dialog>
    </div>
</template>

<style lang="scss" scoped>
.content {
    background-color: white;
    padding: 1%;
    .header {
        padding: 1%;
    }
}
.row {
    display: flex;
    justify-content: center;
}
</style>