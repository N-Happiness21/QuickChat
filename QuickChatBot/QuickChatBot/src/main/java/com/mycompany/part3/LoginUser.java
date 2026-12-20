/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.part3;

import javax.swing.JOptionPane;

/**
 * Handles user login.
 *
 * The login flow prompts the user repeatedly via JOptionPane until the
 * entered credentials match the registered ones. A non-dialog helper
 * (validateLogin) is also provided so the login logic can be unit-tested
 * without UI interaction.
 *
 * @author RC_Student_lab
 */
public class LoginUser {

    public String Name;
    public String LastName;
    private String Password;
    private String Username;
    private String InputUsername;
    private String InputPassword;
    public String registeredPassword;
    public String registeredUsername;

    // ============================================================
    // SETUP
    // ============================================================

    /**
     * Stores the registered user's details so login can compare against them.
     *
     * @param Name     first name
     * @param LastName surname
     * @param Password registered password
     * @param Username registered username
     */
    public void SetUserDetails(String Name, String LastName, String Password, String Username) {
        this.Name = Name;
        this.LastName = LastName;
        this.registeredPassword = Password;
        this.registeredUsername = Username;
    }

    // ============================================================
    // TESTABLE LOGIN CHECK (no dialogs)
    // ============================================================

    /**
     * Checks whether the supplied credentials match the registered ones.
     * Does not show any dialogs — safe to call from unit tests.
     *
     * @param inputUsername username entered by the user
     * @param inputPassword password entered by the user
     * @return true if both match the registered details, false otherwise
     */
    public boolean validateLogin(String inputUsername, String inputPassword) {
        if (inputUsername == null || inputPassword == null) {
            return false;
        }
        if (registeredUsername == null || registeredPassword == null) {
            return false;
        }
        return inputUsername.equals(registeredUsername)
                && inputPassword.equals(registeredPassword);
    }

    // ============================================================
    // DIALOG-DRIVEN LOGIN
    // ============================================================

    /**
     * Prompts the user for username and password until the correct
     * credentials are entered. Shows a success message and returns true
     * on success.
     *
     * @param registeredUsername the username the user registered with
     * @param registeredPassword the password the user registered with
     * @return true when login succeeds
     */
    public boolean loginuser(String registeredUsername, String registeredPassword) {
        // Keep the stored values in sync in case SetUserDetails wasn't called
        this.registeredUsername = registeredUsername;
        this.registeredPassword = registeredPassword;

        while (true) {
            InputUsername = JOptionPane.showInputDialog("Enter your Username to log in");
            InputPassword = JOptionPane.showInputDialog("Enter your Password to log in");

            if (validateLogin(InputUsername, InputPassword)) {
                JOptionPane.showMessageDialog(null,
                        "Login successful. Welcome, " + Name + " " + LastName + "!");
                return true;
            } else {
                JOptionPane.showMessageDialog(null,
                        "Login Unsuccessful. Invalid Name or Password, please enter the correct details.");
            }
        }
    }
}