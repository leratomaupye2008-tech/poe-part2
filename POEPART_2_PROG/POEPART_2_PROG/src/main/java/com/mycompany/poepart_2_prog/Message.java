/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poepart_2_prog;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Message class handles all message operations including sending, storing, and displaying messages
 * 
 * @author Lerato Maupye
 */
public class Message {
    
    // Message attributes
    private String messageID;
    private int numMessagesSent;
    private String recipient;
    private String messageContent;
    private String messageHash;
    private String messageStatus; // "Sent", "Stored", "Disregarded"
    
    // Static variables to track all messages
    private static List<Message> allMessages = new ArrayList<>();
    private static int totalMessagesSent = 0;
    private static int nextMessageNumber = 1;
    
    // JSON file path
    private static final String JSON_FILE_PATH = "messages.json";
    
    // User reference for validation
    private User currentUser;
    
    /**
     * Default constructor
     */
    public Message() {
        this.numMessagesSent = 0;
    }
    
    /**
     * Constructor with user
     */
    public Message(User user) {
        this.currentUser = user;
        this.numMessagesSent = 0;
    }
    
    // ==================== GETTERS AND SETTERS ====================
    
    public String getMessageID() {
        return messageID;
    }
    
    public void setMessageID(String messageID) {
        this.messageID = messageID;
    }
    
    public int getNumMessagesSent() {
        return numMessagesSent;
    }
    
    public void setNumMessagesSent(int numMessagesSent) {
        this.numMessagesSent = numMessagesSent;
    }
    
