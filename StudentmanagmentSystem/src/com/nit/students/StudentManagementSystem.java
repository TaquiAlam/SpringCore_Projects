package com.nit.students;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class StudentManagementSystem {
    // Database credentials
    static final String DB_URL = "jdbc:mysql://localhost:3306/studentdb";
    static final String USER = "root";
    static final String PASS = "Taqui@13";  // Replace with your actual MySQL password

    static Connection conn;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            // Load JDBC driver (optional for modern JDBC)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to DB
            conn = DriverManager.getConnection(DB_URL, USER, PASS);

            int choice;
            do {
                System.out.println("\n--- Student Management System ---");
                System.out.println("1. Add Student");
                System.out.println("2. View All Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Search Student");
                System.out.println("0. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        viewStudents();
                        break;
                    case 3:
                        updateStudent();
                        break;
                    case 4:
                        deleteStudent();
                        break;
                    case 5:
                        searchStudent();
                        break;
                    case 0:
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            } while (choice != 0);

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void addStudent() throws SQLException {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();  // consume newline
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Course: ");
        String course = sc.nextLine();
        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        String sql = "INSERT INTO students (roll_no, name, course, marks) VALUES (?, ?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, roll);
        stmt.setString(2, name);
        stmt.setString(3, course);
        stmt.setInt(4, marks);

        int rows = stmt.executeUpdate();
        if (rows > 0) {
            System.out.println("Student added successfully.");
        } else {
            System.out.println("Failed to add student.");
        }
    }

    static void viewStudents() throws SQLException {
        String sql = "SELECT * FROM students";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        System.out.println("\nRoll No | Name\t| Course\t| Marks");
        System.out.println("-------------------------------------------");

        while (rs.next()) {
            System.out.println(rs.getInt("roll_no") + "\t| " +
                    rs.getString("name") + "\t| " +
                    rs.getString("course") + "\t| " +
                    rs.getInt("marks"));
        }
    }

    static void updateStudent() throws SQLException {
        System.out.print("Enter Roll No to Update: ");
        int roll = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter New Name: ");
        String name = sc.nextLine();
        System.out.print("Enter New Course: ");
        String course = sc.nextLine();
        System.out.print("Enter New Marks: ");
        int marks = sc.nextInt();

        String sql = "UPDATE students SET name=?, course=?, marks=? WHERE roll_no=?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, name);
        stmt.setString(2, course);
        stmt.setInt(3, marks);
        stmt.setInt(4, roll);

        int rows = stmt.executeUpdate();
        if (rows > 0) {
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    static void deleteStudent() throws SQLException {
        System.out.print("Enter Roll No to Delete: ");
        int roll = sc.nextInt();

        String sql = "DELETE FROM students WHERE roll_no=?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, roll);

        int rows = stmt.executeUpdate();
        if (rows > 0) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    static void searchStudent() throws SQLException {
        System.out.print("Enter Roll No to Search: ");
        int roll = sc.nextInt();

        String sql = "SELECT * FROM students WHERE roll_no=?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, roll);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            System.out.println("\nStudent Found:");
            System.out.println("Roll No: " + rs.getInt("roll_no"));
            System.out.println("Name   : " + rs.getString("name"));
            System.out.println("Course : " + rs.getString("course"));
            System.out.println("Marks  : " + rs.getInt("marks"));
        } else {
            System.out.println("Student not found.");
        }
    }
}

