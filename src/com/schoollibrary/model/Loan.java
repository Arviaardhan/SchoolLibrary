package com.schoollibrary.model;

import com.schoollibrary.exception.BorrowLimitExceededException;
import com.schoollibrary.exception.ItemNotAvailableException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Loan {
    private final String loanId;
    private final LibraryMember member;
    private final LocalDate loanDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;
    private LoanStatus loanStatus;
    private final List<LibraryItem> borrowedItems;

    public Loan(String loanId, LibraryMember member, LocalDate loanDate, LocalDate dueDate) {
        // TODO: Validasi parameter dan dueDate sesuai policy di Praktikum PBO
        this.loanId = loanId;
        this.member = member;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.loanStatus = LoanStatus.ACTIVE;
        this.borrowedItems = new ArrayList<>();
    }

    public String getLoanId() {
        return loanId;
    }

    public LibraryMember getMember() {
        return member;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public LoanStatus getLoanStatus() {
        return loanStatus;
    }

    public List<LibraryItem> getBorrowedItems() {
        return Collections.unmodifiableList(borrowedItems);
    }

    public void addLoanItem(LibraryItem item)
            throws BorrowLimitExceededException, ItemNotAvailableException {
        // TODO: Cek batas pinjam dan ketersediaan item di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void processReturn(LocalDate actualReturnDate) {
        // TODO: Catat pengembalian dan pulihkan status koleksi di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public long calculateLateDays(LocalDate referenceDate) {
        // TODO: Hitung selisih hari keterlambatan di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public double calculateTotalFine() {
        // TODO: Hitung total denda melalui BorrowingPolicy di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public boolean isOverdue(LocalDate referenceDate) {
        // TODO: Cek apakah pinjaman sudah melewati jatuh tempo di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
