package com.github.kuriko1103.web.rest;

import com.github.kuriko1103.security.SecurityUtils;
import com.github.kuriko1103.service.CourseService;
import com.github.kuriko1103.service.dto.CourseDTO;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class CourseController {
    private CourseService courseService;

    /**
     * 1. Requirement: 列出所有已有课程
     * 2. Http Method: GET
     * 3. URL: /allcourses
     * 4. HTTP status code: 200
     * 5. Request Body: None
     * 6. Response Body: List<CourseDTO>
     * 7. Request Header: JWT Token
     */
    @GetMapping(path = "/allcourses")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public List<CourseDTO> getAllCourses() {
        return this.courseService.getAllCourses();
    }

    /**
     * 1. Requirement: 实现学生选课功能
     * 2. Http Method: POST
     * 3. URL: /student/course/{courseName}
     * 4: HTTP status code: 201(creation succeeded）
     * 5. Request Body: path variable - {courseName}
     * 6. Response Body: None (void)
     * 7. Request Header: JWT Token
     */
    @PostMapping(path = "/student/course/{courseName}")
    @ResponseStatus(HttpStatus.CREATED)
    public void enrollCourse(@PathVariable String courseName) {
        // 1. 我需要拿到学生的userName（学生是谁？）
        String userName = getUserName();
        // 2. 直接把userName，和courseName一起传给Service让它创建relationship
        this.courseService.enrollCourse(userName, courseName);
    }

    /**
     * 1. Requirements: 列出学生已选课程
     * 2. Http Method: GET
     * 3. URL: /student/courses
     * 4. HTTP status code: 200
     * 5. Request body: None
     * 6. Response body: List<CourseDTO>
     * 7. Request Header: JWT Token
     */
    @GetMapping(path = "/student/courses")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public List<CourseDTO> getStudentCourses() {
        // 1. 拿到username
        String username = getUserName();
        // 2. 叫CourseService去找这个学生选的所有课程
        return this.courseService.getStudentCourses(username);
    }

    /**
     * 1. Requirement 提供学生drop课程功能
     * 2. Http Method: DETELE
     * 3. URL: /student/course/{courseName}
     * 4. HTTP status code: 200/204
     * 5. Request Body: courseName (pathVariable)
     * 6. Response Body: None (void)
     * 7. Request Header: JWT Token
     */
    @DeleteMapping(path = "/student/course/{courseName}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void dropCourse(@PathVariable String courseName) {
        // 1. 拿到username（是谁在删课）
        String userName = getUserName();

        // 2. 叫CourseService去删
        this.courseService.dropCourse(userName, courseName);
    }

    /**
     * Extract username from JWT token
     */
    private String getUserName() {
        return SecurityUtils
                .getCurrentUserLogin()
                .orElseThrow(() -> new UsernameNotFoundException("Username not found"));
    }
}
