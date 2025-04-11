import request from "@/utils/request";
import { Course, CourseDetailResponse } from "./type";

export const getCourseListByUserId = (userId: string) => {
    return request.get(`/classroom/course/list/${userId}`);
}

export function uploadCourseCover(formData: FormData) {
  return request.post("/classroom/course/cover/upload", formData, {
    headers: {
      "Content-Type": "multipart/form-data"
    }
  });
}

export const createCourse = (course: Course) => {
    return request.post("/classroom/course/create", course);
  };

  export const deleteCourse = (courseId: string) => {
    return request.delete(`/classroom/course/delete/${courseId}`);
  }

  export function getCourseDetail(courseId: string) {
    return request.get<CourseDetailResponse>(`/classroom/course/detail/${courseId}`);
  }

  