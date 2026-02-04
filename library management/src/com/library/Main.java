package com.library;

import com.library.model.Book;
import com.library.model.Member;
import com.library.model.Loan;
import com.library.service.Library;


import java.util.List;
import java.util.Scanner;

public class Main {
    private static Library library = new Library();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        initializeData();

        System.out.println("===Welcome to Library Management System ===");
        
        // interactive console for user 
        while (true) {
            printMenu();
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        addBook();
                        break;
                    case "2":
                        registerMember();
                        break;
                    case "3":
                        checkoutBook();
                        break;
                    case "4":
                        returnBook();
                        break;
                    case "5":
                        checkFines();
                        break;
                    case "6":
                        viewBorrowingHistory();
                        break;
                    case "7":
                        listAvailableBooks();
                        break;
                    case "8":
                        System.out.println("Exiting... Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("---------------------------");
        System.out.println("1. Add Book");
        System.out.println("2. Register Member");
        System.out.println("3. Checkout Book");
        System.out.println("4. Return Book");
        System.out.println("5. Check Fines");
        System.out.println("6. View Borrowing History");
        System.out.println("7. List Available Books");
        System.out.println("8. Exit");
        System.out.println("---------------------------");
    }

    private static void initializeData() {
        library.addBook(new Book("978-0134685991", "Effective Java", "Joshua Bloch"));
        library.addBook(new Book("978-0132350884", "Clean Code", "Robert C. Martin"));
        library.addBook(new Book("978-0201633610", "Design Patterns", "Erich Gamma"));
        library.registerMember(new Member("M001", "Alice"));
        library.registerMember(new Member("M002", "Bob"));
        System.out.println("System initialized with sample data.");
    }

    private static void addBook() {
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Author: ");
        String author = scanner.nextLine();
        
        library.addBook(new Book(isbn, title, author));
        System.out.println("Book added successfully.");
    }

    private static void registerMember() {
        System.out.print("Enter Member ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        
        library.registerMember(new Member(id, name));
        System.out.println("Member registered successfully.");
    }

    private static void checkoutBook() throws Exception {
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();
        System.out.print("Enter Book ISBN: ");
        String isbn = scanner.nextLine();
        
        library.checkoutBook(memberId, isbn);
        System.out.println("Book checked out successfully.");
    }

    private static void returnBook() throws Exception {
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();
        System.out.print("Enter Book ISBN: ");
        String isbn = scanner.nextLine();
        
        library.returnBook(memberId, isbn);
        System.out.println("Book returned successfully.");
    }

    private static void checkFines() throws Exception {
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();
        double fine = library.calculateFine(memberId);
        System.out.println("Current Fine Balance: $" + fine);
    }

    private static void viewBorrowingHistory() throws Exception {
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();
        List<Loan> history = library.getMemberBorrowingHistory(memberId);
        
        if (history.isEmpty()) {
            System.out.println("No borrowing history found.");
        } else {
            System.out.println("Borrowing History:");
            for (Loan loan : history) {
                System.out.println("- " + loan.getBook().getTitle() + 
                                   " (Checked out: " + loan.getCheckoutDate() + 
                                   ", Returned: " + (loan.getReturnDate() == null ? "Not yet" : loan.getReturnDate()) + ")");
            }
        }
    }

    private static void listAvailableBooks() {
        List<Book> books = library.getAvailableBooks();
        if (books.isEmpty()) {
            System.out.println("No books available.");
        } else {
            System.out.println("Available Books:");
            for (Book b : books) {
                System.out.println("- [" + b.getIsbn() + "] " + b.getTitle() + " by " + b.getAuthor());
            }
        }
    }
}
