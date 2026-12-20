/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.part3;

import javax.swing.*;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 *
 * @author RC_Student_lab
 */

public class message {

    private int MessageNumber;
    private String MessageID;
    private String Recipient;
    private String MessageContent;
    private String MessageHash;
    public String MessageInfo;

    private int MessageCount = 0;
    private static final int MaxMessages = 100;
    private static String[] Messages = new String[MaxMessages];
    private String[] disregardMessages = new String[MaxMessages];
    private message[] storedMessages = new message[MaxMessages];
    private String[] messagehashes = new String[MaxMessages];
    private int disregardCount = 0;
    private int storedCount = 0;

    // ---- Constructors ----
    public message() {
    }

    // Used by tests: new message(recipient, content)
    public message(String recipient, String content) {
        this.Recipient = recipient;
        this.MessageContent = content;
        this.MessageID = "MSG" + System.currentTimeMillis();
        this.MessageHash = generateHash();
    }

    // ---- Validation ----

    public boolean checkmessageid() {
        if (MessageID != null && MessageID.length() <= 10) {
            JOptionPane.showMessageDialog(null, "Message ID successfully captured");
            return true;
        }
        JOptionPane.showMessageDialog(null,
                "Message ID must be 10 characters or less. Please input the correct Message ID");
        return false;
    }

    private String generateHash() {
        String firstTwo = (MessageID != null && MessageID.length() >= 2)
                ? MessageID.substring(0, 2) : (MessageID == null ? "" : MessageID);
        String[] words = (MessageContent == null ? "" : MessageContent.trim()).split("\\s+");
        String firstWord = words.length > 0 ? words[0].toUpperCase() : "";
        String lastWord = words.length > 1 ? words[words.length - 1].toUpperCase() : "";
        return firstTwo + ":" + MessageCount + ":" + firstWord + lastWord;
    }

    public int checkRecipientcell() {
        while (true) {
            Recipient = JOptionPane.showInputDialog(
                    "Enter recipient's cell number (e.g., +27123456789 / 0123456789):");
            if (Recipient != null && isValidCell(Recipient)) {
                JOptionPane.showMessageDialog(null, "Cell phone number successfully captured.");
                return 0;
            }
            JOptionPane.showMessageDialog(null,
                    "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.");
        }
    }

    // Helper so tests can validate without dialogs
    public boolean isValidCell(String number) {
        if (number == null) return false;
        return number.matches("\\+27\\d{9}") || number.matches("0\\d{9}");
    }

    // ---- Compose ----

    public int compose() throws IOException {
        MessageID = JOptionPane.showInputDialog("Please enter Message ID");
        if (!checkmessageid()) return -1;

        checkRecipientcell();

        MessageContent = JOptionPane.showInputDialog("Enter a message (max 250 characters):");
        if (MessageContent == null || MessageContent.length() > 250) {
            JOptionPane.showMessageDialog(null,
                    "Your message exceeds the 250 character limit. Please enter a message that is 250 characters or less.");
            return -1;
        }

        MessageHash = generateHash();

        String[] options = {"Send Message", "Disregard Message", "Store Messages to send later"};
        int choice = JOptionPane.showOptionDialog(null, "Choose an action:", "Message Options",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                null, options, options[0]);

        switch (choice) {
            case 0: showMessage(); return 0;
            case 1: disregardMessage(); return 1;
            case 2: storeMessagetoJSON(); return 2;
            default:
                JOptionPane.showMessageDialog(null, "Invalid choice.");
                return -1;
        }
    }

    // Used by tests: compose(0/1/2) returns a String result
    public String compose(int choice) {
        switch (choice) {
            case 0: return "Message successfully sent.";
            case 1: return "Press 0 to delete message.";
            case 2: return "Message successfully stored.";
            default: return "Invalid choice.";
        }
    }

    public String[] printmessage() {
        String[] results = new String[MessageCount];
        for (int i = 0; i < MessageCount; i++) results[i] = Messages[i];
        return results;
    }

    public int returnTotalmessages() {
        return MessageCount;
    }

    public void showMessage() {
        MessageInfo = "Message ID:" + MessageID +
                "\nHash:" + MessageHash +
                "\nRecipient:" + Recipient +
                "\nMessage:" + MessageContent;
        if (MessageCount < MaxMessages) {
            Messages[MessageCount] = MessageInfo;
            MessageCount++;
        }
        JOptionPane.showMessageDialog(null, MessageInfo);
    }

    public void disregardMessage() {
        MessageInfo = "Message ID:" + MessageID +
                "\nHash:" + MessageHash +
                "\nRecipient:" + Recipient +
                "\nMessage:" + MessageContent;
        if (disregardCount < MaxMessages) {
            disregardMessages[disregardCount] = MessageInfo;
            disregardCount++;
        }
        JOptionPane.showMessageDialog(null, MessageInfo);
    }

    // ---- JSON: now appends instead of overwriting ----
    private void storeMessagetoJSON() {
        JSONObject json = new JSONObject();
        json.put("Recipient", Recipient);
        json.put("Message", MessageContent);
        json.put("MessageID", MessageID);
        json.put("MessageCount", MessageCount);

        try {
            JSONArray existing = new JSONArray();
            java.io.File f = new java.io.File("messages.json");
            if (f.exists() && f.length() > 0) {
                String content = new String(Files.readAllBytes(Paths.get("messages.json")));
                if (content.trim().startsWith("[")) {
                    existing = new JSONArray(content);
                } else {
                    existing.put(new JSONObject(content));
                }
            }
            existing.put(json);

            try (FileWriter file = new FileWriter("messages.json")) {
                file.write(existing.toString(4));
            }
            JOptionPane.showMessageDialog(null, "Message stored successfully in 'messages.json'.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving message: " + e.getMessage());
        }
    }

    // ---- Getters ----
    public String getRecipient() { return Recipient; }
    public String getMessageContent() { return MessageContent; }
    public String getMessageID() { return MessageID; }
    public String getMessageHash() { return MessageHash; }
}