    public String getRecipient() {
        return recipient;
    }
    
    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }
    
    public String getMessageContent() {
        return messageContent;
    }
    
    public void setMessageContent(String messageContent) {
        this.messageContent = messageContent;
    }
    
    public String getMessageHash() {
        return messageHash;
    }
    
    public void setMessageHash(String messageHash) {
        this.messageHash = messageHash;
    }
    
    public String getMessageStatus() {
        return messageStatus;
    }
    
    public void setMessageStatus(String messageStatus) {
        this.messageStatus = messageStatus;
    }
    
    public static List<Message> getAllMessages() {
        return allMessages;
    }
    
    public static int getTotalMessagesSent() {
        return totalMessagesSent;
    }
    
    // ==================== MESSAGE VALIDATION METHODS ====================
    
    /**
     * Check if message content exceeds 250 characters
     * @param message the message to check
     * @return validation result message
     */
    public String checkMessageLength(String message) {
        if (message == null) {
            return "Message exceeds 250 characters by 250; please reduce the size.";
        }
        
        if (message.length() <= 250) {
            return "Message ready to send.";
        } else {
            int excess = message.length() - 250;
            return "Message exceeds 250 characters by " + excess + "; please reduce the size.";
        }
    }
    
    /**
     * Check if message ID is not more than ten characters
     * @return true if valid, false otherwise
     */
    public boolean checkMessageID() {
        if (messageID == null) {
            return false;
        }
        return messageID.length() <= 10;
    }
    
    /**
     * Generate a unique 10-digit message ID
     * @return generated message ID
     */
    public String generateMessageID() {
        Random random = new Random();
        StringBuilder id = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            id.append(random.nextInt(10));
        }
        this.messageID = id.toString();
        return "Message ID generated: " + this.messageID;
    }
    
    /**
     * Create and return the Message Hash
     * Format: First two digits of message ID + ":" + message number + ":" + 
     *         first word of message + last word of message (in caps, without spaces)
     * @return the generated message hash
     */
    public String createMessageHash() {
        if (messageID == null || messageID.length() < 2) {
            return "ERROR: Invalid Message ID";
        }
        
        String firstTwoDigits = messageID.substring(0, 2);
        String messageNumber = String.valueOf(numMessagesSent);
        
        // Get first and last word from message content
        String[] words = messageContent.trim().split("\\s+");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        
        // Remove punctuation from words
        firstWord = firstWord.replaceAll("[^a-zA-Z]", "");
        lastWord = lastWord.replaceAll("[^a-zA-Z]", "");
        
        // Combine and convert to uppercase
        String hash = firstTwoDigits + ":" + messageNumber + ":" + firstWord + lastWord;
        this.messageHash = hash.toUpperCase();
        
        return this.messageHash;
    }
    
    /**
     * Sent message method - allows user to choose send, store, or disregard
     * @param choice 1 = Send, 2 = Store, 3 = Disregard
     * @return result message
     */
    public String sentMessage(int choice) {
        switch (choice) {
            case 1:
                this.messageStatus = "Sent";
                totalMessagesSent++;
                this.numMessagesSent = totalMessagesSent;
                storeMessageInJSON(); // Store sent message in JSON
                return "Message successfully sent.";
            case 2:
                this.messageStatus = "Stored";
                storeMessageInJSON(); // Store message in JSON
                return "Message successfully stored.";
            case 3:
                this.messageStatus = "Disregarded";
                return "Press 0 to delete the message.";
            default:
                return "Invalid option selected.";
        }
    }
    
    /**
     * Store message in JSON file
     */
    public void storeMessageInJSON() {
        try {
            JSONArray messagesArray = new JSONArray();
            
            // Load existing messages if file exists
            File file = new File(JSON_FILE_PATH);
            if (file.exists()) {
                String content = new String(Files.readAllBytes(Paths.get(JSON_FILE_PATH)));
                if (!content.trim().isEmpty()) {
                    messagesArray = new JSONArray(content);
                }
            }
            
            // Create new message object
            JSONObject messageObj = new JSONObject();
            messageObj.put("messageID", this.messageID);
            messageObj.put("messageHash", this.messageHash);
            messageObj.put("recipient", this.recipient);
            messageObj.put("messageContent", this.messageContent);
            messageObj.put("messageStatus", this.messageStatus);
            messageObj.put("numMessagesSent", this.numMessagesSent);
            messageObj.put("timestamp", java.time.LocalDateTime.now().toString());
            
            messagesArray.put(messageObj);
            
            // Write back to file
            try (FileWriter writer = new FileWriter(JSON_FILE_PATH)) {
                writer.write(messagesArray.toString(4)); // Pretty print with 4 spaces
            }
            
        } catch (IOException e) {
            System.err.println("Error storing message in JSON: " + e.getMessage());
        }
    }
    
    /**
     * Load messages from JSON file
     * @return JSONArray of messages
     */
    public static JSONArray loadMessagesFromJSON() {
        try {
            File file = new File(JSON_FILE_PATH);
            if (file.exists()) {
                String content = new String(Files.readAllBytes(Paths.get(JSON_FILE_PATH)));
                if (!content.trim().isEmpty()) {
                    return new JSONArray(content);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading messages from JSON: " + e.getMessage());
        }
        return new JSONArray();
    }
    
    /**
     * Print all messages sent while program is running
     * @return formatted string of all messages
     */
    public String printMessages() {
        StringBuilder result = new StringBuilder();
        result.append("\n" + "=".repeat(60));
        result.append("\n          ALL SENT MESSAGES");
        result.append("\n" + "=".repeat(60));
        
        if (allMessages.isEmpty()) {
            result.append("\nNo messages have been sent yet.");
        } else {
            for (Message msg : allMessages) {
                if (msg.getMessageStatus().equals("Sent")) {
                    result.append("\n\nMessage ID: ").append(msg.getMessageID());
                    result.append("\nMessage Hash: ").append(msg.getMessageHash());
                    result.append("\nRecipient: ").append(msg.getRecipient());
                    result.append("\nMessage: ").append(msg.getMessageContent());
                    result.append("\nStatus: ").append(msg.getMessageStatus());
                    result.append("\n" + "-".repeat(40));
                }
            }
        }
        
        result.append("\n\nTotal Messages Sent: ").append(totalMessagesSent);
        result.append("\n" + "=".repeat(60));
        
        return result.toString();
    }
    
    /**
     * Display a single message's full details
     * @param message the message to display
     * @return formatted message string
     */
    public String displayMessageDetails(Message message) {
        StringBuilder result = new StringBuilder();
        result.append("\n" + "-".repeat(50));
        result.append("\nMessage ID: ").append(message.getMessageID());
        result.append("\nMessage Hash: ").append(message.getMessageHash());
        result.append("\nRecipient: ").append(message.getRecipient());
        result.append("\nMessage: ").append(message.getMessageContent());
        result.append("\n" + "-".repeat(50));
        return result.toString();
    }
    
    /**
     * Return total number of messages sent
     * @return total messages sent
     */
    public int returnTotalMessages() {
        return totalMessagesSent;
    }
    
    /**
     * Reset the message counter (useful for testing)
     */
    public static void resetMessageCounter() {
        totalMessagesSent = 0;
        nextMessageNumber = 1;
        allMessages.clear();
    }
    
    /**
     * Add a message to the allMessages list
     * @param message the message to add
     */
    public static void addMessage(Message message) {
        allMessages.add(message);
        if (message.getMessageStatus().equals("Sent")) {
            totalMessagesSent++;
            message.numMessagesSent = totalMessagesSent;
        }
    }
    
    /**
     * Create and send a complete message
     * @param recipientNumber recipient's phone number
     * @param messageContent the message text
     * @param actionChoice 1=Send, 2=Store, 3=Disregard
     * @return result message
     */
    public String createAndSendMessage(String recipientNumber, String messageContent, int actionChoice) {
        // Validate recipient number
        String recipientValidation = currentUser.checkRecipientCell(recipientNumber);
        if (!recipientValidation.equals("Cell phone number successfully captured.")) {
            return recipientValidation;
        }
        
        // Validate message length
        String lengthValidation = checkMessageLength(messageContent);
        if (!lengthValidation.equals("Message ready to send.")) {
            return lengthValidation;
        }
        
        // Set message properties
        this.recipient = recipientNumber;
        this.messageContent = messageContent;
        this.numMessagesSent = totalMessagesSent + 1;
        
        // Generate message ID and hash
        generateMessageID();
        createMessageHash();
        
        // Process based on action choice
        String result = sentMessage(actionChoice);
        
        // Add to list if sent or stored
        if (actionChoice == 1 || actionChoice == 2) {
            allMessages.add(this);
        }
        
        // Display message details if sent
        if (actionChoice == 1) {
            result += displayMessageDetails(this);
        }
        
        return result;
    }
}