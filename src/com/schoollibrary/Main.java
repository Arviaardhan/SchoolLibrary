package com.schoollibrary;

import com.schoollibrary.exception.BorrowLimitExceededException;
import com.schoollibrary.exception.ItemNotAvailableException;
import com.schoollibrary.model.Book;
import com.schoollibrary.model.LibraryItem;
import com.schoollibrary.model.LibraryMember;
import com.schoollibrary.model.Loan;
import com.schoollibrary.model.Magazine;
import com.schoollibrary.model.StudentMember;
import com.schoollibrary.model.TeacherMember;
import com.schoollibrary.policy.BorrowingPolicy;
import com.schoollibrary.service.LibraryService;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String LINE = "========================================";
    private static final String SUBLINE = "----------------------------------------";

    private final LibraryService libraryService;
    private final Scanner scanner;

    public Main() {
        this.libraryService = new LibraryService();
        this.libraryService.initializeDemoData();
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        Main app = new Main();
        app.run();
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Pilih menu: ");
            System.out.println();

            switch (choice) {
                case 1:
                    showAllItems();
                    break;
                case 2:
                    addBookMenu();
                    break;
                case 3:
                    addMagazineMenu();
                    break;
                case 4:
                    showAllMembers();
                    break;
                case 5:
                    addMemberMenu();
                    break;
                case 6:
                    searchItemsMenu();
                    break;
                case 7:
                    borrowItemsMenu();
                    break;
                case 8:
                    returnLoanMenu();
                    break;
                case 9:
                    showLoanHistoryMenu();
                    break;
                case 10:
                    sendOverdueNotificationsMenu();
                    break;
                case 0:
                    System.out.println("Terima kasih telah menggunakan School Library Management System.");
                    running = false;
                    break;
                default:
                    System.out.println("[ERROR] Pilihan menu tidak valid. Silakan pilih angka 0-10.");
                    break;
            }
            if (running) {
                System.out.println();
            }
        }
        scanner.close();
    }

    private void printMainMenu() {
        System.out.println(LINE);
        System.out.println("   SCHOOL LIBRARY MANAGEMENT SYSTEM");
        System.out.println(LINE);
        System.out.println("1.  Tampilkan Koleksi Perpustakaan");
        System.out.println("2.  Tambah Buku");
        System.out.println("3.  Tambah Majalah");
        System.out.println("4.  Tampilkan Anggota");
        System.out.println("5.  Tambah Anggota");
        System.out.println("6.  Cari Koleksi");
        System.out.println("7.  Peminjaman Koleksi");
        System.out.println("8.  Pengembalian Koleksi");
        System.out.println("9.  Riwayat Peminjaman");
        System.out.println("10. Notifikasi Keterlambatan");
        System.out.println("0.  Keluar");
        System.out.println(SUBLINE);
    }

    private void showAllItems() {
        System.out.println("=== DAFTAR KOLEKSI PERPUSTAKAAN ===");
        List<LibraryItem> items = libraryService.getCatalogItems();
        if (items.isEmpty()) {
            System.out.println("Belum ada koleksi yang terdaftar.");
            return;
        }
        for (int i = 0; i < items.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, items.get(i).getItemDescription());
        }
        System.out.println("Total koleksi: " + items.size());
    }

    private void addBookMenu() {
        System.out.println("=== TAMBAH BUKU BARU ===");
        try {
            String itemId = readNonEmptyString("ID Buku (contoh: BK-005): ");
            String title = readNonEmptyString("Judul Buku: ");
            int year = readInt("Tahun Terbit: ");
            String isbn = readNonEmptyString("ISBN (10 atau 13 digit): ");
            String author = readNonEmptyString("Penulis: ");
            String publisher = readNonEmptyString("Penerbit: ");
            int pageCount = readInt("Jumlah Halaman: ");

            Book book = new Book(itemId, title, year, isbn, author, publisher, pageCount);
            libraryService.addLibraryItem(book);
            System.out.println("[SUKSES] Buku berhasil ditambahkan:");
            System.out.println("  " + book.getItemDescription());
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] Gagal menambahkan buku: " + e.getMessage());
        }
    }

    private void addMagazineMenu() {
        System.out.println("=== TAMBAH MAJALAH BARU ===");
        try {
            String itemId = readNonEmptyString("ID Majalah (contoh: MG-004): ");
            String title = readNonEmptyString("Judul Majalah: ");
            int year = readInt("Tahun Terbit: ");
            String issn = readNonEmptyString("ISSN (8 karakter, contoh: 1234-5678): ");
            int editionNumber = readInt("Nomor Edisi: ");
            String publisher = readNonEmptyString("Penerbit: ");

            Magazine magazine = new Magazine(itemId, title, year, issn, editionNumber, publisher);
            libraryService.addLibraryItem(magazine);
            System.out.println("[SUKSES] Majalah berhasil ditambahkan:");
            System.out.println("  " + magazine.getItemDescription());
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] Gagal menambahkan majalah: " + e.getMessage());
        }
    }

    private void showAllMembers() {
        System.out.println("=== DAFTAR ANGGOTA PERPUSTAKAAN ===");
        List<LibraryMember> members = libraryService.getMembers();
        if (members.isEmpty()) {
            System.out.println("Belum ada anggota yang terdaftar.");
            return;
        }
        for (int i = 0; i < members.size(); i++) {
            LibraryMember m = members.get(i);
            BorrowingPolicy policy = m.getBorrowingPolicy();
            int activeBorrowed = libraryService.getActiveBorrowedItemCount(m);
            if (m instanceof StudentMember) {
                StudentMember s = (StudentMember) m;
                System.out.printf("%d. [SISWA] %s | %s | NIS: %s | Kelas: %s | Pinjaman Aktif: %d/%d | Durasi: %d hari%n",
                        i + 1, s.getMemberId(), s.getMemberName(), s.getStudentNumber(), s.getClassName(),
                        activeBorrowed, policy.getMaximumBorrowLimit(), policy.getLoanDurationDays());
            } else if (m instanceof TeacherMember) {
                TeacherMember t = (TeacherMember) m;
                System.out.printf("%d. [GURU]  %s | %s | NIP: %s | Mapel: %s | Pinjaman Aktif: %d/%d | Durasi: %d hari%n",
                        i + 1, t.getMemberId(), t.getMemberName(), t.getEmployeeNumber(), t.getSubject(),
                        activeBorrowed, policy.getMaximumBorrowLimit(), policy.getLoanDurationDays());
            } else {
                System.out.printf("%d. [ANGGOTA] %s | %s | Pinjaman Aktif: %d/%d%n",
                        i + 1, m.getMemberId(), m.getMemberName(),
                        activeBorrowed, policy.getMaximumBorrowLimit());
            }
        }
        System.out.println("Total anggota: " + members.size());
    }

    private void addMemberMenu() {
        System.out.println("=== TAMBAH ANGGOTA BARU ===");
        System.out.println("1. Anggota Siswa");
        System.out.println("2. Anggota Guru");
        int type = readInt("Pilih jenis anggota (1/2): ");

        if (type != 1 && type != 2) {
            System.out.println("[ERROR] Jenis anggota tidak valid.");
            return;
        }

        try {
            String memberId = readNonEmptyString("ID Anggota (contoh: ST-003 / TC-003): ");
            String name = readNonEmptyString("Nama Lengkap: ");
            String email = readNonEmptyString("Email: ");
            String phone = readNonEmptyString("Nomor Telepon (10-15 digit): ");

            if (type == 1) {
                String nis = readNonEmptyString("NIS (Nomor Induk Siswa): ");
                String className = readNonEmptyString("Kelas (contoh: XII IPA 1): ");
                StudentMember student = new StudentMember(memberId, name, email, phone, nis, className);
                libraryService.registerMember(student);
                System.out.println("[SUKSES] Anggota siswa '" + student.getMemberName() + "' berhasil didaftarkan.");
            } else {
                String nip = readNonEmptyString("NIP/NUPTK: ");
                String subject = readNonEmptyString("Mata Pelajaran: ");
                TeacherMember teacher = new TeacherMember(memberId, name, email, phone, nip, subject);
                libraryService.registerMember(teacher);
                System.out.println("[SUKSES] Anggota guru '" + teacher.getMemberName() + "' berhasil didaftarkan.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] Gagal mendaftarkan anggota: " + e.getMessage());
        }
    }

    private void searchItemsMenu() {
        System.out.println("=== CARI KOLEKSI ===");
        String keyword = readNonEmptyString("Masukkan ID atau kata kunci judul: ");
        List<LibraryItem> results = libraryService.searchItems(keyword);
        if (results.isEmpty()) {
            System.out.println("Tidak ditemukan koleksi dengan kata kunci '" + keyword + "'.");
            return;
        }
        System.out.println("Hasil pencarian (" + results.size() + " ditemukan):");
        for (int i = 0; i < results.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, results.get(i).getItemDescription());
        }
    }

    private void borrowItemsMenu() {
        System.out.println("=== PEMINJAMAN KOLEKSI ===");
        String memberId = readNonEmptyString("Masukkan ID Anggota: ");
        LibraryMember member = libraryService.findMemberById(memberId);
        if (member == null) {
            System.out.println("[ERROR] Anggota dengan ID '" + memberId + "' tidak ditemukan.");
            return;
        }

        BorrowingPolicy policy = member.getBorrowingPolicy();
        int activeCount = libraryService.getActiveBorrowedItemCount(member);
        System.out.printf("Anggota: %s | Kuota terpakai: %d/%d | Durasi pinjam: %d hari%n",
                member.getMemberName(), activeCount, policy.getMaximumBorrowLimit(), policy.getLoanDurationDays());

        List<LibraryItem> selectedItems = new ArrayList<>();
        while (true) {
            String itemId = readNonEmptyString("Masukkan ID Koleksi yang dipinjam: ");
            LibraryItem item = libraryService.findItemById(itemId);
            if (item == null) {
                System.out.println("[ERROR] Koleksi dengan ID '" + itemId + "' tidak ditemukan.");
            } else if (selectedItems.contains(item)) {
                System.out.println("[PERINGATAN] Koleksi '" + itemId + "' sudah ada dalam daftar pinjaman ini.");
            } else {
                selectedItems.add(item);
                System.out.println("  + Ditambahkan: " + item.getTitle()
                        + " (Status: " + (item.isAvailable() ? "Tersedia" : "Dipinjam") + ")");
            }

            System.out.print("Tambah koleksi lain dalam transaksi ini? (y/n): ");
            String more = scanner.nextLine().trim();
            if (!more.equalsIgnoreCase("y")) {
                break;
            }
        }

        if (selectedItems.isEmpty()) {
            System.out.println("[INFO] Peminjaman dibatalkan karena tidak ada koleksi yang dipilih.");
            return;
        }

        String loanId = libraryService.generateNextLoanId();
        LocalDate loanDate = LocalDate.now();

        try {
            Loan loan = libraryService.createLoan(loanId, member, selectedItems, loanDate);
            System.out.println(SUBLINE);
            System.out.println("[SUKSES] Transaksi peminjaman berhasil dicatat!");
            printLoanSummary(loan);
        } catch (BorrowLimitExceededException e) {
            System.out.println("[ERROR - BATAS PINJAM] " + e.getMessage());
            System.out.printf("  Detail: Total diminta = %d, Batas maksimal = %d%n",
                    e.getCurrentBorrowedCount(), e.getMaximumLimit());
        } catch (ItemNotAvailableException e) {
            System.out.println("[ERROR - KOLEKSI TIDAK TERSEDIA] " + e.getMessage());
            System.out.println("  ID Koleksi: " + e.getItemId());
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] Peminjaman gagal: " + e.getMessage());
        }
    }

    private void returnLoanMenu() {
        System.out.println("=== PENGEMBALIAN KOLEKSI ===");
        String loanId = readNonEmptyString("Masukkan ID Transaksi Peminjaman (contoh: LN-001): ");
        Loan loan = libraryService.findLoanById(loanId);
        if (loan == null) {
            System.out.println("[ERROR] Transaksi dengan ID '" + loanId + "' tidak ditemukan.");
            return;
        }

        printLoanSummary(loan);
        LocalDate returnDate = readDateOrDefault("Tanggal pengembalian (YYYY-MM-DD, kosongkan untuk hari ini): ",
                LocalDate.now());

        try {
            double totalFine = libraryService.processLoanReturn(loanId, returnDate);
            long lateDays = loan.calculateLateDays(returnDate);
            System.out.println(SUBLINE);
            System.out.println("[SUKSES] Pengembalian koleksi berhasil diproses!");
            System.out.println("  ID Transaksi   : " + loan.getLoanId());
            System.out.println("  Status Baru    : " + loan.getLoanStatus());
            System.out.println("  Tanggal Kembali: " + loan.getReturnDate());
            System.out.println("  Keterlambatan  : " + lateDays + " hari");
            System.out.printf("  Total Denda    : Rp%,.0f%n", totalFine);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("[ERROR] Pengembalian gagal: " + e.getMessage());
        }
    }

    private void showLoanHistoryMenu() {
        System.out.println("=== RIWAYAT PEMINJAMAN ===");
        System.out.println("1. Tampilkan Semua Transaksi");
        System.out.println("2. Tampilkan Riwayat Berdasarkan ID Anggota");
        int choice = readInt("Pilih opsi (1/2): ");

        List<Loan> result;
        if (choice == 1) {
            result = libraryService.getLoans();
        } else if (choice == 2) {
            String memberId = readNonEmptyString("Masukkan ID Anggota: ");
            LibraryMember member = libraryService.findMemberById(memberId);
            if (member == null) {
                System.out.println("[ERROR] Anggota dengan ID '" + memberId + "' tidak ditemukan.");
                return;
            }
            result = libraryService.getMemberLoanHistory(memberId);
        } else {
            System.out.println("[ERROR] Opsi tidak valid.");
            return;
        }

        if (result.isEmpty()) {
            System.out.println("Belum ada data transaksi peminjaman.");
            return;
        }
        for (Loan loan : result) {
            System.out.println(SUBLINE);
            printLoanSummary(loan);
        }
    }

    private void sendOverdueNotificationsMenu() {
        System.out.println("=== NOTIFIKASI KETERLAMBATAN ===");
        LocalDate checkDate = readDateOrDefault("Tanggal pengecekan (YYYY-MM-DD, kosongkan untuk hari ini): ",
                LocalDate.now());
        libraryService.sendOverdueNotifications(checkDate);
    }

    private void printLoanSummary(Loan loan) {
        System.out.println("ID Transaksi   : " + loan.getLoanId());
        System.out.println("Peminjam       : " + loan.getMember().getMemberName()
                + " (" + loan.getMember().getMemberId() + ")");
        System.out.println("Tanggal Pinjam : " + loan.getLoanDate());
        System.out.println("Jatuh Tempo    : " + loan.getDueDate());
        System.out.println("Tanggal Kembali: " + (loan.getReturnDate() != null ? loan.getReturnDate() : "-"));
        System.out.println("Status         : " + loan.getLoanStatus());
        System.out.println("Koleksi Dipinjam:");
        for (LibraryItem item : loan.getBorrowedItems()) {
            System.out.println("  - [" + item.getItemId() + "] " + item.getTitle());
        }
    }

    private String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("[ERROR] Input tidak boleh kosong. Silakan coba lagi.");
        }
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("[ERROR] Input tidak boleh kosong. Masukkan angka yang valid.");
                continue;
            }
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Input harus berupa angka bulat. Silakan coba lagi.");
            }
        }
    }

    private LocalDate readDateOrDefault(String prompt, LocalDate defaultDate) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                return defaultDate;
            }
            try {
                return LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("[ERROR] Format tanggal tidak valid. Gunakan format YYYY-MM-DD (contoh: 2026-12-28).");
            }
        }
    }
}
