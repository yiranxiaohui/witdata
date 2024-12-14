import { defineStore } from "pinia";
import { useUserStore } from "./user";

export const useMessageStore = defineStore('message', () => {

    const init = async () => {
        const userStore = useUserStore();
        const userId = userStore.getId;
    }

    return {
        init
    }
})