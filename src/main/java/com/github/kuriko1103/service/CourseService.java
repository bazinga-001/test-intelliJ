package com.github.kuriko1103.service;

import com.github.kuriko1103.domain.Course;
import com.github.kuriko1103.domain.User;
import com.github.kuriko1103.domain.UserCourse;
import com.github.kuriko1103.repository.CourseRepository;
import com.github.kuriko1103.repository.UserCourseRepository;
import com.github.kuriko1103.repository.UserRepository;
import com.github.kuriko1103.service.dto.CourseDTO;
import com.github.kuriko1103.service.mapper.CourseMapper;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class CourseService {
    private CourseRepository courseRepository;
    private CourseMapper courseMapper;
    private UserRepository userRepository;
    private UserCourseRepository userCourseRepository;

    public List<CourseDTO> getAllCourses() {
        // placeholder
        List<Course> courses = courseRepository.findAll(); // select * from course

//        List<CourseDTO> res = new ArrayList<>();
//        for(Course course: courses) {
//            res.add(courseMapper.courseToCourseDTO(course));
//        }

        // Java 8 feature: stream
        return courses.stream().map(course -> courseMapper.courseToCourseDTO(course)).collect(Collectors.toList());
    }

    public void enrollCourse(String userName, String courseName) {
        UserCourse userCourse = getUserCourse(userName, courseName);
        // select user_name, course_name from UserCourse where user = {user} and course = {course} limit 1;
        Optional<UserCourse> optionalUserCourse = userCourseRepository.findOneByUserAndCourse(userCourse.getUser(), userCourse.getCourse());
        // 1. null(enroll) 2. non-null(error)
        optionalUserCourse.ifPresent(existingUserCourse -> {
            throw new IllegalArgumentException("UserCourse already exists: " + existingUserCourse.toString());
        });
        userCourseRepository.save(userCourse);
    }

    public List<CourseDTO> getStudentCourses(String userName) {
        // 1. get user: check user exists based on userName -> getUser
        // null pointer: User user(NULL)
        Optional<User> optionalUser =  userRepository.findOneByLogin(userName); // select * from jhi_user where login={userName} limit 1;
        User user = optionalUser.orElseThrow(() -> new UsernameNotFoundException("No such user:" + userName));

        // select course from UserCourse where user = {user}
        List<UserCourse> allByUser = userCourseRepository.findAllByUser(user); // (1,1),{1,2} -> 1,2,
        return allByUser
                .stream()
                .map(userCourse -> userCourse.getCourse())
                .map(course -> courseMapper.courseToCourseDTO(course))
                .collect(Collectors.toList());
    }

    public void dropCourse(String userName, String courseName) {
        UserCourse userCourse = getUserCourse(userName, courseName);
        userCourseRepository.deleteByUserAndCourse(userCourse.getUser(), userCourse.getCourse());
    }

    private UserCourse getUserCourse(String userName, String courseName) {
        // 1. get user: check user exists based on userName -> getUser
        // null pointer: User user(NULL)
        Optional<User> optionalUser =  userRepository.findOneByLogin(userName); // select * from jhi_user where login={userName} limit 1;
        User user = optionalUser.orElseThrow(() -> new UsernameNotFoundException("No such user:" + userName));

        // 2. get course: check course exists based on the courseName
        Optional<Course> optionalCourse = courseRepository.findOneByCourseName(courseName); // select * from course where course_name limit 1;
        Course course = optionalCourse.orElseThrow(() -> new IllegalArgumentException("Nod such course: " + courseName));
        // 3. concert to result
        return new UserCourse(user, course);
    }
}
