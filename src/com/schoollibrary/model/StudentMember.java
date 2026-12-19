package com.schoollibrary.model;

import com.schoollibrary.policy.BorrowingPolicy;
import com.schoollibrary.policy.StudentBorrowingPolicy;

public class StudentMember extends LibraryMember {
    private final String studentNumber;
    private String className;

    public StudentMember(String memberId, String name, String email,
                         String phoneNumber, String studentNumber, String className) {
        super(memberId, name, email, phoneNumber, new StudentBorrowingPolicy());
        // TODO: Validasi NIS dan kelas siswa di Praktikum PBO
        this.studentNumber = studentNumber;
        this.className = className;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    @Override
    public BorrowingPolicy getBorrowingPolicy() {
        return super.getBorrowingPolicy();
    }

    @Override
    public void sendNotification(String message) {
        // TODO: Implementasikan pengiriman notifikasi ke siswa di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
