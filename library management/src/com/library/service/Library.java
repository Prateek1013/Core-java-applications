package com.library.service;

import com.library.model.Book;
import com.library.model.Loan;
import com.library.model.Member;
import com.library.exception.BookNotFoundException;
import com.library.exception.MemberNotFoundException;
import com.library.exception.RuleViolationException;

import java.time.LocalDate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Library {
    private Map<String, Book> books;
    private Map<String, Member> members;

    public Library() {
        this.books = new HashMap<>();
        this.members = new HashMap<>();
    }


    public void addBook(Book book) {
        books.put(book.getIsbn(), book);
    }

    public void registerMember(Member member) {
        members.put(member.getMemberId(), member);
    }

    public Book findBook(String isbn) throws BookNotFoundException {
        if (!books.containsKey(isbn)) {
            throw new BookNotFoundException("Book with ISBN " + isbn + " not found.");
        }
        return books.get(isbn);
    }

    public Member findMember(String memberId) throws MemberNotFoundException {
        if (!members.containsKey(memberId)) {
            throw new MemberNotFoundException("Member with ID " + memberId + " not found.");
        }
        return members.get(memberId);
    }


    public void checkoutBook(String memberId, String isbn) throws BookNotFoundException, MemberNotFoundException, RuleViolationException {
        Member member = findMember(memberId);
        Book book = findBook(isbn);


        if (member.getBorrowedBooks().size() >= 3) {
            throw new RuleViolationException("Member has reached the maximum limit of 3 borrowed books.");
        }


        if (member.getFineBalance() > 10.0) {
            throw new RuleViolationException("Member has unpaid fines exceeding $10. Cannot borrow new books.");
        }

        if (!book.isAvailable()) {
            throw new RuleViolationException("Book is currently checked out.");
        }


        Loan loan = new Loan(book, member, LocalDate.now());
        member.borrowBook(loan);
        book.setAvailable(false);
    }

    public void returnBook(String memberId, String isbn) throws BookNotFoundException, MemberNotFoundException, RuleViolationException {
        Member member = findMember(memberId);
        Book book = findBook(isbn);

        Loan loanToReturn = null;
        for (Loan loan : member.getBorrowedBooks()) {
            if (loan.getBook().getIsbn().equals(isbn)) {
                loanToReturn = loan;
                break;
            }
        }

        if (loanToReturn == null) {
             throw new RuleViolationException("This book was not borrowed by member " + member.getName());
        }


        loanToReturn.setReturnDate(LocalDate.now());
        double fine = loanToReturn.calculateFine();
        if (fine > 0) {
            member.addFine(fine);
            System.out.println("Book returned overdue. Fine incurred: $" + fine);
        }

        member.returnBook(loanToReturn);
        book.setAvailable(true);
    }

    public double calculateFine(String memberId) throws MemberNotFoundException {
        Member member = findMember(memberId);
        return member.getFineBalance();
    }


    public List<Book> getAvailableBooks() {
        return books.values().stream()
                .filter(Book::isAvailable)
                .collect(Collectors.toList());
    }

    public List<Loan> getMemberBorrowingHistory(String memberId) throws MemberNotFoundException {
        return findMember(memberId).getBorrowingHistory();
    }
}
