# Library Management System

A simple, interactive console-based Library Management System built in Java.

## Features
- **Book Management**: Add books to the library inventory.
- **Member Management**: Register new members.
- **Borrowing System**: Checkout and return books with availability tracking.
- **Rules Enforcement**:
  - Max 3 books per member.
  - Fine calculation for overdue books ($0.50/day after 14 days).
  - Borrowing blocked if unpaid fines > $10.
- **Reporting**: View borrowing history and available books.

## Prerequisites
- Java Development Kit (JDK) 8 or higher.

## How to Run

### Running with an IDE
1. Open the project in your preferred IDE (e.g., IntelliJ IDEA, Eclipse, VS Code).
2. Locate the file `src/com/library/Main.java`.
3. Right-click on the file or the class and select **Run 'Main'**.
4. The application will start in the IDE's console window.

### 3. Usage
Once running, follow the on-screen interactive menu:

```text
=== Library Management System ===
---------------------------
1. Add Book
2. Register Member
3. Checkout Book
4. Return Book
5. Check Fines
6. View Borrowing History
7. List Available Books
8. Exit
---------------------------
Enter your choice: 
```

## Running Unit Tests
To run the project's unit tests:

1. Open `src/com/library/test/LibraryTest.java` in your IDE.
2. Run the `main` method of the `LibraryTest` class.
3. Check the console output for "PASS" / "FAIL" results.
