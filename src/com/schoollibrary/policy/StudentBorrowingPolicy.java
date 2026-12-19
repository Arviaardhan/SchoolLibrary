package com.schoollibrary.policy;

public class StudentBorrowingPolicy implements BorrowingPolicy {
    public StudentBorrowingPolicy() {
        // TODO: Inisialisasi aturan peminjaman siswa di Praktikum
    }

    @Override
    public int getMaximumBorrowLimit() {
        // TODO: Implementasikan batas pinjam siswa di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public int getLoanDurationDays() {
        // TODO: Implementasikan durasi pinjam siswa di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public double calculateFine(long lateDays) {
        // TODO: Implementasikan perhitungan denda siswa di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
