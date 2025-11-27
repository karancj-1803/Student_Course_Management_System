package com.studentapp.service;

import java.util.List;

import com.studentapp.dao.CourseDAO;
import com.studentapp.dao.CourseDAOImplementation;
import com.studentapp.model.Course;

public class CourseServiceImplementation implements CourseService {
    private final CourseDAO dao = new CourseDAOImplementation();

    // add course
    public boolean addCourse(Course c){
        if(c == null)return false;
        if(c.getCourseName() == null || c.getCourseName().trim().isEmpty()){
            System.out.println("Course name cannot be empty");
            return false;
        }
        return dao.addCourse(c);
    }

    //getCourse
    public Course getCourse(int id){
        return dao.getCourse(id);
    }

    //get all course
    public List<Course> getAllCourses(){
        return dao.getAllCourses();
    }

    // update course
    public boolean updateCourse(Course c){
        if(c == null || c.getId() <= 0)return false;
        return dao.updateCourse(c);
    }

    //delete course
    public boolean deleteCourse(int id){
        if(id <= 0){
            System.out.println("Invalid id");
            return false;
        }
        return dao.deleteCourse(id);
    }
}
