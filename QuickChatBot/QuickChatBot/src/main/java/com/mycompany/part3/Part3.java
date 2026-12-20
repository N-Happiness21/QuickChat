/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.part3;

import java.io.IOException;
import javax.swing.JOptionPane;

/**
 *
 * @author RC_Student_lab
 */
package com.mycompany.part3;

import java.io.IOException;
import javax.swing.JOptionPane;

public class Part3 {

    public String Username;
    public String Password;
    public String Cellphone;
    public String Name;
    public String LastName;

    private boolean isLoggedin = false;
    private final int MaxMessages = 100;
    private message[] sentmessages = new message[MaxMessages];
    private int MessageCount = 0;
    private message[] disregardMessages = new message[MaxMessages];
    private message[] storedMessages = new message[MaxMessages];
    private String[] messagehashes = new String[MaxMessages];
    private String[] messageIDs = new String[MaxMessages];
    private int disregardCount = 0;
    private int storedCount = 0;

    // ---- Validation helpers (no dialogs, testable) ----

    public boolean isValidUsername(String u) {
        return u != null && u.contains("_") && u.length() <= 5;
    }

    public boolean isValidPassword(String p) {
        if (p == null || p.length() < 8) return false;
        boolean upper = false, digit = false, special = false;
        String specials = "~`!@#$%^&*()_+=<>?/{}[];:'\",.";
        for (char ch : p.toCharArray()) {
            if (Character.isUpperCase(ch)) upper = true;
            if (Character.isDigit(ch)) digit = true;
            if (specials.contains(String.valueOf(ch))) special = true;
        }
        return upper && digit && special;
    }

    public boolean isValidCellphone(String c) {
        if (c == null) return false;
        return c.matches("\\+27\\d{9}") || c.matches("0\\d{9}");
    }

    // ---- Dialog-driven methods ----

    public String CheckUserName() {
        if (isValidUsername(Username)) {
            JOptionPane.showMessageDialog(null, "Username successfully captured");
        } else {
            JOptionPane.showMessageDialog(null,
                    "Username does not meet requirements. Please ensure that your username contains an underscore and is no more than five characters in length");
            Username = JOptionPane.showInputDialog("Enter Username");
            return CheckUserName();
        }
        return Username;
    }

    public boolean checkPassword() {
        if (isValidPassword(Password)) {
            JOptionPane.showMessageDialog(null, "Password successfully captured");
            return true;
        }
        JOptionPane.showMessageDialog(null,
                "Password is incorrect. Please ensure that your password has an Uppercase, a Digit, a Special Character and is at least eight characters long");
        Password = JOptionPane.showInputDialog("Enter Password");
        return checkPassword();
    }

    public String checkCellphoneNumber() {
        if (isValidCellphone(Cellphone)) {
            JOptionPane.showMessageDialog(null, "Cellphone number successfully captured");
            return "Cell number successfully captured";
        }
        JOptionPane.showMessageDialog(null,
                "Cellphone is invalid. Cellphone must match either:\n- International format: +27 followed by 9 digits\n- Local format: 0 followed by 9 digits");
        return "Cell number is incorrectly formatted or does not contain any international or local code";
    }

    public void RegisterUser() {
        Username = JOptionPane.showInputDialog("Enter Username");
        CheckUserName();
        Password = JOptionPane.showInputDialog("Enter Password");
        checkPassword();
        Name = JOptionPane.showInputDialog("Enter Name");
        LastName = JOptionPane.showInputDialog("Enter Last Name");
        Cellphone = JOptionPane.showInputDialog("Enter Cellphone number");
        checkCellphoneNumber();
    }

    // ---- Main app loop ----

    public void RunApp() throws IOException {
        LoginUser log_in = new LoginUser();
        log_in.SetUserDetails(Name, LastName, Password, Username);
        isLoggedin = log_in.loginuser(Username, Password);

        if (isLoggedin) {
            JOptionPane.showMessageDialog(null, "Welcome to QuickChat");
            int option;
            do {
                option = Integer.parseInt(JOptionPane.showInputDialog("""
                        Choose 1 option:
                        1) Send Messages
                        2) View Sent Messages
                        3) Display Sender and Recipient Messages
                        4) View Longest Sent Message
                        5) Search by Message ID
                        6) Search by Recipient
                        7) Delete message by Hash
                        8) Report All Sent Messages
                        9) Quit"""));
                switch (option) {
                    case 1 -> SendMessages();
                    case 2 -> ViewSentMessages();
                    case 3 -> DisplaySenderandRecipientMessages();
                    case 4 -> ShowLongestMessage();
                    case 5 -> SearchByMessageID();
                    case 6 -> SearchByRecipient();
                    case 7 -> DeleteByHash();
                    case 8 -> ShowFullReport();
                    case 9 -> JOptionPane.showMessageDialog(null, "Goodbye");
                    default -> JOptionPane.showMessageDialog(null,
                            "Invalid option. Please choose between option 1 to 9");
                }
            } while (option != 9);
        }
    }

