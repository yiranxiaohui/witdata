import { useAuthStore } from "@/stores/auth";
import axios from "axios";
import { ElMessage } from "element-plus";

const instance = axios.create(getConfig())

instance.interceptors.request.use(
    (request) => {
        const useStore = useAuthStore();
        if (request.url !== undefined) {
            const url = request.url;
            if (!url.startsWith('/auth/login') &&
                !url.startsWith('/auth/register')) {
                request.headers.setAuthorization(useStore.getToken);
            }
        }
        return request; 
    },
    (error) => {
        console.log(error);
    }
)

instance.interceptors.response.use(
    (response) => {
        const { code, msg} = response.data as Result;
        if(code === 200) {
            ElMessage({
                type: 'success',
                message: msg,
            })
            return response.data;
        } else if (code == 2000) {
            return response.data;
        } else if (code == 4500) {
            const authStore = useAuthStore();
            authStore.goLogin();
        } else if (noDisplay.find((i) => i == code) === undefined) {
            return Promise.reject();
        } else {
            ElMessage.error(msg)
            return Promise.reject(new Error(msg || "Error"));
        }
    },
    (error) => {
        console.log(error);
        return Promise.reject(error);
    }
)

export function getConfig() {
    return {
        baseURL: import.meta.env.VITE_BASE_API,
        timeout: 35000,
        headers: {
            "Content-Type": "application/json;charset=utf-8",
            "Authorization": ""
        }
    };
}

export type Result = {
    code: number;
    msg: string;
    data: any;
};

const noDisplay = [
    6032
]

export default instance;