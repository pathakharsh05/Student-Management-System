
package com.studentmanagement.dao;

import com.studentmanagement.model.Student;
import com.studentmanagement.connection.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class StudentDAO {

    // ADD STUDENT
    public void addStudent(Student student) {

        String sql = "INSERT INTO students (name, email, course, age) VALUES (?, ?, ?, ?)";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, student.getName());
            statement.setString(2, student.getEmail());
            statement.setString(3, student.getCourse());
            statement.setInt(4, student.getAge());

            System.out.println("Email being inserted: " + student.getEmail());

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Student added successfully!");
            }

        } catch (SQLException e) {

            if (e.getErrorCode() == 1062) {
                System.out.println("This email already exists! Please use another email.");
            } else {
                System.out.println("Error adding student!");
                e.printStackTrace();
            }
        }
    }

    // VIEW ALL STUDENTS
    public void viewAllStudents() {

        String sql = "SELECT * FROM students";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet result = statement.executeQuery()
        ) {

            System.out.println("\n===== STUDENT RECORDS =====");

            while (result.next()) {

                int id = result.getInt("id");
                String name = result.getString("name");
                String email = result.getString("email");
                String course = result.getString("course");
                int age = result.getInt("age");

                System.out.println("---------------------------");
                System.out.println("ID: " + id);
                System.out.println("Name: " + name);
                System.out.println("Email: " + email);
                System.out.println("Course: " + course);
                System.out.println("Age: " + age);
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving students!");
            e.printStackTrace();
        }
    }

    // SEARCH STUDENT BY ID
    public void searchStudentById(int studentId) {

        String sql = "SELECT * FROM students WHERE id = ?";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, studentId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    System.out.println("\n===== STUDENT FOUND =====");
                    System.out.println("ID: " + result.getInt("id"));
                    System.out.println("Name: " + result.getString("name"));
                    System.out.println("Email: " + result.getString("email"));
                    System.out.println("Course: " + result.getString("course"));
                    System.out.println("Age: " + result.getInt("age"));

                } else {
                    System.out.println("Student not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching student!");
            e.printStackTrace();
        }
    }

    // UPDATE STUDENT
    public void updateStudent(int id, String name,
                              String email, String course, int age) {

        String sql = "UPDATE students SET name = ?, email = ?, course = ?, age = ? WHERE id = ?";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, name);
            statement.setString(2, email);
            statement.setString(3, course);
            statement.setInt(4, age);
            statement.setInt(5, id);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("Student not found!");
            }

        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                System.out.println("This email already exists! Please use another email.");
            } else {
                System.out.println("Error updating student!");
                e.printStackTrace();
            }
        }
    }

    // DELETE STUDENT
    public void deleteStudent(int id) {

        String sql = "DELETE FROM students WHERE id = ?";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, id);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting student!");
            e.printStackTrace();
        }
    }
}
