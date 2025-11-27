package com.studentapp.service;

import java.util.List;

import com.studentapp.dao.EnrollmentDAO;
import com.studentapp.dao.EnrollmentDAOImplementation;
import com.studentapp.model.Enrollment;

public class EnrollmentServiceImplementation implements EnrollmentService{
    private final EnrollmentDAO dao = new EnrollmentDAOImplementation();
    
    //add enrollment
    public boolean addEnrollment(int studentId , int courseId){
        if(studentId <=0 || courseId <=0)return false;
        Enrollment en = new Enrollment(studentId , courseId);
        return dao.addEnrollment(en);
    }

    //get enrollment by studentid
    public List<Enrollment> getEnrollmentByStudent(int studentId){
        return dao.getEnrollmentByStudent(studentId);
    }

    //get enrollment by courseid\
    public List<Enrollment> getEnrollmentByCourse(int courseId){
        return dao.getEnrollmentByCourse(courseId);
    }

    //get all enrollments
    public List<Enrollment> getAllEnrollment(){
        return dao.getAllEnrollment();
    }

    //delete enrollment
    public boolean deleteEnrollment(int id){
        if(id <=0 )return false;
        return dao.deleteEnrollment(id);
    }
}
