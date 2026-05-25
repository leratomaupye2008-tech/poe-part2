/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poepart_2_prog;

/**
 * User class handles registration and login functionality
 * 
 * @author Lerato Maupye
 */
public class User {
    
    // User attributes
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String cellPhoneNumber;
    
    // For login verification
    private String enteredUsername;
    private String enteredPassword;
    
    /**
     * Default constructor
     */
    public User() {
        // Initialize empty user
    }
    
    /**
     * Parameterized constructor
     */
    public User(String firstName, String lastName, String username, String password, String cellPhoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
    }
    
    // ==================== GETTERS AND SETTERS ====================
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getCellPhoneNumber() {
        return cellPhoneNumber;
    }
    
    public void setCellPhoneNumber(String cellPhoneNumber) {
        this.cellPhoneNumber = cellPhoneNumber;
    }
    
    public String getEnteredUsername() {
        return enteredUsername;
    }
    
    public void setEnteredUsername(String enteredUsername) {
        this.enteredUsername = enteredUsername;
    }
    
    public String getEnteredPassword() {
        return enteredPassword;
    }
    
    public void setEnteredPassword(String enteredPassword) {
        this.enteredPassword = enteredPassword;
    }
    
    // ==================== VALIDATION METHODS ====================
    
    /**
     * Check if username contains an underscore and is no more than 5 characters long
     * @return true if valid, false otherwise
     */
    public boolean checkUsername() {
        if (username == null) {
            return false;
        }
        return username.contains("_") && username.length() <= 5;
    }
    
    /**
     * Check if password meets complexity requirements:
     * - At least 8 characters long
     * - Contains a capital letter
     * - Contains a number
     * - Contains a special character
     * @return true if valid, false otherwise
     */
    public boolean checkPasswordComplexity() {
        if (password == null || password.length() < 8) {
            return false;
        }
        
        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;
        
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            
            // Check for capital letter (A-Z)
            if (c >= 'A' && c <= 'Z') {
                hasCapital = true;
            }
            
            // Check for number (0-9)
            if (c >= '0' && c <= '9') {
                hasNumber = true;
            }
            
            // Check for special character
            if (!Character.isLetterOrDigit(c)) {
                hasSpecial = true;
            }
        }
        
        return hasCapital && hasNumber && hasSpecial;
    }
    
    /**
     * Check if South African cell phone number is correctly formatted
     * Format: +27 followed by 9 digits (e.g., +27838968976)
     * @return true if valid, false otherwise
     */
    public boolean checkCellPhoneNumber() {
        if (cellPhoneNumber == null) {
            return false;
        }
        
        // Check if starts with +27 and has total length of 12 characters (+27 + 9 digits = 12)
        if (!cellPhoneNumber.startsWith("+27")) {
            return false;
        }
        
        if (cellPhoneNumber.length() != 12) {
            return false;
        }
        
        // Check that remaining characters after +27 are all digits
        for (int i = 3; i < cellPhoneNumber.length(); i++) {
            if (!Character.isDigit(cellPhoneNumber.charAt(i))) {
                return false;
            }
        }
        
        return true;
    }
    
    /**
     * Check recipient cell phone number (for messages)
     * Must start with + and have international code
     * @param recipientNumber the number to validate
     * @return validation message
     */
    public String checkRecipientCell(String recipientNumber) {
        if (recipientNumber == null || recipientNumber.isEmpty()) {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
        
        // Check if starts with + and has length appropriate for international number
        if (!recipientNumber.startsWith("+")) {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
        
        // Check that the number has at least 9 digits after the +
        String digitsOnly = recipientNumber.substring(1);
        if (digitsOnly.length() < 9 || digitsOnly.length() > 15) {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
        
        // Check that all characters after + are digits
        for (int i = 1; i < recipientNumber.length(); i++) {
            if (!Character.isDigit(recipientNumber.charAt(i))) {
                return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
            }
        }
        
        return "Cell phone number successfully captured.";
    }
    
    // ==================== REGISTRATION METHODS ====================
    
    /**
     * Register the user with all validations
     * @return registration status message
     */
    public String registerUser() {
        StringBuilder result = new StringBuilder();
        
        // Check username
        if (checkUsername()) {
            result.append("Username successfully captured.\n");
        } else {
            result.append("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.\n");
        }
        
        // Check password
        if (checkPasswordComplexity()) {
            result.append("Password successfully captured.\n");
        } else {
            result.append("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.\n");
        }
        
        // Check cell phone number
        if (checkCellPhoneNumber()) {
            result.append("Cell number successfully captured.\n");
        } else {
            result.append("Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.\n");
        }
        
        // Overall registration success
        if (checkUsername() && checkPasswordComplexity() && checkCellPhoneNumber()) {
            result.append("User successfully registered!");
        } else {
            result.append("Please correct the errors above and try again.");
        }
        
        return result.toString();
    }
    
    /**
     * Verify login credentials
     * @return true if credentials match, false otherwise
     */
    public boolean loginUser() {
        if (username == null || enteredUsername == null || password == null || enteredPassword == null) {
            return false;
        }
        return username.equals(enteredUsername) && password.equals(enteredPassword);
    }
    
    /**
     * Return login status message
     * @return login result message
     */
    public String returnLoginStatus() {
        if (loginUser()) {
            return "Welcome " + firstName + " " + lastName + ", it is great to see you again!";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}