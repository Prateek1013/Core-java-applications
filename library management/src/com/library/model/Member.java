package com.library.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Member {
    private String memberId;
    private String name;
    private List<Loan> borrowedBooks;
    private List<Loan> borrowingHistory;
    private double fineBalance;

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
        this.borrowingHistory = new ArrayList<>();
        this.fineBalance = 0.0;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public List<Loan> getBorrowedBooks() {
        return borrowedBooks;
    }

    public List<Loan> getBorrowingHistory() {
        return borrowingHistory;
    }

    public double getFineBalance() {
        return fineBalance;
    }

    public void addFine(double amount) {
        this.fineBalance += amount;
    }

    public void payFine(double amount) {
        if (amount >= fineBalance) {
             this.fineBalance = 0; 
        } else {
            this.fineBalance -= amount;
        }
    }

    public void borrowBook(Loan loan) {
        borrowedBooks.add(loan);
        borrowingHistory.add(loan);
    }

    public void returnBook(Loan loan) {
        borrowedBooks.remove(loan);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Member member = (Member) o;
        return Objects.equals(memberId, member.memberId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(memberId);
    }

    @Override
    public String toString() {
        return "Member{" +
                "memberId='" + memberId + '\'' +
                ", name='" + name + '\'' +
                ", borrowedBooksCount=" + borrowedBooks.size() +
                ", historyCount=" + borrowingHistory.size() +
                ", fineBalance=" + fineBalance +
                '}';
    }
}
