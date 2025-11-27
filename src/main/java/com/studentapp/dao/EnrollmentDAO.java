package com.studentapp.dao;

import java.util.*;
import com.studentapp.model.*;

public interface EnrollmentDAO {
    boolean isAlreadyEnrolled(int studentId, int courseId);
    boolean addEnrollment(Enrollment enrollment);
    List<Enrollment> getEnrollmentByStudent(int studentId);
    List<Enrollment> getEnrollmentByCourse(int courseId) ;
    List<Enrollment> getAllEnrollment();
    boolean deleteEnrollment(int id);
}
