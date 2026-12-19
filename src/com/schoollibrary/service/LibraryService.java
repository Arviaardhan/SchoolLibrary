package com.schoollibrary.service;

import com.schoollibrary.exception.BorrowLimitExceededException;
import com.schoollibrary.exception.ItemNotAvailableException;
import com.schoollibrary.model.LibraryItem;
import com.schoollibrary.model.LibraryMember;
import com.schoollibrary.model.Loan;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LibraryService {
    private final List<LibraryItem> catalogItems;
    private final List<LibraryMember> members;
    private final List<Loan> loans;

    public LibraryService() {
        // TODO: Siapkan daftar katalog, anggota, dan transaksi di Praktikum
        this.catalogItems = new ArrayList<>();
        this.members = new ArrayList<>();
        this.loans = new ArrayList<>();
    }

    public void addLibraryItem(LibraryItem item) {
        // TODO: Validasi itemId ganda lalu tambah ke katalog di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void registerMember(LibraryMember member) {
        // TODO: Validasi memberId ganda lalu daftarkan anggota di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public List<LibraryItem> getCatalogItems() {
        return Collections.unmodifiableList(catalogItems);
    }

    public List<LibraryMember> getMembers() {
        return Collections.unmodifiableList(members);
    }

    public List<Loan> getLoans() {
        return Collections.unmodifiableList(loans);
    }

    public List<LibraryItem> searchItems(String keyword) {
        // TODO: Implementasikan pencarian koleksi berdasarkan kata kunci di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public int getActiveBorrowedItemCount(LibraryMember member) {
        // TODO: Hitung jumlah item aktif yang dipinjam anggota di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public Loan createLoan(String loanId, LibraryMember member,
                           List<LibraryItem> items, LocalDate loanDate)
            throws BorrowLimitExceededException, ItemNotAvailableException {
        // TODO: Validasi kebijakan, hitung dueDate, dan buat Loan di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public double processLoanReturn(String loanId, LocalDate returnDate) {
        // TODO: Proses pengembalian dan hitung total denda di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public List<Loan> getOverdueLoans(LocalDate currentDate) {
        // TODO: Ambil daftar pinjaman yang melewati jatuh tempo di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void sendOverdueNotifications(LocalDate currentDate) {
        // TODO: Kirim notifikasi keterlambatan lewat Notifiable di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public List<Loan> getMemberLoanHistory(String memberId) {
        // TODO: Ambil riwayat transaksi berdasarkan memberId di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
