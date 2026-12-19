package com.schoollibrary.policy;

public class TeacherBorrowingPolicy implements BorrowingPolicy {
    public TeacherBorrowingPolicy() {
        // TODO: Inisialisasi aturan peminjaman guru di Praktikum
    }

    @Override
    public int getMaximumBorrowLimit() {
        // TODO: Implementasikan batas pinjam guru di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public int getLoanDurationDays() {
        // TODO: Implementasikan durasi pinjam guru di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public double calculateFine(long lateDays) {
        // TODO: Implementasikan perhitungan denda guru di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
