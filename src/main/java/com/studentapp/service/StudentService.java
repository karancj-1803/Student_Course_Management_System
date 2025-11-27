package com.studentapp.service;

import java.util.*;
import com.studentapp.model.Student;

public interface StudentService {
    boolean addStudent(Student s);
    Student getStudent(int id);
    List<Student> getAllStudents();
    boolean updateStudent(Student s);
    boolean deleteStudent(int id);
}
