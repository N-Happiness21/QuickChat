# QuickChat 

A Java Swing messaging application that allows a user to register, log in, compose messages, and manage sent, stored, and disregarded messages. Messages can be saved to a JSON file for later use.

---

## Overview

This project is the third part of a multi-part assignment. It builds on a registration and login system and adds a full messaging workflow:

- User registration with validation (username, password, cellphone)
- Login with retry loop
- Message composition with validation
- Message actions: Send, Disregard, Store to JSON
- Viewing, searching, deleting, and reporting on sent messages
- Unit tests for validation, login, and message logic

All user interaction is done through `JOptionPane` dialogs.

---

## Project Structure
QuickChat/Part3/src/main/java/com/mycompany/part3/
- Part3.java -- Main application: registration, login, menu, message management
- message.java -- Message model: ID, recipient, content, hash, JSON storage
- LoginUser.java -- Login logic with retry loop and testable helper

QuickChat/Part3/src/test/java/com/mycompany/part3/
- Part3Test.java -- JUnit 5 tests for registration/validation
- messageTest.java -- JUnit 5 tests for message compose, hash, recipient
- LoginUserTest.java -- JUnit 5 tests for login validation


---

## Classes

### `Part3` (Main Application)

Entry point of the program. Handles:

- **Registration** (`RegisterUser`) — prompts for username, password, name, surname, cellphone
- **Validation** (non-dialog helpers, testable)
  - `isValidUsername(String)` — must contain `_` and be ≤ 5 characters
  - `isValidPassword(String)` — ≥ 8 chars, uppercase, digit, special character
  - `isValidCellphone(String)` — SA format: `+27` + 9 digits, or `0` + 9 digits
- **Login** — delegates to `LoginUser`
- **Main menu** (after successful login):

| Option | Action |
|---|---|
| 1 | Send Messages |
| 2 | View Sent Messages |
| 3 | Display Sender and Recipient Messages |
| 4 | View Longest Sent Message |
| 5 | Search by Message ID |
| 6 | Search by Recipient |
| 7 | Delete Message by Hash |
| 8 | Report All Sent Messages |
| 9 | Quit |

- **Message storage** — parallel arrays for sent messages, message IDs, hashes, plus arrays for disregarded and stored messages (max 100 each).

### `message` (Message Model)

Represents a single message and its lifecycle.

| Field | Purpose |
|---|---|
| `MessageID` | User-entered ID (≤ 10 characters) |
| `Recipient` | Cellphone number (SA format) |
| `MessageContent` | Message text (≤ 250 characters) |
| `MessageHash` | Auto-generated hash: `firstTwoOfID:MessageCount:FIRSTWORDLASTWORD` |
| `MessageCount` | Running count of sent messages |

**Key methods:**

- `compose()` — full message creation flow; returns `0` (send), `1` (disregard), `2` (store), or `-1` (invalid)
- `compose(int)` — testable overload returning a result string
- `checkmessageid()` — validates ID length
- `checkRecipientcell()` — loops until a valid SA number is entered
- `generateHash()` — builds the hash string
- `isValidCell(String)` — non-dialog cellphone validator (testable)
- `showMessage()` — displays and stores a sent message
- `disregardMessage()` — records a disregarded message
- `storeMessagetoJSON()` — appends the message to `messages.json`
- Getters: `getRecipient()`, `getMessageContent()`, `getMessageID()`, `getMessageHash()`

### `LoginUser`

Handles login with a `while(true)` retry loop.

- `SetUserDetails(...)` — stores registered name, surname, password, username
- `validateLogin(String, String)` — non-dialog credential check (testable)
- `loginuser(...)` — prompts for credentials until they match, then returns `true`

---

## Message Hash Format

The hash is generated as:
<first 2 chars of MessageID>:<MessageCount>:<FIRSTWORD><LASTWORD>

**Example:**

| Input | Hash |
|---|---|
| ID `12`, Content `"Hello world"`, Count `0` | `12:0:HELLOWORLD` |
| ID `AB`, Content `"HITONIGHT"`, Count `0` | `AB:0:HITONIGHT` |

---

## JSON Storage

When the user chooses **Store Messages to send later**, the message is appended to `messages.json` as a JSON array:

```json
[
    {
        "Recipient": "+27736567697",
        "Message": "hello",
        "MessageID": "1234",
        "MessageCount": 0
    }
]
```

## Validation Rules
### Username
- Must contain an underscore _
- Must be 5 characters or fewer
  
### Password
- At least 8 characters
- At least one uppercase letter
- At least one digit
- At least one special character `(~!@#$%^&*()_+=<>?/{}[];:'",.)`

### Cellphone
- International `+27` followed by 9 digits (13 chars total)
- Local: 0 followed by 9 digits (10 chars total)

### Message
- Message ID: 10 characters or fewer
- Content: 250 characters or fewer

## Running the Application
1. Open the project in NetBeans (or any IDE with Java support).
2. Ensure the org.json library is on the classpath (needed for message.java).
3. Run Part3.java (the main method).
4. Follow the JOptionPane prompts:
   - Register → validate username, password, cellphone
   - Log in
   - Choose from the menu

## Running the tests
The project uses JUnit 5
In NetBeans: right-click project -> Test
Or with Maven: mvn test

## Author

**Ntokozo Happiness Tshabalala** 

  



