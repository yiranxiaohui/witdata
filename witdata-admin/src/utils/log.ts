import { createLog } from "@/api/log";
import type { Log } from "@/api/log/type";
import { getUserIp } from "@/api/user";
import { useUserStore } from "@/stores/user";

export const saveLog = async () => {
    const userStore = useUserStore();
    const userId = userStore.getId;
    const ip = await getUserIp();
    const log = {
        userId,
        ip,
        type: 'VisitAdmin',
        content: '访问系统'
    } as Log;
    createLog(log);
}