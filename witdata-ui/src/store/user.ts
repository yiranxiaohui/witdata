import { getUserInfo } from "@/api/user";
import { User } from "@/api/user/type";
import { defineStore } from "pinia";
import { ref } from "vue";

// export const useUserStore = defineStore('user', () => {
//     const userVO = ref({} as UserVO);
//     const getUserVO = computed(() => userVO)
//     return {
//         userVO,
//         getUserVO
//     }
// })

export const useUserStore = defineStore('user', {
    state: () => {
        return {
            user: ref({} as User)
        }
    },
    getters: {
        async getUser(state) {
            return state.user;
        }
    }
})