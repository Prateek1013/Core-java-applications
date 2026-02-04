package com.library.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Loan {
    private Book book;
    private Member member;
    private LocalDate checkoutDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private static final double FINE_PER_DAY = 0.50;

    public Loan(Book book, Member member, LocalDate checkoutDate) {
        this.book = book;
        this.member = member;
        this.checkoutDate = checkoutDate;
        this.dueDate = checkoutDate.plusDays(14);
        this.returnDate = null;
    }

    public Book getBook() {
        return book;
    }

    public Member getMember() {
        return member;
    }

    public LocalDate getCheckoutDate() {
        return checkoutDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public boolean isOverdue() {
        return isOverdue(LocalDate.now());
    }

    public boolean isOverdue(LocalDate currentDate) {
        if (returnDate != null) {
            return returnDate.isAfter(dueDate);
        }
        return currentDate.isAfter(dueDate);
    }

    public double calculateFine() {
        return calculateFine(LocalDate.now());
    }

    public double calculateFine(LocalDate calculationDate) {
        LocalDate end = (returnDate != null) ? returnDate : calculationDate;
        if (end.isAfter(dueDate)) {
            long daysOverdue = ChronoUnit.DAYS.between(dueDate, end);
            return daysOverdue * FINE_PER_DAY;
        }
        return 0.0;
    }

    @Override
    public String toString() {
        return "Loan{" +
                "book=" + book.getTitle() +
                ", member=" + member.getName() +
                ", checkoutDate=" + checkoutDate +
                ", dueDate=" + dueDate +
                ", returnDate=" + returnDate +
                '}';
    }
}
