/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.poepart_2_prog;

import java.util.Scanner;

/**
 * Main class for the Login, Registration, and QuickChat System
 * 
 * @author Lerato Maupye
 */
public class POEPART_2_PROG {

    private static Scanner scanner = new Scanner(System.in);
    private static User currentUser = null;
    private static boolean loggedIn = false;

    public static void main(String[] args) {
        System.out.println("=".repeat(50));
        System.out.println("     WELCOME TO THE REGISTRATION SYSTEM");
        System.out.println("=".repeat(50));
        
        // ==================== REGISTRATION PHASE ====================
        registerUser();
        
        // ==================== LOGIN PHASE ====================
        loginUser();
        
        // Only proceed to QuickChat if logged in successfully
        if (loggedIn && currentUser != null) {
            quickChatMenu();
        }
        
        scanner.close();
    }
    
    /**
     * Register a new user
     */
    private static void registerUser() {
        currentUser = new User();
        
        System.out.println("\n--- REGISTRATION ---");
        
        // Get personal information
        System.out.print("Enter First Name: ");
        currentUser.setFirstName(scanner.nextLine());
        
        System.out.print("Enter Last Name: ");
        currentUser.setLastName(scanner.nextLine());
        
        // Get username with validation
        boolean validUsername = false;
        while (!validUsername) {
            System.out.print("Create Username (must contain '_' and be ≤5 chars): ");
            currentUser.setUsername(scanner.nextLine());
            validUsername = currentUser.checkUsername();
            if (!validUsername) {
                System.out.println("✗ Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");
            } else {
                System.out.println("✓ Username successfully captured.");
            }
        }
        
        // Get password with validation
        boolean validPassword = false;
        while (!validPassword) {
            System.out.print("Create Password (8+ chars, capital, number, special): ");
            currentUser.setPassword(scanner.nextLine());
            validPassword = currentUser.checkPasswordComplexity();
            if (!validPassword) {
                System.out.println("✗ Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
            } else {
                System.out.println("✓ Password successfully captured.");
            }
        }
        
        // Get cell phone number with validation
        boolean validPhone = false;
        while (!validPhone) {
            System.out.print("Enter Cell Number (format: +27XXXXXXXXX): ");
            currentUser.setCellPhoneNumber(scanner.nextLine());
            validPhone = currentUser.checkCellPhoneNumber();
            if (!validPhone) {
                System.out.println("✗ Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.");
            } else {
                System.out.println("✓ Cell number successfully captured.");
            }
        }
        
        // Display registration result
        System.out.println("\n" + "=".repeat(50));
        System.out.println("REGISTRATION RESULT:");
        System.out.println(currentUser.registerUser());
    }
    
    /**
     * Login an existing user
     */
    private static void loginUser() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("     LOGIN TO YOUR ACCOUNT");
        System.out.println("=".repeat(50));
        
        int loginAttempts = 0;
        final int MAX_ATTEMPTS = 3;
        
        while (!loggedIn && loginAttempts < MAX_ATTEMPTS) {
            System.out.print("Enter Username: ");
            currentUser.setEnteredUsername(scanner.nextLine());
            
            System.out.print("Enter Password: ");
            currentUser.setEnteredPassword(scanner.nextLine());
            
            if (currentUser.loginUser()) {
                loggedIn = true;
                System.out.println("\n" + currentUser.returnLoginStatus());
            } else {
                loginAttempts++;
                System.out.println("\n✗ " + currentUser.returnLoginStatus());
                System.out.println("Attempts remaining: " + (MAX_ATTEMPTS - loginAttempts));
            }
        }
        
        if (!loggedIn) {
            System.out.println("\nToo many failed login attempts. Exiting application.");
            System.exit(0);
        }
    }
    
    /**
     * QuickChat main menu after successful login
     */
    private static void quickChatMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("     WELCOME TO QuickChat");
        System.out.println("=".repeat(50));
        
        int choice = 0;
        Message messageHandler = new Message(currentUser);
        
        do {
            displayMenu();
            
            try {
                choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        sendMessages(messageHandler);
                        break;
                    case 2:
                        System.out.println("\nComing Soon.");
                        break;
                    case 3:
                        System.out.println("\nExiting QuickChat. Goodbye!");
                        break;
                    default:
                        System.out.println("\nInvalid choice. Please enter 1, 2, or 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("\nInvalid input. Please enter a number.");
                choice = 0;
            }
            
        } while (choice != 3);
    }
    
    /**
     * Display the main menu
     */
    private static void displayMenu() {
        System.out.println("\n" + "-".repeat(40));
        System.out.println("MAIN MENU:");
        System.out.println("1. Send Messages");
        System.out.println("2. Show recently sent messages");
        System.out.println("3. Quit");
        System.out.print("\nEnter your choice: ");
    }
    
    /**
     * Send messages functionality
     */
    private static void sendMessages(Message messageHandler) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("     SEND MESSAGES");
        System.out.println("=".repeat(50));
        
        int numMessages;
        do {
            System.out.print("How many messages do you want to send? (1-10): ");
            numMessages = Integer.parseInt(scanner.nextLine());
            if (numMessages < 1 || numMessages > 10) {
                System.out.println("Please enter a number between 1 and 10.");
            }
        } while (numMessages < 1 || numMessages > 10);
        
        for (int i = 1; i <= numMessages; i++) {
            System.out.println("\n--- Message " + i + " of " + numMessages + " ---");
            
            // Get recipient number
            String recipient;
            boolean validRecipient = false;
            do {
                System.out.print("Enter recipient number (with international code, e.g., +27718693002): ");
                recipient = scanner.nextLine();
                String validation = currentUser.checkRecipientCell(recipient);
                if (!validation.equals("Cell phone number successfully captured.")) {
                    System.out.println(validation);
                } else {
                    validRecipient = true;
                }
            } while (!validRecipient);
            
            // Get message content
            String messageContent;
            boolean validMessage = false;
            do {
                System.out.print("Enter your message (max 250 characters): ");
                messageContent = scanner.nextLine();
                String validation = messageHandler.checkMessageLength(messageContent);
                if (!validation.equals("Message ready to send.")) {
                    System.out.println(validation);
                } else {
                    validMessage = true;
                }
            } while (!validMessage);
            
            // Get action choice
            System.out.println("\nWhat would you like to do with this message?");
            System.out.println("1. Send Message");
            System.out.println("2. Store Message to send later");
            System.out.println("3. Disregard Message");
            System.out.print("Enter your choice: ");
            
            int actionChoice;
            do {
                actionChoice = Integer.parseInt(scanner.nextLine());
                if (actionChoice < 1 || actionChoice > 3) {
                    System.out.print("Invalid choice. Please enter 1, 2, or 3: ");
                }
            } while (actionChoice < 1 || actionChoice > 3);
            
            // Create new message object for this message
            Message msg = new Message(currentUser);
            String result = msg.createAndSendMessage(recipient, messageContent, actionChoice);
            System.out.println("\n" + result);
        }
        
        // Display total number of messages sent
        System.out.println("\n" + "=".repeat(50));
        System.out.println("TOTAL MESSAGES SENT DURING THIS SESSION: " + messageHandler.returnTotalMessages());
        System.out.println("=".repeat(50));
        
        // Display all messages sent
        System.out.println(messageHandler.printMessages());
    }
}