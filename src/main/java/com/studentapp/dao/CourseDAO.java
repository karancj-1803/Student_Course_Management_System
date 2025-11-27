package com.studentapp.dao;

import com.studentapp.model.*;
import java.util.*;

public interface CourseDAO {

    boolean addCourse(Course course);
    Course getCourse(int id);
    List<Course> getAllCourses();
    boolean updateCourse(Course course);
    boolean deleteCourse(int id);
}
