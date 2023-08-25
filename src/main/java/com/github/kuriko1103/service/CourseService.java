package com.github.kuriko1103.service;

import com.github.kuriko1103.service.dto.CourseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    public List<CourseDTO> getAllCourses() {
        // placeholder
        return null;
    }

    public void enrollCourse(String userName, String courseName) {

    }

    public List<CourseDTO> getStudentCourses(String username) {
        return null;
    }

    public void dropCourse(String userName, String courseName) {
    }
}
