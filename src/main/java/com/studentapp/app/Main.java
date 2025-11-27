package com.studentapp.app;

import java.util.*;
import com.studentapp.model.*;
import com.studentapp.service.*;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    private static final StudentService studentService = new StudentServiceImplementation();
    private static final CourseService courseService = new CourseServiceImplementation();
    private static final EnrollmentService enrollmentService = new EnrollmentServiceImplementation();

    public static void main(String[] args) {
        while (true) {
            printMainMenu();
            int choice = readInt("Choose: ");

            switch (choice) {
                case 1 -> studentMenu();
                case 2 -> courseMenu();
                case 3 -> enrollmentMenu();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid option");
            }
        }
    }

    // main menu

    public static void printMainMenu() {
        System.out.println("\n====== Student Course Management System ======");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("0. Exit");
    }
    // student menu

    public static void studentMenu() {
        while (true) {
            System.out.println("\n ====== Student Menu ======");
            System.out.println("1. Add Student");
            System.out.println("2. View Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("0. Exit");

            int choice = readInt("Choose: ");

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> listStudents();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid option");
            }
        }
    }
    // course menu

    public static void courseMenu() {
        while (true) {
            System.out.println("\n ====== Course Menu ======");
            System.out.println("1. Add Course");
            System.out.println("2. View Course");
            System.out.println("3. Update Course");
            System.out.println("4. Delete Course");
            System.out.println("0. Exit");

            int choice = readInt("Choose: ");

            switch (choice) {
                case 1 -> addCourse();
                case 2 -> listCourses();
                case 3 -> updateCourse();
                case 4 -> deleteCourse();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid option");
            }
        }
    }

    // ENrollment menu
    private static void enrollmentMenu() {
        while (true) {
            System.out.println("\n====== Enrollment Menu ======");
            System.out.println("1. Enroll Student");
            System.out.println("2. List Enrollment");
            System.out.println("3. Delete Enrollment");
            System.out.println("0. Exit");

            int choice = readInt("Choose: ");

            switch (choice) {
                case 1 -> enrollStudent();
                case 2 -> listEnrollments();
                case 3 -> deleteEnrollment();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    // Student Functions
    private static void addStudent() {
        sc.nextLine();
        String name = readLine("Enter the name: ");
        String department = readLine("Enter the department: ");
        String email = readLine("Enter the email id: ");

        Student s = new Student(name, department, email);
        boolean ok = studentService.addStudent(s);
        System.out.println(ok ? "Student added successfully " : "Failed to add student");
    }

    private static void listStudents() {
        List<Student> list = studentService.getAllStudents();
        if (list.isEmpty()) {
            System.out.println("No Students found.");
            return;
        }
        System.out.println("+----+----------------------+--------------+------------------------------+");
        System.out.printf("| %-2s | %-20s | %-12s | %-28s |\n", "ID", "Name", "Department", "Email");
        System.out.println("+----+----------------------+--------------+------------------------------+");
        for (Student s : list) {
            System.out.printf("| %-2d | %-20s | %-12s | %-28s |\n", s.getId(), s.getName(), s.getDepartment(),
                    s.getEmail());
        }
        System.out.println("+----+----------------------+--------------+------------------------------+");
    }

    private static void updateStudent() {
        int id = readInt("Enter Student id to be updated: ");
        Student s = studentService.getStudent(id);
        if (s == null) {
            System.out.println("Student not found");
            return;
        }
        sc.nextLine();
        String name = readLine("New Name for ( " + s.getName() + " ): ");
        String dept = readLine("New Department for ( " + s.getDepartment() + " ): ");
        String email = readLine("New Email for ( " + s.getEmail() + " ): ");

        if (!name.isEmpty())
            s.setName(name);
        if (!dept.isEmpty())
            s.setDepartment(dept);
        if (!email.isEmpty())
            s.setEmail(email);

        boolean ok = studentService.updateStudent(s);
        System.out.println(ok ? "Updated successfully" : "Update failed");
    }

    private static void deleteStudent() {
        int id = readInt("Enter ID to be deleted: ");
        boolean ok = studentService.deleteStudent(id);
        System.out.println(ok ? "Deleted Successfully" : "Deletion failed");
    }

    // Course Function

    private static void addCourse() {
        sc.nextLine();
        String name = readLine("Enter the Course name: ");
        String des = readLine("Enter the Course Description: ");

        Course course = new Course(name, des);
        boolean ok = courseService.addCourse(course);
        System.out.println(ok ? "Course Added Successfully" : "Failed to add course");
    }

    private static void listCourses() {
        List<Course> list = courseService.getAllCourses();

        if (list.isEmpty()) {
            System.out.println("No Courses found.");
            return;
        }

        System.out.println("+----+----------------------+----------------------------------------------+");
        System.out.printf("| %-2s | %-20s | %-44s |\n", "ID", "Course Name", "Description");
        System.out.println("+----+----------------------+----------------------------------------------+");

        for (Course c : list) {
            System.out.printf("| %-2d | %-20s | %-44s |\n",
                    c.getId(),
                    c.getCourseName(),
                    c.getDescription());
        }

        System.out.println("+----+----------------------+----------------------------------------------+");
    }

    private static void updateCourse() {
        int id = readInt("Enter the ID of course to update: ");
        Course c = courseService.getCourse(id);
        if (c == null) {
            System.out.println("Course not found");
            return;
        }
        sc.nextLine();
        String name = readLine("Enter new Course name for ( " + c.getCourseName() + " ): ");
        String des = readLine("Enter new Description for ( " + c.getDescription() + " ): ");

        if (!name.isEmpty())
            c.setCourseName(name);
        if (!des.isEmpty())
            c.setDescription(des);

        boolean ok = courseService.updateCourse(c);
        System.out.println(ok ? "Updated successfully" : "Updation Failed");
    }

    private static void deleteCourse() {
        int id = readInt("Enter the course id to be deleted: ");
        boolean ok = courseService.deleteCourse(id);
        System.out.println(ok ? "Deleted Successfully" : "Deletion Failed");
    }

    // Enrollment function

    private static void enrollStudent() {
        int studentId = readInt("Enter the Student Id: ");
        int courseId = readInt("Enter the Course Id: ");
        boolean ok = enrollmentService.addEnrollment(studentId, courseId);
        System.out.println(ok ? "Student Enrolled Successfully " : "Enrollment failed");
    }

    private static void listEnrollments() {
        List<Enrollment> list = enrollmentService.getAllEnrollment();

        if (list.isEmpty()) {
            System.out.println("Enrollments no found");
            return;
        }

        System.out.println("\n ID | Student ID | Course ID");
        for (Enrollment en : list) {
            System.out.printf("%d | %d | %d\n", en.getId(), en.getStudentId(), en.getCourseId());
        }
    }

    private static void deleteEnrollment() {
        int id = readInt("Enter the Enrollment ID to be deleted: ");
        boolean ok = enrollmentService.deleteEnrollment(id);
        System.out.println(ok ? "Enrollment deleted successfully" : "Deletion failed");
    }

    private static int readInt(String msg) {
        System.out.print(msg);
        while (!sc.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            sc.next();
        }
        return sc.nextInt();
    }

    private static String readLine(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }
}
