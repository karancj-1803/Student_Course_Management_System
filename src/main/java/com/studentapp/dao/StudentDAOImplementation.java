package com.studentapp.dao;

import java.sql.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.studentapp.model.Student;
import com.studentapp.util.DBconnection;

public class StudentDAOImplementation implements StudentDAO{
    // add student
    public boolean addStudent(Student student) {
        String sql = "insert into students(name , department , email) values(? , ? , ?)";
        try (Connection con = DBconnection.getConnection(); PreparedStatement st = con.prepareStatement(sql)) {
            st.setString(1, student.getName());
            st.setString(2, student.getDepartment());
            st.setString(3, student.getEmail());
            return st.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // get student using id
    public Student getStudent(int id) {
        String sql = "select * from students where id = ?";
        Student student = null;
        try (Connection con = DBconnection.getConnection(); PreparedStatement st = con.prepareStatement(sql)) {
            st.setInt(1, id);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                student = new Student(rs.getInt("id"), rs.getString("name"), rs.getString("department"),
                        rs.getString("email"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return student;
    }

    public List<Student> getAllStudents() {
        String sql = "select * from students";
        List<Student> list = new ArrayList<>();

        try (Connection con = DBconnection.getConnection();
                PreparedStatement st = con.prepareStatement(sql);
                ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                list.add(new Student(rs.getInt("id"), rs.getString("name"), rs.getString("department"),
                        rs.getString("email")));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // update student details

    public boolean updateStudent(Student student) {
        String sql = "update students set name = ? , department = ? , email = ? where id = ?";

        try (Connection con = DBconnection.getConnection();
                PreparedStatement st = con.prepareStatement(sql)) {
            st.setString(1, student.getName());
            st.setString(2, student.getDepartment());
            st.setString(3, student.getEmail());
            st.setInt(4, student.getId());
            return st.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // delete student

    public boolean deleteStudent(int id) {
        String sql = "delete from students where id = ?";

        try (Connection con = DBconnection.getConnection();
                PreparedStatement st = con.prepareStatement(sql)) {
                    st.setInt(1, id);
                    return st.executeUpdate() > 0;
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
