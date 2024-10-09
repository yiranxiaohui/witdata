import { doLogin } from "@/api/auth";
import { LoginResult } from "@/api/auth/type";
import { getUserVO } from "@/api/user";
import { router } from "@/router";
import { defineStore } from "pinia";
import { computed, ref } from "vue";
import { useUserStore } from "./user";
import { UserVO } from "@/api/user/type";

export const useAuthStore = defineStore('auth', () => {
    const tokenType = ref('');
    const accessToken = ref('');
    const refreshToken = ref('');
    const expires = ref('');
    const getToken = computed(() => tokenType.value +' '+ accessToken.value)
    function login(username : string, password : string) {
        doLogin({
            username, password,
            rememberMe: false,
            captcha: {
                captchaBase64: '',
                captchaKey: '',
                captchaCode: ''
            }
        }).then((res) => {
            const result = res.data as LoginResult;
            accessToken.value = result.accessToken;
            expires.value = result.expires;
            refreshToken.value = result.refreshToken;
            tokenType.value = result.tokenType;
            getUserVO().then((res) => {
                console.log(res);
                const useStore = useUserStore();
                useStore.userVO = res.data as UserVO;
            })
            router.push("/my");
        })
    }
    return {
        tokenType, accessToken, refreshToken, expires,
        getToken,
        login
    }
})