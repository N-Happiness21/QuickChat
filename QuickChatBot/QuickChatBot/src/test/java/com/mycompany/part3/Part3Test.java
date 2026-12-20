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
 * Tests for Part3 registration and validation logic.
 *
 * These tests use the non-dialog validation helpers
 * (isValidUsername, isValidPassword, isValidCellphone)
 * so they can run headlessly without JOptionPane input.
 *
 * @author RC_Student_lab
 */
public class Part3Test {

    private Part3 part;

    public Part3Test() {
    }

    @BeforeAll
    public static void setUpClass() {
    }

    @AfterAll
    public static void tearDownClass() {
    }

    @BeforeEach
    public void setUp() {
        part = new Part3();
    }

    @AfterEach
    public void tearDown() {
        part = null;
    }

    // ============================================================
    // USERNAME TESTS
    // ============================================================

    @Test
    @DisplayName("Valid username: contains underscore and <= 5 chars")
    public void testValidUsername() {
        assertTrue(part.isValidUsername("kyl_1"),
                "kyl_1 should be a valid username");
    }

    @Test
    @DisplayName("Invalid username: no underscore")
    public void testInvalidUsernameNoUnderscore() {
        assertFalse(part.isValidUsername("kyle"),
                "kyle should be invalid (no underscore)");
    }

    @Test
    @DisplayName("Invalid username: too long")
    public void testInvalidUsernameTooLong() {
        assertFalse(part.isValidUsername("kyle_12345"),
                "kyle_12345 should be invalid (more than 5 chars)");
    }

    @Test
    @DisplayName("Invalid username: special characters only")
    public void testInvalidUsernameSpecialChars() {
        assertFalse(part.isValidUsername("kyle!!!!!!"),
                "kyle!!!!!! should be invalid");
    }

    @Test
    @DisplayName("Invalid username: null")
    public void testInvalidUsernameNull() {
        assertFalse(part.isValidUsername(null),
                "null should be invalid");
    }

    // ============================================================
    // PASSWORD TESTS
    // ============================================================

    @Test
    @DisplayName("Valid password: 8+ chars, uppercase, digit, special")
    public void testValidPassword() {
        assertTrue(part.isValidPassword("Ch&&sec@ke99!"),
                "Ch&&sec@ke99! should be a valid password");
    }

    @Test
    @DisplayName("Invalid password: too short")
    public void testInvalidPasswordTooShort() {
        assertFalse(part.isValidPassword("Ch@9"),
                "Ch@9 should be invalid (less than 8 chars)");
    }

    @Test
    @DisplayName("Invalid password: no uppercase")
    public void testInvalidPasswordNoUppercase() {
        assertFalse(part.isValidPassword("ch&&sec@ke99!"),
                "Password without uppercase should be invalid");
    }

    @Test
    @DisplayName("Invalid password: no digit")
    public void testInvalidPasswordNoDigit() {
        assertFalse(part.isValidPassword("Ch&&sec@ke!"),
                "Password without digit should be invalid");
    }

    @Test
    @DisplayName("Invalid password: no special character")
    public void testInvalidPasswordNoSpecial() {
        assertFalse(part.isValidPassword("ChsecKe99"),
                "Password without special char should be invalid");
    }

    @Test
    @DisplayName("Invalid password: plain word")
    public void testInvalidPasswordPlainWord() {
        assertFalse(part.isValidPassword("password"),
                "password should be invalid");
    }

    @Test
    @DisplayName("Invalid password: null")
    public void testInvalidPasswordNull() {
        assertFalse(part.isValidPassword(null),
                "null should be invalid");
    }

    // ============================================================
    // CELLPHONE TESTS
    // ============================================================

    @Test
    @DisplayName("Valid international cell: +27 followed by 9 digits")
    public void testValidInternationalCellNumber() {
        assertTrue(part.isValidCellphone("+27838968976"),
                "+27838968976 should be valid");
    }

    @Test
    @DisplayName("Valid local cell: 0 followed by 9 digits")
    public void testValidLocalCellNumber() {
        assertTrue(part.isValidCellphone("0838968976"),
                "0838968976 should be valid");
    }

    @Test
    @DisplayName("Invalid cell: too short")
    public void testInvalidCellTooShort() {
        assertFalse(part.isValidCellphone("08966553"),
                "08966553 should be invalid (too short)");
    }

    @Test
    @DisplayName("Invalid cell: wrong prefix")
    public void testInvalidCellWrongPrefix() {
        assertFalse(part.isValidCellphone("+12345678901"),
                "+12345678901 should be invalid (not +27)");
    }

    @Test
    @DisplayName("Invalid cell: letters included")
    public void testInvalidCellLetters() {
        assertFalse(part.isValidCellphone("083abc4567"),
                "083abc4567 should be invalid");
    }

    @Test
    @DisplayName("Invalid cell: null")
    public void testInvalidCellNull() {
        assertFalse(part.isValidCellphone(null),
                "null should be invalid");
    }
}