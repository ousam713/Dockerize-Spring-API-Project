package com.app.library.model;

import java.time.LocalDate;

public class Member {

    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private LocalDate startDte;
    private LocalDate endDate;

    public Member() {
        // Default constructor
    }

    public Member(String name, String email, String phoneNumber , LocalDate startDte, LocalDate endDate) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.startDte = startDte;
        this.endDate = endDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDate getStartDte() {
        return startDte;
    }

    public void setStartDte(LocalDate startDte) {
        this.startDte = startDte;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    @Override
    public String toString() {
        return "Member{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", startDte=" + startDte +
                ", endDate=" + endDate +
                '}';
    }

}
