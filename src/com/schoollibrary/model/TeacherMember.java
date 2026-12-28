package com.schoollibrary.model;

import com.schoollibrary.policy.BorrowingPolicy;
import com.schoollibrary.policy.TeacherBorrowingPolicy;

public class TeacherMember extends LibraryMember {
    private final String employeeNumber;
    private String subject;

    public TeacherMember(String memberId, String name, String email,
                         String phoneNumber, String employeeNumber, String subject) {
        super(memberId, name, email, phoneNumber, new TeacherBorrowingPolicy());
        if (employeeNumber == null || employeeNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("NIP/NUPTK guru tidak boleh kosong.");
        }
        this.employeeNumber = employeeNumber.trim();
        setSubject(subject);
    }

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        if (subject == null || subject.trim().isEmpty()) {
            throw new IllegalArgumentException("Mata pelajaran guru tidak boleh kosong.");
        }
        this.subject = subject.trim();
    }

    @Override
    public BorrowingPolicy getBorrowingPolicy() {
        return super.getBorrowingPolicy();
    }

    @Override
    public void sendNotification(String message) {
        if (message == null || message.trim().isEmpty()) {
            throw new IllegalArgumentException("Pesan notifikasi tidak boleh kosong.");
        }
        System.out.printf("[NOTIFIKASI GURU] Kepada: %s (NIP: %s, Mapel: %s, Email: %s)%n  -> %s%n",
                getMemberName(), employeeNumber, subject, getEmail(), message.trim());
    }
}
