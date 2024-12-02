import { getUserInfo } from "@/api/user";
import { User } from "@/api/user/type";
import { defineStore } from "pinia";
import { computed, ref } from "vue";

export const useUserStore = defineStore('user', () => {
    const isLogin = ref(false)
    const user = ref({} as User);
    const getUser = computed(() => user.value)
    const getIsLogin = computed(() => isLogin.value)
    async function doGetUserInfo() {
        if (isLogin.value == false) {
            const res = await getUserInfo();
            user.value = res.data as User;
            isLogin.value = true
        }
        return user.value;
    }
    return {
        user,
        getUser, getIsLogin,
        doGetUserInfo
    }
})