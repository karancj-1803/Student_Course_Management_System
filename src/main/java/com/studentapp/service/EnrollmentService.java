package com.studentapp.service;

import java.util.List;
import com.studentapp.model.Enrollment;

public interface EnrollmentService {
    boolean addEnrollment(int studentId , int courseId);
    List<Enrollment> getEnrollmentByStudent(int studentId);
    List<Enrollment> getEnrollmentByCourse(int courseId);
    List<Enrollment> getAllEnrollment();
    boolean deleteEnrollment(int id);
}
