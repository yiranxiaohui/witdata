import { UserVO } from "@/api/user/type";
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
            userVO: ref({} as UserVO)
        }
    },
    getters: {
        getUserVO(state) {
            return state.userVO;
        }
    }
})