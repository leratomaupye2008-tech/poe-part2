/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.poepart_2_prog;

import com.mycompany.poepart_2_prog.Message;
import com.mycompany.poepart_2_prog.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import org.json.JSONArray;

/**
 * Unit tests for Message class
 * 
 * @author Lerato Maupye
 */
public class MessageTest {
    
    private Message message;
    private User user;
    
    @BeforeEach
    public void setUp() {
        user = new User();
        user.setUsername("test_user");
        user.setPassword("Test@123");
        message = new Message(user);
        Message.resetMessageCounter();
    }
    
    // ==================== MESSAGE LENGTH TESTS ====================
    
    @Test
    @DisplayName("Test message length - success (≤250 characters)")
    public void testCheckMessageLength_Success() {
        String shortMessage = "Hi Mike, can you join us for dinner tonight?";
        String result = message.checkMessageLength(shortMessage);
        assertEquals("Message ready to send.", result);
    }
    
    @Test
    @DisplayName("Test message length - failure (>250 characters)")
    public void testCheckMessageLength_Failure() {
        // Create a 260 character message
        StringBuilder longMessage = new StringBuilder();
        for (int i = 0; i < 260; i++) {
            longMessage.append("a");
        }
        String result = message.checkMessageLength(longMessage.toString());
        assertTrue(result.contains("exceeds 250 characters by 10"));
        assertTrue(result.contains("please reduce the size"));
    }
    
    @Test
    @DisplayName("Test message length - exactly 250 characters")
    public void testCheckMessageLength_Exactly250() {
        StringBuilder message250 = new StringBuilder();
        for (int i = 0; i < 250; i++) {
            message250.append("a");
        }
        String result = message.checkMessageLength(message250.toString());
        assertEquals("Message ready to send.", result);
    }
    
    // ==================== RECIPIENT NUMBER TESTS ====================
    
    @Test
    @DisplayName("Test recipient number - success (valid international format)")
    public void testCheckRecipientCell_Success() {
        String result = user.checkRecipientCell("+27718693002");
        assertEquals("Cell phone number successfully captured.", result);
    }
    
    @Test
    @DisplayName("Test recipient number - failure (no international code)")
    public void testCheckRecipientCell_NoInternationalCode() {
        String result = user.checkRecipientCell("0718693002");
        assertTrue(result.contains("incorrectly formatted"));
    }
    
    @Test
    @DisplayName("Test recipient number - failure (contains letters)")
    public void testCheckRecipientCell_ContainsLetters() {
        String result = user.checkRecipientCell("+27A18693002");
        assertTrue(result.contains("incorrectly formatted"));
    }
    
    @Test
    @DisplayName("Test recipient number - null")
    public void testCheckRecipientCell_Null() {
        String result = user.checkRecipientCell(null);
        assertTrue(result.contains("incorrectly formatted"));
    }
    
    // ==================== MESSAGE HASH TESTS ====================
    
    @Test
    @DisplayName("Test message hash format")
    public void testCreateMessageHash_Format() {
        // Generate a message ID first
        String idResult = message.generateMessageID();
        assertTrue(idResult.contains("Message ID generated:"));
        
        // Set message content
        message.setMessageContent("Hi Mike thanks for dinner");
        message.setNumMessagesSent(1);
        
        // Create hash
        String hash = message.createMessageHash();
        
        // Check format (should be like XX:X:HITHANKS)
        assertTrue(hash.matches("\\d{2}:\\d+:[A-Z]+"));
    }
    
    @Test
    @DisplayName("Test message hash with specific test data")
    public void testCreateMessageHash_WithTestData() {
        // Set a specific message ID for testing
        message.setMessageID("1234567890");
        message.setMessageContent("Hi Mike thanks for dinner");
        message.setNumMessagesSent(1);
        
        String hash = message.createMessageHash();
        // First two digits "12" + ":" + "1" + ":" + "Hi" + "dinner" = "12:1:HIDINNER"
        assertEquals("12:1:HIDINNER", hash);
    }
    
    // ==================== MESSAGE ID TESTS ====================
    
    @Test
    @DisplayName("Test message ID generation - length is 10 digits")
    public void testGenerateMessageID_Length() {
        String result = message.generateMessageID();
        assertTrue(result.contains("Message ID generated:"));
        // Extract the ID part
        String id = result.substring(result.indexOf(":") + 2);
        assertEquals(10, id.length());
    }
    
    @Test
    @DisplayName("Test message ID check - valid (≤10 characters)")
    public void testCheckMessageID_Valid() {
        message.setMessageID("1234567890");
        assertTrue(message.checkMessageID());
    }
    
