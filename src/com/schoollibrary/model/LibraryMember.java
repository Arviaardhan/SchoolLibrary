package com.schoollibrary.model;

import com.schoollibrary.notification.Notifiable;
import com.schoollibrary.policy.BorrowingPolicy;

public abstract class LibraryMember implements Notifiable {
    private final String memberId;
    protected String name;
    private String email;
    private String phoneNumber;
    protected BorrowingPolicy borrowingPolicy;

    public LibraryMember(String memberId, String name, String email,
                         String phoneNumber, BorrowingPolicy borrowingPolicy) {
        // TODO: Validasi identitas, kontak, dan borrowingPolicy di Praktikum PBO
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.borrowingPolicy = borrowingPolicy;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public BorrowingPolicy getBorrowingPolicy() {
        return borrowingPolicy;
    }

    public void setBorrowingPolicy(BorrowingPolicy policy) {
        this.borrowingPolicy = policy;
    }

    public void updateContact(String email, String phoneNumber) {
        // TODO: Validasi format email dan nomor telepon anggota di Praktikum PBO
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public abstract void sendNotification(String message);
}
