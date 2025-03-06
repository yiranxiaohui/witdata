import { useAuthStore } from "@/stores/auth";

export const init = async () => {
    const authStore = useAuthStore();
    await authStore.init();
}