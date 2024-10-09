import request from "@/utils/request"
import { Login } from "./type";

export const doLogin = (data: Login) => {
    return request.post("/auth/login", data);
}