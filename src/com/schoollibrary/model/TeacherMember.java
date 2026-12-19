package com.schoollibrary.model;

import com.schoollibrary.policy.BorrowingPolicy;
import com.schoollibrary.policy.TeacherBorrowingPolicy;

public class TeacherMember extends LibraryMember {
    private final String employeeNumber;
    private String subject;

    public TeacherMember(String memberId, String name, String email,
                         String phoneNumber, String employeeNumber, String subject) {
        super(memberId, name, email, phoneNumber, new TeacherBorrowingPolicy());
        // TODO: Validasi NIP/NUPTK dan mata pelajaran guru di Praktikum PBO
        this.employeeNumber = employeeNumber;
        this.subject = subject;
    }

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override
    public BorrowingPolicy getBorrowingPolicy() {
        return super.getBorrowingPolicy();
    }

    @Override
    public void sendNotification(String message) {
        // TODO: Implementasikan pengiriman notifikasi ke guru di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
