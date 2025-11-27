package com.studentapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.studentapp.model.Enrollment;
import com.studentapp.util.DBconnection;

public class EnrollmentDAOImplementation implements EnrollmentDAO{

    // Already enrollment

    public boolean isAlreadyEnrolled(int studentId, int courseId) {
        String sql = "select * from enrollments where student_id = ? and course_id =?";
        try (Connection con = DBconnection.getConnection();
                PreparedStatement st = con.prepareStatement(sql)) {
            st.setInt(1, studentId);
            st.setInt(2, courseId);
            ResultSet rs = st.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Add element

    public boolean addEnrollment(Enrollment enrollment) {
        if (isAlreadyEnrolled(enrollment.getStudentId(), enrollment.getCourseId()))
            return false;
        String sql = "insert into enrollments(student_id , course_id) values (? ,?)";

        try (Connection con = DBconnection.getConnection();
                PreparedStatement st = con.prepareStatement(sql)) {
            st.setInt(1, enrollment.getStudentId());
            st.setInt(2, enrollment.getCourseId());
            return st.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Get enrollment by student
    public List<Enrollment> getEnrollmentByStudent(int studentId) {
        List<Enrollment> list = new ArrayList<>();
        String sql = "select * from enrollments where student_id = ?";
        try (Connection con = DBconnection.getConnection();
                PreparedStatement st = con.prepareStatement(sql)) {
            st.setInt(1, studentId);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                list.add(new Enrollment(rs.getInt("id"), rs.getInt("student_id"), rs.getInt("course_id")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Get enrollment by courses
    public List<Enrollment> getEnrollmentByCourse(int courseId) {
        String sql = "select * from enrollments where course_id = ?";
        List<Enrollment> list = new ArrayList<>();
        try (Connection con = DBconnection.getConnection();
                PreparedStatement st = con.prepareStatement(sql)) {
            st.setInt(1, courseId);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                list.add(new Enrollment(rs.getInt("id"), rs.getInt("student_id"), rs.getInt("course_id")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Get all enrollment

    public List<Enrollment> getAllEnrollment() {
        List<Enrollment> list = new ArrayList<>();
        String sql = "select * from enrollments";

        try (Connection con = DBconnection.getConnection();
                PreparedStatement st = con.prepareStatement(sql);
                ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                list.add(new Enrollment(rs.getInt("id"), rs.getInt("student_id"), rs.getInt("course_id")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // delete enrollment

    public boolean deleteEnrollment(int id) {
        String sql = "delete from enrollments where id = ?";

        try (Connection con = DBconnection.getConnection();
                PreparedStatement st = con.prepareStatement(sql)) {
            st.setInt(1, id);
            return st.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

}
