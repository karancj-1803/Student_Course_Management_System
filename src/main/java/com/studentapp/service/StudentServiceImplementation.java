package com.studentapp.service;

import java.util.List;

import com.studentapp.dao.StudentDAO;
import com.studentapp.dao.StudentDAOImplementation;
import com.studentapp.model.Student;

public class StudentServiceImplementation implements StudentService{
    private final StudentDAO dao = new StudentDAOImplementation();

    //add student
    public boolean addStudent(Student s){
        if(s == null) return false;
        if(s.getName() == null || s.getName().trim().isEmpty()){
            System.out.println("Name cannot be empty");
            return false;
        }
        if(s.getDepartment() == null || s.getDepartment().trim().isEmpty()){
            System.out.println("Department cannot be empty");
            return false;
        }
        if(s.getEmail() == null || s.getEmail().trim().isEmpty()){
            System.out.println("Email cannot be empty");
            return false;
        }
        if(!s.getEmail().endsWith("@gmail.com")){
            System.out.println("Invalid email address");
            return false;
        }

        return dao.addStudent(s);
    }

    //get student by id
    public Student getStudent(int id){
        return dao.getStudent(id);
    }

    //get all students 
    public List<Student> getAllStudents(){
        return dao.getAllStudents();
    }

    //update student
    public boolean updateStudent(Student s){
        if(s == null || s.getId() <= 0)return false;
        return dao.updateStudent(s);
    }

    //delete Student
    public boolean deleteStudent(int id){
        if(id <= 0)return false;
        return dao.deleteStudent(id);
    }

}
