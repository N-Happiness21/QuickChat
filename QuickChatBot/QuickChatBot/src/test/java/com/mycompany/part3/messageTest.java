/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.part3;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;

/**
 * Tests for the message class.
 *
 * Uses the non-dialog helpers (isValidCell, compose(int), constructor
 * message(recipient, content)) so tests run headlessly.
 *
 * @author RC_Student_lab
 */
public class messageTest {

    private message msg;

    public messageTest() {
    }

    @BeforeAll
    public static void setUpClass() {
    }

    @AfterAll
    public static void tearDownClass() {
    }

    @BeforeEach
    public void setUp() {
        msg = new message("+27831234567", "Test message");
    }

    @AfterEach
    public void tearDown() {
        msg = null;
    }

    // ============================================================
    // COMPOSE CHOICE TESTS
    // ============================================================

    @Test
    @DisplayName("Compose option 0 returns send message string")
    public void testSendMessageChoice() {
        assertEquals("Message successfully sent.", msg.compose(0),
                "Choice 0 should indicate message sent");
    }

    @Test
    @DisplayName("Compose option 1 returns disregard message string")
    public void testDisregardMessageChoice() {
        assertEquals("Press 0 to delete message.", msg.compose(1),
                "Choice 1 should indicate disregard");
    }

    @Test
    @DisplayName("Compose option 2 returns store message string")
    public void testStoreMessageChoice() {
        assertEquals("Message successfully stored.", msg.compose(2),
                "Choice 2 should indicate stored");
    }

    @Test
    @DisplayName("Compose invalid option returns error string")
    public void testInvalidComposeChoice() {
        assertEquals("Invalid choice.", msg.compose(99),
                "Invalid choice should return error message");
    }

    // ============================================================
    // RECIPIENT CELL TESTS
    // ============================================================

    @Test
    @DisplayName("Valid international recipient number")
    public void testValidRecipientInternational() {
        assertTrue(msg.isValidCell("+27831234567"),
                "+27831234567 should be valid");
    }

    @Test
    @DisplayName("Valid local recipient number")
    public void testValidRecipientLocal() {
        assertTrue(msg.isValidCell("0831234567"),
                "0831234567 should be valid");
    }

    @Test
    @DisplayName("Invalid recipient: too short")
    public void testInvalidRecipientTooShort() {
        assertFalse(msg.isValidCell("08966553"),
                "08966553 should be invalid");
    }

    @Test
    @DisplayName("Invalid recipient: wrong prefix")
    public void testInvalidRecipientWrongPrefix() {
        assertFalse(msg.isValidCell("+12345678901"),
                "+12345678901 should be invalid");
    }

    @Test
    @DisplayName("Invalid recipient: null")
    public void testInvalidRecipientNull() {
        assertFalse(msg.isValidCell(null),
                "null should be invalid");
    }

    // ============================================================
    // MESSAGE ID TESTS
    // ============================================================

    @Test
    @DisplayName("Message ID is generated and starts with MSG")
    public void testMessageIDCreation() {
        message m = new message("+27831234567", "HELLO");
        String id = m.getMessageID();
        assertNotNull(id, "Message ID should not be null");
        assertTrue(id.startsWith("MSG"),
                "Message ID should start with MSG, was: " + id);
    }

    @Test
    @DisplayName("Message ID length is <= 10 characters")
    public void testMessageIDLength() {
        message m = new message("+27831234567", "HELLO");
        assertTrue(m.getMessageID().length() <= 10,
                "Message ID should be 10 chars or less");
    }

    // ============================================================
    // MESSAGE HASH TESTS
    // ============================================================

    @Test
    @DisplayName("Message hash contains two colons")
    public void testMessageHashFormat() {
        message m = new message("+27831234567", "Hello world");
        String hash = m.getMessageHash();
        assertNotNull(hash, "Hash should not be null");
        long colonCount = hash.chars().filter(c -> c == ':').count();
        assertEquals(2, colonCount,
                "Hash should have exactly 2 colons, was: " + hash);
    }

    @Test
    @DisplayName("Message hash ends with first and last word combined")
    public void testMessageHashEndsWithWords() {
        message m = new message("+27831234567", "Hello world");
        String hash = m.getMessageHash();
        assertTrue(hash.endsWith("HELLOWORLD"),
                "Hash should end with HELLOWORLD, was: " + hash);
    }

    @Test
    @DisplayName("Message hash for single-word content")
    public void testMessageHashSingleWord() {
        message m = new message("+27831234567", "HITONIGHT");
        String hash = m.getMessageHash();
        assertTrue(hash.endsWith("HITONIGHT"),
                "Hash should end with HITONIGHT, was: " + hash);
    }

    @Test
    @DisplayName("Multiple messages produce different hashes")
    public void testMultipleMessageHashes() {
        String[] contents = {"HITONIGHT", "HELLO", "BYE"};
        for (String content : contents) {
            message m = new message("+27831234567", content);
            assertTrue(m.getMessageHash().endsWith(content),
                    "Hash for '" + content + "' should end with " + content);
        }
    }

    // ============================================================
    // GETTER TESTS
    // ============================================================

    @Test
    @DisplayName("Getter: recipient returns the correct value")
    public void testGetRecipient() {
        assertEquals("+27831234567", msg.getRecipient(),
                "Recipient getter should return the stored number");
    }

    @Test
    @DisplayName("Getter: message content returns the correct value")
    public void testGetMessageContent() {
        assertEquals("Test message", msg.getMessageContent(),
                "Content getter should return the stored content");
    }

    @Test
    @DisplayName("Getter: message hash is not null")
    public void testGetMessageHashNotNull() {
        assertNotNull(msg.getMessageHash(),
                "Hash getter should not return null");
    }
}