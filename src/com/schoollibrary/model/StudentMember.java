package com.schoollibrary.model;

import com.schoollibrary.policy.BorrowingPolicy;
import com.schoollibrary.policy.StudentBorrowingPolicy;

public class StudentMember extends LibraryMember {
    private final String studentNumber;
    private String className;

    public StudentMember(String memberId, String name, String email,
                         String phoneNumber, String studentNumber, String className) {
        super(memberId, name, email, phoneNumber, new StudentBorrowingPolicy());
        if (studentNumber == null || studentNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("NIS siswa tidak boleh kosong.");
        }
        this.studentNumber = studentNumber.trim();
        setClassName(className);
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        if (className == null || className.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama kelas siswa tidak boleh kosong.");
        }
        this.className = className.trim();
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
        System.out.printf("[NOTIFIKASI SISWA] Kepada: %s (NIS: %s, Kelas: %s, Email: %s)%n  -> %s%n",
                getMemberName(), studentNumber, className, getEmail(), message.trim());
    }
}
