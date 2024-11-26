<script lang="ts" setup>
import { Register } from '@/api/auth/type';
import YHeader from '@/components/YHeader.vue';
import { ref } from 'vue';

const register = ref({
    user: {},
    captcha: {}
} as Register)

const onSubmit = () => {

}

</script>

<template>
    <div class="container">
        <YHeader></YHeader>
        <div class="body">
            <van-form @submit="onSubmit">
                <van-cell-group inset>
                    <van-field
                        v-model="register.user.username"
                        name="昵称"
                        label="昵称"
                        placeholder="昵称"
                        :rules="[{ required: true, message: '请填写昵称' }]"
                    />
                    <van-field
                        v-model="register.user.username"
                        name="用户名"
                        label="用户名"
                        placeholder="用户名"
                        :rules="[{ required: true, message: '请填写用户名' }]"
                    />
                    <van-field
                        v-model="register.user.password"
                        type="password"
                        name="密码"
                        label="密码"
                        placeholder="密码"
                        :rules="[{ required: true, message: '请填写密码' }]"
                    />
                    <van-field
                        v-model="register.user.phone"
                        name="手机号"
                        label="手机号"
                        placeholder="手机号"
                        :rules="[{ required: true, message: '请填写手机号' }]"
                    />
                    <van-field
                        v-model="register.captcha.captchaCode"
                        name="验证码"
                        label="验证码"
                        placeholder="验证码"
                        :rules="[{ required: true, message: '请填写验证码' }]"
                    >
                        <template #input>
                            <div class="captcha">
                                <van-field
                                    style="padding: 0%;"
                                    v-model="register.captcha.captchaCode"
                                    name="验证码"
                                    placeholder="验证码"
                                    :rules="[{ required: true, message: '请填写验证码' }]"
                                />
                                <van-image
                                    class="image"
                                    width="200"
                                    height="30"
                                    src="https://fastly.jsdelivr.net/npm/@vant/assets/cat.jpeg"
                                />
                            </div>
                        </template>
                    </van-field>
                </van-cell-group>
                <div style="margin: 16px;">
                    <van-button round block type="primary" native-type="submit">
                    注册
                    </van-button>
                </div>
            </van-form>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.container {
    height: 100%;
    width: 100%;
    display: flex;
    flex-direction: column;
    .body {
        width: 100%;
        display: flex;
        justify-content: center;
        align-items: center;
        flex-grow: 1;
        .van-form {
            display: flex;
            flex-direction: column;
        }
    }
}
.captcha {
    display: flex;
    .image {
        display: flex;
    }
}
</style>