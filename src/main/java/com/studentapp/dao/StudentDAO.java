package com.studentapp.dao;

import java.util.List;
import com.studentapp.model.Student;

public interface StudentDAO {
    boolean addStudent(Student student);
    Student getStudent(int id);
    List<Student> getAllStudents();
    boolean updateStudent(Student student);
    boolean deleteStudent(int id);
}
