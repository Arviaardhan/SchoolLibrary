package com.schoollibrary.model;

import com.schoollibrary.notification.Notifiable;
import com.schoollibrary.policy.BorrowingPolicy;

public abstract class LibraryMember implements Notifiable {
    private final String memberId;
    protected String name;
    private String email;
    private String phoneNumber;
    protected BorrowingPolicy borrowingPolicy;

    public LibraryMember(String memberId, String name, String email, String phoneNumber, BorrowingPolicy borrowingPolicy) {
        if (memberId == null || memberId.trim().isEmpty()) {
            throw new IllegalArgumentException("ID anggota tidak boleh kosong.");
        }
        if (name == null || name.trim().length() < 2) {
            throw new IllegalArgumentException("Nama anggota minimal 2 karakter.");
        }
        if (borrowingPolicy == null) {
            throw new IllegalArgumentException("Kebijakan peminjaman tidak boleh null.");
        }
        validateEmail(email);
        validatePhoneNumber(phoneNumber);
        this.memberId = memberId.trim();
        this.name = name.trim();
        this.email = email.trim();
        this.phoneNumber = phoneNumber.trim();
        this.borrowingPolicy = borrowingPolicy;
    }

    private void validateEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email tidak boleh kosong.");
        }
        String trimmed = email.trim();
        int atIndex = trimmed.indexOf('@');
        if (atIndex <= 0 || atIndex == trimmed.length() - 1 || trimmed.indexOf('.', atIndex) <= atIndex + 1) {
            throw new IllegalArgumentException("Format email tidak valid (contoh: nama@sekolah.sch.id).");
        }
    }

    private void validatePhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Nomor telepon tidak boleh kosong.");
        }
        String trimmed = phoneNumber.trim();
        if (!trimmed.matches("^\\+?\\d{10,15}$")) {
            throw new IllegalArgumentException("Nomor telepon harus terdiri dari 10-15 digit (boleh diawali '+').");
        }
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
        if (policy == null) {
            throw new IllegalArgumentException("Kebijakan peminjaman tidak boleh null.");
        }
        this.borrowingPolicy = policy;
    }

    public void updateContact(String email, String phoneNumber) {
        validateEmail(email);
        validatePhoneNumber(phoneNumber);
        this.email = email.trim();
        this.phoneNumber = phoneNumber.trim();
    }

    @Override
    public abstract void sendNotification(String message);
}
