/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog.assignment;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginPage {

  


    public static void main(String[] args) {
        JFrame frame = new JFrame("Login Page");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350, 220);
        frame.setLayout(new GridLayout(5, 2));

        // Input fields
        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JTextField phoneField = new JTextField();

        JButton loginButton = new JButton("Login");

        // Add components
        frame.add(new JLabel("Username:"));
        frame.add(usernameField);
        frame.add(new JLabel("Password:"));
        frame.add(passwordField);
        frame.add(new JLabel("Cell Phone Number:"));
        frame.add(phoneField);
        frame.add(new JLabel()); // empty space
        frame.add(loginButton);

        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String enteredUsername = usernameField.getText().trim();
                String enteredPassword = new String(passwordField.getPassword());
                String enteredPhone = phoneField.getText().trim();

                // Phone number format validation
                if (!Registration.checkCellPhoneNumber(enteredPhone)) {
                    JOptionPane.showMessageDialog(frame,
                            "Phone number is not correctly formatted.\nIt must start with '+' and contain at least 10 digits in total.");
                    return;
                }

                // Username & password validation
                if (Registration.returnLoginStatus(enteredUsername, enteredPassword)) {
                    JOptionPane.showMessageDialog(frame,
                            "Welcome user, it is great to see you again");
                } else {
                    JOptionPane.showMessageDialog(frame,
                            "Login failed. Username or password is incorrect. Try again.");
                }
            }
        });

        frame.setVisible(true);
    }

        private static boolean checkCellPhoneNumber(String enteredPhone) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private static boolean returnLoginStatus(String enteredUsername, String enteredPassword) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }
