import { doLogin } from "@/api/auth";
import { LoginResult } from "@/api/auth/type";
import { getUserInfo } from "@/api/user";
import { router } from "@/router";
import { defineStore } from "pinia";
import { computed, ref } from "vue";

export const useAuthStore = defineStore('auth', () => {
    const prefix = ref('');
    const accessToken = ref('');
    const refreshToken = ref('');
    const expires = ref('');
    const token = ref('')
    const getToken = computed(() => `${prefix.value} ${token.value}`)
    // function getToken() {
    //     return `${tokenType.value} ${token.value}`;
    // }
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
            token.value = result.token.token;
            prefix.value = result.token.prefix;
            console.log(token.value);
            getUserInfo().then((res) => {
                console.log(res);
            })
            // accessToken.value = result.accessToken;
            // expires.value = result.expires;
            // refreshToken.value = result.refreshToken;
            // tokenType.value = result.tokenType;
            // getUser().then((res) => {
            //     console.log(res);
            //     const useStore = useUserStore();
            //     useStore.userVO = res.data as User;
            // })
            router.push("/my");
        })
    }
    return {
        prefix, accessToken, refreshToken, expires,
        getToken,
        login
    }
})