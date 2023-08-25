package com.github.kuriko1103.service.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CourseDTO {
    private String courseName;
    private String courseContent;
    private String courseLocation;
    private Long teacherId;
}

