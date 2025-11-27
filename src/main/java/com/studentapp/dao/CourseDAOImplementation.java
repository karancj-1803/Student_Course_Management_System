package com.studentapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.studentapp.model.Course;
import com.studentapp.util.DBconnection;

public class CourseDAOImplementation implements CourseDAO {
    // add course
    public boolean addCourse(Course course) {
        String sql = "insert into courses (courseName , description) values(?,?)";
        try (Connection con = DBconnection.getConnection();
                PreparedStatement st = con.prepareStatement(sql)) {
            st.setString(1, course.getCourseName());
            st.setString(2, course.getDescription());
            return st.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Get course by id

    public Course getCourse(int id) {
        String sql = "select * from courses where id = ? ";
        Course course = null;
        try (Connection con = DBconnection.getConnection();
                PreparedStatement st = con.prepareStatement(sql)) {
            st.setInt(1, id);
            ResultSet rs = st.executeQuery();
            if (rs.next())
                course = new Course(rs.getInt("id"), rs.getString("courseName"), rs.getString("description"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return course;
    }

    // get all course

    public List<Course> getAllCourses() {
        String sql = "select * from courses";
        List<Course> list = new ArrayList<>();

        try (Connection con = DBconnection.getConnection();
                PreparedStatement st = con.prepareStatement(sql);
                ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                list.add(new Course(rs.getInt("id"), rs.getString("courseName"), rs.getString("description")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // update course

    public boolean updateCourse(Course course) {
        String sql = "update courses set courseName = ? , description = ? where id = ?";

        try (Connection con = DBconnection.getConnection();
                PreparedStatement st = con.prepareStatement(sql)) {
            st.setString(1, course.getCourseName());
            st.setString(2, course.getDescription());
            st.setInt(3, course.getId());
            return st.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // delete course

    public boolean deleteCourse(int id) {
        String sql = "delete from courses where id = ?";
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