    private void SendMessages() throws IOException {
        int total = Integer.parseInt(JOptionPane.showInputDialog("How many messages would you like to send?"));
        for (int i = 0; i < total; i++) {
            if (MessageCount >= MaxMessages) {
                JOptionPane.showMessageDialog(null, "Maximum message limit reached");
                break;
            }
            message msg = new message();
            int action = msg.compose();
            if (action == 0) {
                sentmessages[MessageCount] = msg;
                messageIDs[MessageCount] = msg.getMessageID();
                messagehashes[MessageCount] = msg.getMessageHash();
                MessageCount++;
            } else if (action == 1) {
                disregardMessages[disregardCount++] = msg;
            } else if (action == 2) {
                storedMessages[storedCount++] = msg;
            }
        }
        JOptionPane.showMessageDialog(null, "Total number of messages sent: " + MessageCount);
    }

    private void DisplaySenderandRecipientMessages() {
        if (MessageCount == 0) {
            JOptionPane.showMessageDialog(null, "No messages sent yet.");
            return;
        }
        for (int i = 0; i < MessageCount; i++) {
            JOptionPane.showMessageDialog(null,
                    "Sender: " + Name + " " + LastName +
                    "\nRecipient: " + sentmessages[i].getRecipient());
        }
    }

    private void ViewSentMessages() {
        if (MessageCount == 0) {
            JOptionPane.showMessageDialog(null, "No messages sent yet.");
            return;
        }
        for (int i = 0; i < MessageCount; i++) {
            JOptionPane.showMessageDialog(null,
                    "Sender: " + Name + " " + LastName +
                    "\nRecipient: " + sentmessages[i].getRecipient() +
                    "\nMessage ID: " + sentmessages[i].getMessageID() +
                    "\nMessage Hash: " + sentmessages[i].getMessageHash() +
                    "\nMessage: " + sentmessages[i].getMessageContent());
        }
    }

    private void ShowLongestMessage() {
        if (MessageCount == 0) {
            JOptionPane.showMessageDialog(null, "No messages sent yet.");
            return;
        }
        int maxIndex = 0;
        for (int i = 1; i < MessageCount; i++) {
            if (sentmessages[i].getMessageContent().length() >
                sentmessages[maxIndex].getMessageContent().length()) {
                maxIndex = i;
            }
        }
        JOptionPane.showMessageDialog(null,
                "Longest Message:\nRecipient: " + sentmessages[maxIndex].getRecipient() +
                "\nMessage: " + sentmessages[maxIndex].getMessageContent());
    }

    void SearchByMessageID() {
        String id = JOptionPane.showInputDialog("Enter Message ID:");
        for (int i = 0; i < MessageCount; i++) {
            if (sentmessages[i].getMessageID().equals(id)) {
                JOptionPane.showMessageDialog(null,
                        "Recipient: " + sentmessages[i].getRecipient() +
                        "\nMessage: " + sentmessages[i].getMessageContent());
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Message ID not found.");
    }

    void SearchByRecipient() {
        String recipient = JOptionPane.showInputDialog("Enter the recipient's number");
        boolean found = false;
        for (int i = 0; i < MessageCount; i++) {
            if (sentmessages[i].getRecipient().equals(recipient)) {
                JOptionPane.showMessageDialog(null,
                        "Message: " + sentmessages[i].getMessageContent());
                found = true;
            }
        }
        if (!found) {
            JOptionPane.showMessageDialog(null, "No messages found for that recipient.");
        }
    }

    private void DeleteByHash() {
        String hash = JOptionPane.showInputDialog("Enter message hash to delete:");
        for (int i = 0; i < MessageCount; i++) {
            if (messagehashes[i].equals(hash)) {
                for (int n = i; n < MessageCount - 1; n++) {
                    sentmessages[n] = sentmessages[n + 1];
                    messagehashes[n] = messagehashes[n + 1];
                    messageIDs[n] = messageIDs[n + 1];
                }
                sentmessages[MessageCount - 1] = null;
                messagehashes[MessageCount - 1] = null;
                messageIDs[MessageCount - 1] = null;
                MessageCount--;
                JOptionPane.showMessageDialog(null, "Message successfully deleted");
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Hash not found.");
    }

    private void ShowFullReport() {
        if (MessageCount == 0) {
            JOptionPane.showMessageDialog(null, "No messages sent yet.");
            return;
        }
        StringBuilder report = new StringBuilder("Sent Messages:\n");
        for (int i = 0; i < MessageCount; i++) {
            report.append("Message ").append(i + 1).append(":\n")
                  .append("Recipient: ").append(sentmessages[i].getRecipient()).append("\n")
                  .append("Content: ").append(sentmessages[i].getMessageContent()).append("\n")
                  .append("Hash: ").append(sentmessages[i].getMessageHash()).append("\n\n");
        }
        JOptionPane.showMessageDialog(null, report.toString());
    }

    public static void main(String[] args) throws IOException {
        Part3 app = new Part3();
        app.RegisterUser();
        app.RunApp();
    }
}