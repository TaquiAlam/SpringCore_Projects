package com.nit.donations;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class donators {
    // Database URL, username and password
    static final String DB_URL = "jdbc:mysql://localhost:3306/donations";
    static final String USER = "root";  // Replace with your DB username
    static final String PASS = "Taqui@13";  // Replace with your DB password

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Step 1: Load JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Connect to the database
            Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);

            // Step 3: Get donation details from user
            System.out.print("Enter donor name: ");
            String name = scanner.nextLine();

            System.out.print("Enter email: ");
            String email = scanner.nextLine();

            System.out.print("Enter donation amount: ");
            double amount = scanner.nextDouble();

            // Step 4: Prepare SQL statement with RETURN_GENERATED_KEYS
            String sql = "INSERT INTO donators (donor_name, email, amount) VALUES (?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setDouble(3, amount);

            // Step 5: Execute update
            int rowsInserted = pstmt.executeUpdate();

            if (rowsInserted > 0) {
                // Retrieve the generated transaction ID (primary key)
                ResultSet generatedKeys = pstmt.getGeneratedKeys();
                int transactionId = 0;
                if (generatedKeys.next()) {
                    transactionId = generatedKeys.getInt(1);
                }

                // Get current timestamp
                String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

                // Display the receipt
                System.out.println("\n=== Donation Receipt ===");
                System.out.println("Transaction ID : " + transactionId);
                System.out.println("Donor Name     : " + name);
                System.out.println("Email          : " + email);
                System.out.println("Amount         : ₹" + amount);
                System.out.println("Date & Time    : " + timestamp);
                System.out.println("=========================");
                System.out.println("Thank you for your generous donation!");
            } else {
                System.out.println("Failed to record donation.");
            }

            // Step 6: Close resources
            pstmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}
