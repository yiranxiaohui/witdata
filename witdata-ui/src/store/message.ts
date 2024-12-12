import { invoke } from "@tauri-apps/api/core";
import { defineStore } from "pinia";
import { useUserStore } from "./user";

export const useMessageStore = defineStore('message', () => {

    const init = async () => {
        const userStore = useUserStore();
        const userId = userStore.getId;
        console.log("start_mqtt---->");
        await invoke('start_mqtt', {userId: userId});
    }

    return {
        init
    }
})