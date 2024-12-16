import { useAuthStore } from "@/store/auth";
import { useMessageStore } from "@/store/message";
import { getVersion } from "@tauri-apps/api/app";

export const init = async () => {
    const authStore = useAuthStore();
    await authStore.init();
    const messageStore = useMessageStore();
    await messageStore.init();
    const appVersion = await getVersion();
    console.log('appVersion = ', appVersion);
}