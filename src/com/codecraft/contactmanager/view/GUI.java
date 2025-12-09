package com.codecraft.contactmanager.view;

import javax.swing.JOptionPane;

public class GUI {

    // Method for text input (Names, Emails)
    public static String acceptString(String message) {
        return JOptionPane.showInputDialog(message);
    }

    // Method for number input (Menu choices, IDs)
    public static int acceptNumber(String options) {
        String s = JOptionPane.showInputDialog(options);
        if (s == null) return -1; // Cancel handling
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            display("Invalid input. Please enter a number.");
            return acceptNumber(options);
        }
    }

    public static void display(String message) {
        JOptionPane.showMessageDialog(null, message);
    }
}