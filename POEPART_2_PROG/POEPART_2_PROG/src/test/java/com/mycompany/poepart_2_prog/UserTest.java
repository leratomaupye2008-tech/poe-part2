/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.poepart_2_prog;  // This should match

import com.mycompany.poepart_2_prog.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for User class
 * 
 * @author Lerato Maupye
 */
public class UserTest {
    
    private User user;
    
    @BeforeEach
    public void setUp() {
        user = new User();
    }
    
    // ==================== USERNAME TESTS ====================
    
    /**
     * Test 1: Valid username with underscore and length ≤5
     * Expected: True
     */
    @Test
    public void testCheckUsername_Valid() {
        System.out.println("Testing Valid Username");
        user.setUsername("kyl_1");
        assertTrue(user.checkUsername(), "Username 'kyl_1' should be valid");
    }
    
    /**
     * Test 2: Invalid username - no underscore
     * Expected: False
     */
    @Test
    public void testCheckUsername_NoUnderscore() {
        System.out.println("Testing Username without underscore");
        user.setUsername("kyle");
        assertFalse(user.checkUsername(), "Username without underscore should be invalid");
    }
    
    /**
     * Test 3: Invalid username - too long (>5 characters)
     * Expected: False
     */
    @Test
    public void testCheckUsername_TooLong() {
        System.out.println("Testing Username too long");
        user.setUsername("kyle_123");
        assertFalse(user.checkUsername(), "Username longer than 5 characters should be invalid");
    }
    
    /**
     * Test 4: Invalid username - null
     * Expected: False
     */
    @Test
    public void testCheckUsername_Null() {
        System.out.println("Testing Null Username");
        user.setUsername(null);
        assertFalse(user.checkUsername(), "Null username should be invalid");
    }
    
    // ==================== PASSWORD TESTS ====================
    
    /**
     * Test 5: Valid password - meets all complexity requirements
     * Expected: True
     */
    @Test
    public void testCheckPasswordComplexity_Valid() {
        System.out.println("Testing Valid Password");
        user.setPassword("Ch&&sec@ke99!");
        assertTrue(user.checkPasswordComplexity(), "Password 'Ch&&sec@ke99!' should be valid");
    }
    
    /**
     * Test 6: Invalid password - too short (<8 characters)
     * Expected: False
     */
    @Test
    public void testCheckPasswordComplexity_TooShort() {
        System.out.println("Testing Password too short");
        user.setPassword("Pass1!");
        assertFalse(user.checkPasswordComplexity(), "Password shorter than 8 characters should be invalid");
    }
    
    /**
     * Test 7: Invalid password - no capital letter
     * Expected: False
     */
    @Test
    public void testCheckPasswordComplexity_NoCapital() {
        System.out.println("Testing Password with no capital letter");
        user.setPassword("password123!");
        assertFalse(user.checkPasswordComplexity(), "Password without capital letter should be invalid");
    }
    
    /**
     * Test 8: Invalid password - no number
     * Expected: False
     */
    @Test
    public void testCheckPasswordComplexity_NoNumber() {
        System.out.println("Testing Password with no number");
        user.setPassword("Password!!!");
        assertFalse(user.checkPasswordComplexity(), "Password without number should be invalid");
    }
    
    /**
     * Test 9: Invalid password - no special character
     * Expected: False
     */
    @Test
    public void testCheckPasswordComplexity_NoSpecial() {
        System.out.println("Testing Password with no special character");
        user.setPassword("Password123");
        assertFalse(user.checkPasswordComplexity(), "Password without special character should be invalid");
    }
    
    /**
     * Test 10: Invalid password - null
     * Expected: False
     */
    @Test
    public void testCheckPasswordComplexity_Null() {
        System.out.println("Testing Null Password");
        user.setPassword(null);
        assertFalse(user.checkPasswordComplexity(), "Null password should be invalid");
    }
    
    // ==================== CELL PHONE NUMBER TESTS ====================
    
    /**
     * Test 11: Valid South African cell phone number
     * Expected: True
     */
    @Test
    public void testCheckCellPhoneNumber_Valid() {
        System.out.println("Testing Valid Cell Phone Number");
        user.setCellPhoneNumber("+27838968976");
        assertTrue(user.checkCellPhoneNumber(), "Cell number '+27838968976' should be valid");
    }
    
