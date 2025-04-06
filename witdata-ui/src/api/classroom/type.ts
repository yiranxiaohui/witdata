import { UserVo } from "../user/type";

export type Course = {
  id: string;
  name: string;
  description: string;
  coverImage: string;
  teacher: UserVo;
  studentCount: number;
  createTime: string;
  code?: string; // 课程邀请码
}