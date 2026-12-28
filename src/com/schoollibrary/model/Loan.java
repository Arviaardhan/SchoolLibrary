package com.schoollibrary.model;

import com.schoollibrary.exception.BorrowLimitExceededException;
import com.schoollibrary.exception.ItemNotAvailableException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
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
        if (loanId == null || loanId.trim().isEmpty()) {
            throw new IllegalArgumentException("ID transaksi peminjaman tidak boleh kosong.");
        }
        if (member == null) {
            throw new IllegalArgumentException("Anggota peminjam tidak boleh null.");
        }
        if (loanDate == null || dueDate == null) {
            throw new IllegalArgumentException("Tanggal pinjam dan jatuh tempo tidak boleh null.");
        }
        if (dueDate.isBefore(loanDate)) {
            throw new IllegalArgumentException("Tanggal jatuh tempo tidak boleh sebelum tanggal pinjam.");
        }
        this.loanId = loanId.trim();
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
        if (item == null) {
            throw new IllegalArgumentException("Koleksi yang dipinjam tidak boleh null.");
        }
        if (loanStatus == LoanStatus.RETURNED) {
            throw new IllegalStateException("Tidak dapat menambah koleksi ke transaksi yang sudah dikembalikan.");
        }
        int limit = member.getBorrowingPolicy().getMaximumBorrowLimit();
        if (borrowedItems.size() + 1 > limit) {
            throw new BorrowLimitExceededException(
                    "Jumlah koleksi melebihi batas maksimum peminjaman (" + limit + " item).",
                    borrowedItems.size() + 1,
                    limit);
        }
        if (!item.isAvailable()) {
            throw new ItemNotAvailableException(
                    "Koleksi dengan ID '" + item.getItemId() + "' (" + item.getTitle() + ") sedang tidak tersedia.",
                    item.getItemId());
        }
        borrowedItems.add(item);
        item.setAvailabilityStatus(false);
    }

    public void processReturn(LocalDate actualReturnDate) {
        if (loanStatus == LoanStatus.RETURNED) {
            throw new IllegalStateException("Transaksi '" + loanId + "' sudah dikembalikan sebelumnya.");
        }
        if (actualReturnDate == null) {
            throw new IllegalArgumentException("Tanggal pengembalian tidak boleh null.");
        }
        if (actualReturnDate.isBefore(loanDate)) {
            throw new IllegalArgumentException(
                    "Tanggal pengembalian (" + actualReturnDate + ") tidak boleh sebelum tanggal pinjam (" + loanDate + ").");
        }
        this.returnDate = actualReturnDate;
        for (LibraryItem item : borrowedItems) {
            item.setAvailabilityStatus(true);
        }
        this.loanStatus = LoanStatus.RETURNED;
    }

    public long calculateLateDays(LocalDate referenceDate) {
        if (referenceDate == null) {
            throw new IllegalArgumentException("Tanggal referensi tidak boleh null.");
        }
        if (referenceDate.isAfter(dueDate)) {
            return ChronoUnit.DAYS.between(dueDate, referenceDate);
        }
        return 0;
    }

    public double calculateTotalFine() {
        LocalDate referenceDate = (returnDate != null) ? returnDate : LocalDate.now();
        long lateDays = calculateLateDays(referenceDate);
        if (lateDays <= 0) {
            return 0.0;
        }
        double finePerItem = member.getBorrowingPolicy().calculateFine(lateDays);
        return finePerItem * borrowedItems.size();
    }

    public boolean isOverdue(LocalDate referenceDate) {
        if (referenceDate == null) {
            throw new IllegalArgumentException("Tanggal referensi tidak boleh null.");
        }
        if (loanStatus == LoanStatus.RETURNED) {
            return false;
        }
        if (referenceDate.isAfter(dueDate)) {
            this.loanStatus = LoanStatus.OVERDUE;
            return true;
        }
        return false;
    }
}
