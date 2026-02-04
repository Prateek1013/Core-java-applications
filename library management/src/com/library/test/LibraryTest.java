package com.library.test;

import com.library.model.Book;
import com.library.model.Loan;
import com.library.model.Member;
import com.library.service.Library;
import com.library.exception.RuleViolationException;

import java.time.LocalDate;

public class LibraryTest {

    public static void main(String[] args) {
        System.out.println("=== Running Unit Tests ===\n");
        
        int passed = 0;
        int failed = 0;

        if (testFineCalculationWithinDue()) passed++; else failed++;
        if (testFineCalculationOverdue()) passed++; else failed++;
        if (testFineCalculationExactDueDate()) passed++; else failed++;
        if (testFineCalculationReturnDateOverride()) passed++; else failed++;
        if (testMaxBookLimit()) passed++; else failed++;
        
        System.out.println("\n=== Test Summary ===");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }


    // similar to mockito assertEquals
    private static boolean assertEqual(double actual, double expected, String msg) { 
        if (Math.abs(actual - expected) < 0.01) {
            System.out.println("PASS: " + msg);
            return true;
        } else {
            System.out.println("FAIL: " + msg);
            return false;
        }
    }
    



    private static boolean testFineCalculationWithinDue() {
        Book book = new Book("1", "Test Book", "Author");
        Member member = new Member("1", "Test Member");
        LocalDate checkoutDate = LocalDate.now();
        Loan loan = new Loan(book, member, checkoutDate);
        

        LocalDate futureDate = checkoutDate.plusDays(5);
        double fine = loan.calculateFine(futureDate);
        
        return assertEqual(fine, 0.0, "Fine should be 0 within due date");
    }

    private static boolean testFineCalculationOverdue() {
        Book book = new Book("2", "Test Book 2", "Author");
        Member member = new Member("2", "Test Member");
        LocalDate checkoutDate = LocalDate.now();
        Loan loan = new Loan(book, member, checkoutDate);
        

        LocalDate futureDate = checkoutDate.plusDays(20);
        double fine = loan.calculateFine(futureDate);
        

        return assertEqual(fine, 3.0, "Fine should be $3.00 for 6 days overdue");
    }

    private static boolean testFineCalculationExactDueDate() {
        Book book = new Book("3", "Test Book 3", "Author");
        Member member = new Member("3", "Test Member");
        LocalDate checkoutDate = LocalDate.now();
        Loan loan = new Loan(book, member, checkoutDate);
        

        LocalDate futureDate = checkoutDate.plusDays(14);
        double fine = loan.calculateFine(futureDate);
        
        return assertEqual(fine, 0.0, "Fine should be 0 on exact due date");
    }
    
    private static boolean testFineCalculationReturnDateOverride() {
        Book book = new Book("4", "Test Book 4", "Author");
        Member member = new Member("4", "Test Member");
        LocalDate checkoutDate = LocalDate.now();
        Loan loan = new Loan(book, member, checkoutDate);
        

        LocalDate returnDate = checkoutDate.plusDays(20);
        loan.setReturnDate(returnDate);
        

        double fine = loan.calculateFine(checkoutDate.plusDays(100));
        
        return assertEqual(fine, 3.0, "Fine should be fixed based on return date");
    }

    private static boolean testMaxBookLimit() {
        Library library = new Library();
        Member member = new Member("M1", "Test");
        Book b1 = new Book("1", "B1", "A");
        Book b2 = new Book("2", "B2", "A");
        Book b3 = new Book("3", "B3", "A");
        Book b4 = new Book("4", "B4", "A");
        
        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);
        library.addBook(b4);
        library.registerMember(member);
        
        try {
            library.checkoutBook("M1", "1");
            library.checkoutBook("M1", "2");
            library.checkoutBook("M1", "3");
            

            try {
                library.checkoutBook("M1", "4");
                System.err.println("FAIL Max Book Limit - Should have thrown Exception");
                return false;
            } catch (RuleViolationException e) {
                System.out.println("PASS Max Book Limit - Correctly caught overflow");
                return true;
            }
        } catch (Exception e) {
            System.err.println("Unexpected exception: " + e.getMessage());
            return false;
        }
    }
}
