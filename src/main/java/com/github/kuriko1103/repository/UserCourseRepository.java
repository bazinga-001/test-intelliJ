package com.github.kuriko1103.repository;

import com.github.kuriko1103.domain.Course;
import com.github.kuriko1103.domain.User;
import com.github.kuriko1103.domain.UserCourse;
import com.github.kuriko1103.service.dto.CourseDTO;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserCourseRepository extends JpaRepository<UserCourse, Long> {
    Optional<UserCourse> findOneByUserAndCourse(User user, Course course);

    @Transactional
    void deleteByUserAndCourse(User user, Course course);

    List<UserCourse> findAllByUser(User user);
}
