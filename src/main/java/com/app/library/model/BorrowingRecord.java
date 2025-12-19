package com.app.library.model;

import java.time.LocalDate;

public class BorrowingRecord {

    private Long id;
    private Book book;
    private Member member;
    private LocalDate borrowingDate;
    private LocalDate returnDate;
    private LocalDate dueDate;

    public BorrowingRecord() {
        // Default constructor
    }

    public BorrowingRecord(Book book, Member member, LocalDate borrowingDate, LocalDate dueDate) {
        this.book = book;
        this.member = member;
        this.borrowingDate = borrowingDate;
        this.dueDate = dueDate;
    }
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public LocalDate getBorrowingDate() {
        return borrowingDate;
    }

    public void setBorrowingDate(LocalDate borrowingDate) {
        this.borrowingDate = borrowingDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    @Override
    public String toString() {
        return "BorrowingRecord{" +
                "id=" + id +
                ", book=" + book +
                ", member=" + member +
                ", borrowingDate=" + borrowingDate +
                ", returnDate=" + returnDate +
                ", dueDate=" + dueDate +
                '}';
    }
}
