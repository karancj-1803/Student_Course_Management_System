package com.studentapp.service;

import java.util.*;
import com.studentapp.model.Course;

public interface CourseService {
    boolean addCourse(Course c);
    Course getCourse(int id);
    List<Course> getAllCourses();
    boolean updateCourse(Course c);
    boolean deleteCourse(int id);
}
