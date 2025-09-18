/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog.assignment;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Registration {

public class LoginPage {
    public static void main(String[] args) {
        System.out.println("Stub LoginPage loaded.");
    }
}

    static String storedUsername = "user_1";
    static String storedPassword = "Password123!";

    public static void main(String[] args) {
        JFrame frame = new JFrame("Registration");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350, 300);
        frame.setLayout(new GridLayout(6, 2));

        // Input fields
        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JPasswordField confirmPasswordField = new JPasswordField();
        JTextField phoneField = new JTextField();

        JButton submitButton = new JButton("Submit");

        // Add components
        frame.add(new JLabel("Username:"));
        frame.add(usernameField);
        frame.add(new JLabel("Password:"));
        frame.add(passwordField);
        frame.add(new JLabel("Confirm Password:"));
        frame.add(confirmPasswordField);
        frame.add(new JLabel("Phone Number:"));
        frame.add(phoneField);
        frame.add(new JLabel()); // Empty cell
        frame.add(submitButton);

        // Button action
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText().trim();
                String password = new String(passwordField.getPassword());
                String confirmPassword = new String(confirmPasswordField.getPassword());
                String phone = phoneField.getText().trim();

                // Validation
                if (!checkCellPhoneNumber(phone)) {
                    showMessage(frame, "Phone number is not correctly formatted, must start with +country code and contain at least 10 digits in total.");
                    return;
                }
                if (!checkUserName(username)) {
                    showMessage(frame, "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than 5 characters");
                    return;
                }
                if (!checkPasswordComplexity(password)) {
                    showMessage(frame, "Password is not correctly formatted, please ensure that your password contains 8+ characters, include a capital letter, number, and a special character.");
                    return;
                }
                if (!password.equals(confirmPassword)) {
                    showMessage(frame, "Passwords do not match.");
                    return;
                }

                // Registration success
                showMessage(frame, "Registration successful!");

                // Store registered values (optional - in case Login uses them)
                storedUsername = username;
                storedPassword = password;

                // Close registration window
                frame.dispose();

                // Open the Login window
                LoginPage.main(null); // Assuming Login.java has a main method
            }
        });

        frame.setVisible(true);
    }

    // Show dialog messages
    public static void showMessage(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message);
    }

    // Username validation
    public static boolean checkUserName(String userName) {
        return userName.contains("_") && userName.length() <= 5;
    }

    // Password validation
    public static boolean checkPasswordComplexity(String password) {
        return password.length() >= 8 &&
               password.matches(".*[A-Z].*") &&
               password.matches(".*[0-9].*") &&
               password.matches(".*[@#$%^&*+=!].*");
    }

    // Improved phone number validation
    public static boolean checkCellPhoneNumber(String phone) {
        if (!phone.startsWith("+")) {
            return false;
        }

        // Remove all non-digit characters except '+'
        String digitsOnly = phone.substring(1).replaceAll("\\D", "");

        // Validate digit length
        return digitsOnly.length() >= 10;
    }

    // Login check method (not used in UI currently)
    public static boolean returnLoginStatus(String enteredUsername, String enteredPassword) {
        return storedUsername.equals(enteredUsername) && storedPassword.equals(enteredPassword);
    }
}


