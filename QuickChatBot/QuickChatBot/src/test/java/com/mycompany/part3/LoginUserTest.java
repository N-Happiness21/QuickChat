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
 * Tests for the LoginUser class.
 *
 * Uses the non-dialog validateLogin helper so tests run headlessly
 * without prompting for JOptionPane input.
 *
 * @author RC_Student_lab
 */
public class LoginUserTest {

    private LoginUser loginUser;

    public LoginUserTest() {
    }

    @BeforeAll
    public static void setUpClass() {
    }

    @AfterAll
    public static void tearDownClass() {
    }

    @BeforeEach
    public void setUp() {
        loginUser = new LoginUser();
        loginUser.SetUserDetails(
                "Kyle",
                "Smith",
                "Ch&&sec@ke99!",
                "kyl_1"
        );
    }

    @AfterEach
    public void tearDown() {
        loginUser = null;
    }

    // ============================================================
    // SUCCESSFUL LOGIN TESTS
    // ============================================================

    @Test
    @DisplayName("Login success with correct username and password")
    public void testLoginSuccess() {
        assertTrue(loginUser.validateLogin("kyl_1", "Ch&&sec@ke99!"),
                "Correct credentials should return true");
    }

    @Test
    @DisplayName("Login success is case-sensitive for username")
    public void testLoginUsernameCaseSensitive() {
        assertFalse(loginUser.validateLogin("KYL_1", "Ch&&sec@ke99!"),
                "Username should be case-sensitive");
    }

    @Test
    @DisplayName("Login success is case-sensitive for password")
    public void testLoginPasswordCaseSensitive() {
        assertFalse(loginUser.validateLogin("kyl_1", "ch&&sec@ke99!"),
                "Password should be case-sensitive");
    }

    // ============================================================
    // FAILED LOGIN TESTS
    // ============================================================

    @Test
    @DisplayName("Login fails with wrong password")
    public void testLoginWrongPassword() {
        assertFalse(loginUser.validateLogin("kyl_1", "wrongpass"),
                "Wrong password should return false");
    }

    @Test
    @DisplayName("Login fails with wrong username")
    public void testLoginWrongUsername() {
        assertFalse(loginUser.validateLogin("wrong_user", "Ch&&sec@ke99!"),
                "Wrong username should return false");
    }

    @Test
    @DisplayName("Login fails with both wrong")
    public void testLoginBothWrong() {
        assertFalse(loginUser.validateLogin("wrong_user", "wrongpass"),
                "Both wrong should return false");
    }

    @Test
    @DisplayName("Login fails with empty username")
    public void testLoginEmptyUsername() {
        assertFalse(loginUser.validateLogin("", "Ch&&sec@ke99!"),
                "Empty username should return false");
    }

    @Test
    @DisplayName("Login fails with empty password")
    public void testLoginEmptyPassword() {
        assertFalse(loginUser.validateLogin("kyl_1", ""),
                "Empty password should return false");
    }

    @Test
    @DisplayName("Login fails with null username")
    public void testLoginNullUsername() {
        assertFalse(loginUser.validateLogin(null, "Ch&&sec@ke99!"),
                "Null username should return false");
    }

    @Test
    @DisplayName("Login fails with null password")
    public void testLoginNullPassword() {
        assertFalse(loginUser.validateLogin("kyl_1", null),
                "Null password should return false");
    }

    @Test
    @DisplayName("Login fails when no user is registered")
    public void testLoginNoRegisteredUser() {
        LoginUser fresh = new LoginUser();
        assertFalse(fresh.validateLogin("kyl_1", "Ch&&sec@ke99!"),
                "No registered user should fail login");
    }

    // ============================================================
    // SET USER DETAILS TESTS
    // ============================================================

    @Test
    @DisplayName("SetUserDetails stores all details correctly")
    public void testSetUserDetails() {
        LoginUser lu = new LoginUser();
        lu.SetUserDetails("Angela", "Ndlovu", "Pass@123", "ang_1");

        assertEquals("Angela", lu.Name, "Name should be stored");
        assertEquals("Ndlovu", lu.LastName, "LastName should be stored");
        assertTrue(lu.validateLogin("ang_1", "Pass@123"),
                "Stored credentials should validate");
    }
}