    @Test
    @DisplayName("Test message ID check - too long")
    public void testCheckMessageID_TooLong() {
        message.setMessageID("12345678901"); // 11 characters
        assertFalse(message.checkMessageID());
    }
    
    // ==================== SEND MESSAGE TESTS ====================
    
    @Test
    @DisplayName("Test send message option - 'Send Message'")
    public void testSentMessage_Send() {
        String result = message.sentMessage(1);
        assertEquals("Message successfully sent.", result);
        assertEquals("Sent", message.getMessageStatus());
    }
    
    @Test
    @DisplayName("Test send message option - 'Store Message'")
    public void testSentMessage_Store() {
        String result = message.sentMessage(2);
        assertEquals("Message successfully stored.", result);
        assertEquals("Stored", message.getMessageStatus());
    }
    
    @Test
    @DisplayName("Test send message option - 'Disregard Message'")
    public void testSentMessage_Disregard() {
        String result = message.sentMessage(3);
        assertEquals("Press 0 to delete the message.", result);
        assertEquals("Disregarded", message.getMessageStatus());
    }
    
    @Test
    @DisplayName("Test invalid send message option")
    public void testSentMessage_Invalid() {
        String result = message.sentMessage(99);
        assertEquals("Invalid option selected.", result);
    }
    
    // ==================== TOTAL MESSAGES TESTS ====================
    
    @Test
    @DisplayName("Test total messages sent counter")
    public void testReturnTotalMessages() {
        // Reset counter
        Message.resetMessageCounter();
        
        // Send two messages
        message.sentMessage(1);
        
        Message message2 = new Message(user);
        message2.sentMessage(1);
        
        assertEquals(2, message.returnTotalMessages());
    }
    
    @Test
    @DisplayName("Test storing message in JSON")
    public void testStoreMessageInJSON() {
        // Setup a complete message
        message.generateMessageID();
        message.setMessageContent("Test message");
        message.setRecipient("+27718693002");
        message.createMessageHash();
        message.sentMessage(1);
        
        // Check if JSON file was created (load should return non-empty array)
        JSONArray messages = Message.loadMessagesFromJSON();
        assertNotNull(messages);
    }
    
    // ==================== COMPLETE MESSAGE FLOW TESTS ====================
    
    @Test
    @DisplayName("Test complete message creation and sending")
    public void testCreateAndSendMessage_Success() {
        Message testMessage = new Message(user);
        String result = testMessage.createAndSendMessage(
            "+27718693002",
            "Hi Mike, can you join us for dinner tonight?",
            1
        );
        
        assertTrue(result.contains("Message successfully sent."));
        assertTrue(result.contains("Message ID:"));
        assertTrue(result.contains("Message Hash:"));
    }
    
    @Test
    @DisplayName("Test message with invalid recipient")
    public void testCreateAndSendMessage_InvalidRecipient() {
        Message testMessage = new Message(user);
        String result = testMessage.createAndSendMessage(
            "0718693002",  // Invalid - no international code
            "Test message",
            1
        );
        
        assertTrue(result.contains("incorrectly formatted"));
    }
    
    @Test
    @DisplayName("Test message with content exceeding 250 characters")
    public void testCreateAndSendMessage_MessageTooLong() {
        Message testMessage = new Message(user);
        StringBuilder longMessage = new StringBuilder();
        for (int i = 0; i < 260; i++) {
            longMessage.append("a");
        }
        
        String result = testMessage.createAndSendMessage(
            "+27718693002",
            longMessage.toString(),
            1
        );
        
        assertTrue(result.contains("exceeds 250 characters"));
    }
    
    // ==================== TEST DATA FROM SCREENSHOTS ====================
    
    @Test
    @DisplayName("Test Message 1 from screenshot - Send Message")
    public void testMessage1_Send() {
        Message testMessage = new Message(user);
        String result = testMessage.createAndSendMessage(
            "+27718693002",
            "Hi Mike, can you join us for dinner tonight?",
            1  // Select Send
        );
        
        assertTrue(result.contains("Message successfully sent."));
        assertTrue(result.contains("Message ID:"));
        assertTrue(result.contains("Message Hash:"));
    }
    
    @Test
    @DisplayName("Test Message 2 from screenshot - Disregard Message")
    public void testMessage2_Disregard() {
        Message testMessage = new Message(user);
        String result = testMessage.createAndSendMessage(
            "08575975889",  // Invalid number format
            "Hi Keegan, did you receive the payment?",
            3  // Select Discard
        );
        
        // Should show invalid format message
        assertTrue(result.contains("incorrectly formatted") || result.contains("Press 0 to delete"));
    }
}