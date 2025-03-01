import { useAuthStore } from "@/stores/auth";
import { useMessageStore } from "@/stores/message";

export const init = async () => {
    const authStore = useAuthStore();
    await authStore.init();
    const messageStore = useMessageStore();
    await messageStore.init();
}