    /**
     * Test 12: Invalid cell number - missing international code
     * Expected: False
     */
    @Test
    public void testCheckCellPhoneNumber_NoInternationalCode() {
        System.out.println("Testing Cell Number without international code");
        user.setCellPhoneNumber("0838968976");
        assertFalse(user.checkCellPhoneNumber(), "Cell number without +27 should be invalid");
    }
    
    /**
     * Test 13: Invalid cell number - wrong length
     * Expected: False
     */
    @Test
    public void testCheckCellPhoneNumber_WrongLength() {
        System.out.println("Testing Cell Number with wrong length");
        user.setCellPhoneNumber("+2783896");
        assertFalse(user.checkCellPhoneNumber(), "Cell number with wrong length should be invalid");
    }
    
    /**
     * Test 14: Invalid cell number - contains letters
     * Expected: False
     */
    @Test
    public void testCheckCellPhoneNumber_ContainsLetters() {
        System.out.println("Testing Cell Number containing letters");
        user.setCellPhoneNumber("+27A38968976");
        assertFalse(user.checkCellPhoneNumber(), "Cell number with letters should be invalid");
    }
    
    /**
     * Test 15: Invalid cell number - null
     * Expected: False
     */
    @Test
    public void testCheckCellPhoneNumber_Null() {
        System.out.println("Testing Null Cell Number");
        user.setCellPhoneNumber(null);
        assertFalse(user.checkCellPhoneNumber(), "Null cell number should be invalid");
    }
    
    // ==================== LOGIN TESTS ====================
    
    /**
     * Test 16: Successful login with correct credentials
     * Expected: True
     */
    @Test
    public void testLoginUser_Successful() {
        System.out.println("Testing Successful Login");
        user.setUsername("kyl_1");
        user.setPassword("Ch&&sec@ke99!");
        user.setEnteredUsername("kyl_1");
        user.setEnteredPassword("Ch&&sec@ke99!");
        assertTrue(user.loginUser(), "Login with correct credentials should be successful");
    }
    
    /**
     * Test 17: Failed login with incorrect username
     * Expected: False
     */
    @Test
    public void testLoginUser_WrongUsername() {
        System.out.println("Testing Login with Wrong Username");
        user.setUsername("kyl_1");
        user.setPassword("Ch&&sec@ke99!");
        user.setEnteredUsername("wrong");
        user.setEnteredPassword("Ch&&sec@ke99!");
        assertFalse(user.loginUser(), "Login with wrong username should fail");
    }
    
    /**
     * Test 18: Failed login with incorrect password
     * Expected: False
     */
    @Test
    public void testLoginUser_WrongPassword() {
        System.out.println("Testing Login with Wrong Password");
        user.setUsername("kyl_1");
        user.setPassword("Ch&&sec@ke99!");
        user.setEnteredUsername("kyl_1");
        user.setEnteredPassword("wrongpass");
        assertFalse(user.loginUser(), "Login with wrong password should fail");
    }
    
    /**
     * Test 19: Failed login with null credentials
     * Expected: False
     */
    @Test
    public void testLoginUser_NullCredentials() {
        System.out.println("Testing Login with Null Credentials");
        user.setUsername(null);
        user.setPassword(null);
        user.setEnteredUsername(null);
        user.setEnteredPassword(null);
        assertFalse(user.loginUser(), "Login with null credentials should fail");
    }
    
    // ==================== REGISTRATION MESSAGE TESTS ====================
    
    /**
     * Test 20: RegisterUser returns appropriate messages
     */
    @Test
    public void testRegisterUser_Messages() {
        System.out.println("Testing Register User Messages");
        user.setFirstName("John");
        user.setLastName("Doe");
        user.setUsername("jo_hn");
        user.setPassword("Pass@123");
        user.setCellPhoneNumber("+27712345678");
        
        String result = user.registerUser();
        
        assertTrue(result.contains("Username successfully captured"));
        assertTrue(result.contains("Password successfully captured"));
        assertTrue(result.contains("Cell number successfully captured"));
        assertTrue(result.contains("User successfully registered!"));
    }
}