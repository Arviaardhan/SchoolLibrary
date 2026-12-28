package com.schoollibrary.service;

import com.schoollibrary.exception.BorrowLimitExceededException;
import com.schoollibrary.exception.ItemNotAvailableException;
import com.schoollibrary.model.Book;
import com.schoollibrary.model.LibraryItem;
import com.schoollibrary.model.LibraryMember;
import com.schoollibrary.model.Loan;
import com.schoollibrary.model.LoanStatus;
import com.schoollibrary.model.Magazine;
import com.schoollibrary.model.StudentMember;
import com.schoollibrary.model.TeacherMember;
import com.schoollibrary.notification.Notifiable;
import com.schoollibrary.policy.BorrowingPolicy;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LibraryService {
    private final List<LibraryItem> catalogItems;
    private final List<LibraryMember> members;
    private final List<Loan> loans;

    public LibraryService() {
        this.catalogItems = new ArrayList<>();
        this.members = new ArrayList<>();
        this.loans = new ArrayList<>();
    }

    public void initializeDemoData() {
        if (!catalogItems.isEmpty() || !members.isEmpty()) {
            return;
        }

        // Koleksi Buku
        addLibraryItem(new Book("BK-001", "Pemrograman Berorientasi Objek dengan Java", 2023,
                "9786021234567", "Dr. Budi Raharjo", "Informatika Bandung", 420));
        addLibraryItem(new Book("BK-002", "Algoritma dan Struktur Data", 2022,
                "9786027654321", "Rinaldi Munir", "Informatika Bandung", 380));
        addLibraryItem(new Book("BK-003", "Matematika Diskrit untuk SMA", 2024,
                "9789790123456", "Siti Aminah", "Erlangga", 260));
        addLibraryItem(new Book("BK-004", "Fisika Dasar Modern", 2021,
                "9789796543210", "Hendra Gunawan", "Gramedia", 310));

        // Koleksi Majalah
        addLibraryItem(new Magazine("MG-001", "Majalah Sains Remaja", 2025,
                "2085-1234", 42, "Kompas Gramedia"));
        addLibraryItem(new Magazine("MG-002", "Tech & Coding Indonesia", 2026,
                "2460-5678", 18, "Tekno Media"));
        addLibraryItem(new Magazine("MG-003", "National Geographic Junior", 2025,
                "1979-9012", 105, "NG Indonesia"));

        // Anggota Siswa
        StudentMember siswa1 = new StudentMember("ST-001", "Arvia Faustina Ardhan",
                "arvia@sekolah.sch.id", "081234567801", "202551055", "XI IPA 1");
        StudentMember siswa2 = new StudentMember("ST-002", "Wahyu Fakhril Akbar",
                "wahyu@sekolah.sch.id", "081234567802", "202551054", "XI IPA 2");
        registerMember(siswa1);
        registerMember(siswa2);

        // Anggota Guru
        TeacherMember guru1 = new TeacherMember("TC-001", "Dr. Ahmad Abdul Chamid",
                "ahmad.chamid@sekolah.sch.id", "081298765401", "198501012010011001", "Informatika");
        TeacherMember guru2 = new TeacherMember("TC-002", "Ibu Ratna Dewi",
                "ratna.dewi@sekolah.sch.id", "081298765402", "198803152012022002", "Matematika");
        registerMember(guru1);
        registerMember(guru2);

        // Transaksi Demo (1 transaksi sudah terlambat agar fitur notifikasi keterlambatan siap didemokan)
        try {
            LibraryItem demoBook = findItemById("BK-004");
            if (demoBook != null) {
                Loan overdueLoan = new Loan("LN-001", siswa2,
                        LocalDate.now().minusDays(10),
                        LocalDate.now().minusDays(3));
                overdueLoan.addLoanItem(demoBook);
                overdueLoan.isOverdue(LocalDate.now());
                loans.add(overdueLoan);
            }
        } catch (BorrowLimitExceededException | ItemNotAvailableException ignored) {
            // Tidak terjadi pada inisialisasi data demo yang valid
        }
    }

    public void addLibraryItem(LibraryItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Koleksi tidak boleh null.");
        }
        if (findItemById(item.getItemId()) != null) {
            throw new IllegalArgumentException("ID koleksi '" + item.getItemId() + "' sudah terdaftar.");
        }
        catalogItems.add(item);
    }

    public void registerMember(LibraryMember member) {
        if (member == null) {
            throw new IllegalArgumentException("Anggota tidak boleh null.");
        }
        if (findMemberById(member.getMemberId()) != null) {
            throw new IllegalArgumentException("ID anggota '" + member.getMemberId() + "' sudah terdaftar.");
        }
        members.add(member);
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

    public LibraryItem findItemById(String itemId) {
        if (itemId == null || itemId.trim().isEmpty()) {
            return null;
        }
        String target = itemId.trim();
        for (LibraryItem item : catalogItems) {
            if (item.getItemId().equalsIgnoreCase(target)) {
                return item;
            }
        }
        return null;
    }

    public LibraryMember findMemberById(String memberId) {
        if (memberId == null || memberId.trim().isEmpty()) {
            return null;
        }
        String target = memberId.trim();
        for (LibraryMember member : members) {
            if (member.getMemberId().equalsIgnoreCase(target)) {
                return member;
            }
        }
        return null;
    }

    public Loan findLoanById(String loanId) {
        if (loanId == null || loanId.trim().isEmpty()) {
            return null;
        }
        String target = loanId.trim();
        for (Loan loan : loans) {
            if (loan.getLoanId().equalsIgnoreCase(target)) {
                return loan;
            }
        }
        return null;
    }

    public String generateNextLoanId() {
        int nextNumber = loans.size() + 1;
        String candidate = String.format("LN-%03d", nextNumber);
        while (findLoanById(candidate) != null) {
            nextNumber++;
            candidate = String.format("LN-%03d", nextNumber);
        }
        return candidate;
    }

    public List<LibraryItem> searchItems(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return Collections.emptyList();
        }
        String lowerKeyword = keyword.trim().toLowerCase();
        List<LibraryItem> results = new ArrayList<>();
        for (LibraryItem item : catalogItems) {
            if (item.getItemId().toLowerCase().contains(lowerKeyword)
                    || item.getTitle().toLowerCase().contains(lowerKeyword)) {
                results.add(item);
            }
        }
        return results;
    }

    public int getActiveBorrowedItemCount(LibraryMember member) {
        if (member == null) {
            throw new IllegalArgumentException("Anggota tidak boleh null.");
        }
        int total = 0;
        for (Loan loan : loans) {
            if (loan.getMember().getMemberId().equalsIgnoreCase(member.getMemberId())
                    && loan.getLoanStatus() != LoanStatus.RETURNED) {
                total += loan.getBorrowedItems().size();
            }
        }
        return total;
    }

    public Loan createLoan(String loanId, LibraryMember member,
                           List<LibraryItem> items, LocalDate loanDate)
            throws BorrowLimitExceededException, ItemNotAvailableException {
        if (loanId == null || loanId.trim().isEmpty()) {
            throw new IllegalArgumentException("ID transaksi tidak boleh kosong.");
        }
        if (findLoanById(loanId) != null) {
            throw new IllegalArgumentException("ID transaksi '" + loanId + "' sudah digunakan.");
        }
        if (member == null) {
            throw new IllegalArgumentException("Anggota peminjam tidak ditemukan.");
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Daftar koleksi yang dipinjam tidak boleh kosong.");
        }
        if (loanDate == null) {
            throw new IllegalArgumentException("Tanggal peminjaman tidak boleh null.");
        }

        BorrowingPolicy policy = member.getBorrowingPolicy();
        int activeCount = getActiveBorrowedItemCount(member);
        int maxLimit = policy.getMaximumBorrowLimit();
        if (activeCount + items.size() > maxLimit) {
            throw new BorrowLimitExceededException(
                    String.format("Peminjaman ditolak: %s sudah meminjam %d item aktif, ditambah %d item melebihi batas maksimal %d item.",
                            member.getMemberName(), activeCount, items.size(), maxLimit),
                    activeCount + items.size(),
                    maxLimit);
        }

        for (LibraryItem item : items) {
            if (item == null) {
                throw new IllegalArgumentException("Koleksi dalam daftar pinjaman tidak boleh null.");
            }
            if (!item.isAvailable()) {
                throw new ItemNotAvailableException(
                        "Peminjaman ditolak: Koleksi '" + item.getItemId() + " - " + item.getTitle() + "' sedang dipinjam.",
                        item.getItemId());
            }
        }

        LocalDate dueDate = loanDate.plusDays(policy.getLoanDurationDays());
        Loan loan = new Loan(loanId.trim(), member, loanDate, dueDate);
        for (LibraryItem item : items) {
            loan.addLoanItem(item);
        }
        loans.add(loan);

        Notifiable recipient = member;
        recipient.sendNotification(String.format(
                "Peminjaman berhasil (ID: %s) untuk %d koleksi. Jatuh tempo pengembalian: %s.",
                loan.getLoanId(), items.size(), dueDate));

        return loan;
    }

    public double processLoanReturn(String loanId, LocalDate returnDate) {
        Loan loan = findLoanById(loanId);
        if (loan == null) {
            throw new IllegalArgumentException("Transaksi dengan ID '" + loanId + "' tidak ditemukan.");
        }
        if (loan.getLoanStatus() == LoanStatus.RETURNED) {
            throw new IllegalStateException("Transaksi '" + loan.getLoanId() + "' sudah dikembalikan sebelumnya.");
        }

        loan.processReturn(returnDate);
        long lateDays = loan.calculateLateDays(returnDate);
        double totalFine = loan.calculateTotalFine();

        Notifiable recipient = loan.getMember();
        if (lateDays > 0) {
            recipient.sendNotification(String.format(
                    "Pengembalian transaksi %s berhasil dicatat (terlambat %d hari). Total denda: Rp%,.0f.",
                    loan.getLoanId(), lateDays, totalFine));
        } else {
            recipient.sendNotification(String.format(
                    "Pengembalian transaksi %s berhasil dicatat tepat waktu. Terima kasih!",
                    loan.getLoanId()));
        }

        return totalFine;
    }

    public List<Loan> getOverdueLoans(LocalDate currentDate) {
        if (currentDate == null) {
            throw new IllegalArgumentException("Tanggal pengecekan tidak boleh null.");
        }
        List<Loan> overdueLoans = new ArrayList<>();
        for (Loan loan : loans) {
            if (loan.isOverdue(currentDate)) {
                overdueLoans.add(loan);
            }
        }
        return overdueLoans;
    }

    public void sendOverdueNotifications(LocalDate currentDate) {
        List<Loan> overdueLoans = getOverdueLoans(currentDate);
        if (overdueLoans.isEmpty()) {
            System.out.println("Tidak ada transaksi peminjaman yang terlambat per " + currentDate + ".");
            return;
        }
        for (Loan loan : overdueLoans) {
            long lateDays = loan.calculateLateDays(currentDate);
            double estimatedFine = loan.getMember().getBorrowingPolicy().calculateFine(lateDays)
                    * loan.getBorrowedItems().size();
            Notifiable recipient = loan.getMember();
            recipient.sendNotification(String.format(
                    "PERINGATAN KETERLAMBATAN: Transaksi %s jatuh tempo pada %s (terlambat %d hari). Estimasi denda: Rp%,.0f. Mohon segera kembalikan koleksi.",
                    loan.getLoanId(), loan.getDueDate(), lateDays, estimatedFine));
        }
    }

    public List<Loan> getMemberLoanHistory(String memberId) {
        if (memberId == null || memberId.trim().isEmpty()) {
            throw new IllegalArgumentException("ID anggota tidak boleh kosong.");
        }
        List<Loan> history = new ArrayList<>();
        for (Loan loan : loans) {
            if (loan.getMember().getMemberId().equalsIgnoreCase(memberId.trim())) {
                history.add(loan);
            }
        }
        return history;
    }
}
