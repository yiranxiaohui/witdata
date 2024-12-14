import { useAuthStore } from "@/store/auth";
import { useMessageStore } from "@/store/message";

export const init = async () => {
    const authStore = useAuthStore();
    await authStore.init();
    const messageStore = useMessageStore();
    await messageStore.init();
}