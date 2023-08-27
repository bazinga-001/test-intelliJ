package com.github.kuriko1103.service.mapper;

import com.github.kuriko1103.domain.Course;
import com.github.kuriko1103.service.dto.CourseDTO;
import org.springframework.stereotype.Service;

/*
    Convert entity class Course to CourseDTO
 */
@Service
public class CourseMapper {
    public CourseDTO courseToCourseDTO(Course course) {
        return CourseDTO.builder()
                .courseContent(course.getCourseContent())
                .courseLocation(course.getCourseLocation())
                .courseName(course.getCourseName())
                .teacherId(course.getTeacherId())
                .build();

    }
}
