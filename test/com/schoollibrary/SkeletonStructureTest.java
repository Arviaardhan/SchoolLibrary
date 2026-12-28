package com.schoollibrary;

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
import com.schoollibrary.policy.StudentBorrowingPolicy;
import com.schoollibrary.policy.TeacherBorrowingPolicy;
import com.schoollibrary.service.LibraryService;
import java.lang.reflect.Modifier;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SkeletonStructureTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) throws Exception {
        System.out.println("=== Pengujian Lengkap School Library Management System ===");

        // 1. Struktur OOP
        check("LibraryItem adalah abstract class", Modifier.isAbstract(LibraryItem.class.getModifiers()));
        check("LibraryMember adalah abstract class", Modifier.isAbstract(LibraryMember.class.getModifiers()));
        check("BorrowingPolicy adalah interface", BorrowingPolicy.class.isInterface());
        check("Notifiable adalah interface", Notifiable.class.isInterface());
        check("LoanStatus memiliki 3 nilai", LoanStatus.values().length == 3);

        // 2. Data demo & tambah koleksi/anggota
        LibraryService service = new LibraryService();
        service.initializeDemoData();
        check("Data demo koleksi terinisialisasi (>= 7 item)", service.getCatalogItems().size() >= 7);
        check("Data demo anggota terinisialisasi (>= 4 anggota)", service.getMembers().size() >= 4);

        Book newBook = new Book("BK-099", "Clean Code", 2020, "9780132350884", "Robert C. Martin", "Prentice Hall", 464);
        service.addLibraryItem(newBook);
        check("Tambah buku baru berhasil", service.findItemById("BK-099") != null);
        check("Deskripsi buku berisi ISBN", newBook.getItemDescription().contains("9780132350884"));

        // Validasi ID duplikat
        boolean duplicateCaught = false;
        try {
            service.addLibraryItem(new Book("BK-099", "Duplikat", 2021, "9780132350884", "A", "B", 100));
        } catch (IllegalArgumentException e) {
            duplicateCaught = true;
        }
        check("Validasi ID koleksi duplikat ditolak", duplicateCaught);

        // Pencarian koleksi
        check("Cari koleksi berdasarkan judul", !service.searchItems("Clean Code").isEmpty());
        check("Cari koleksi berdasarkan ID", !service.searchItems("MG-001").isEmpty());

        // 3. Policy Siswa vs Guru (Strategy Pattern & Polymorphism)
        LibraryMember student = service.findMemberById("ST-001");
        LibraryMember teacher = service.findMemberById("TC-001");
        check("StudentMember memakai StudentBorrowingPolicy (limit 3, durasi 7)",
                student.getBorrowingPolicy() instanceof StudentBorrowingPolicy
                        && student.getBorrowingPolicy().getMaximumBorrowLimit() == 3
                        && student.getBorrowingPolicy().getLoanDurationDays() == 7);
        check("TeacherMember memakai TeacherBorrowingPolicy (limit 5, durasi 14)",
                teacher.getBorrowingPolicy() instanceof TeacherBorrowingPolicy
                        && teacher.getBorrowingPolicy().getMaximumBorrowLimit() == 5
                        && teacher.getBorrowingPolicy().getLoanDurationDays() == 14);

        // 4. Peminjaman berhasil & status koleksi berubah
        LibraryItem bk1 = service.findItemById("BK-001");
        LibraryItem bk2 = service.findItemById("BK-002");
        LibraryItem mg1 = service.findItemById("MG-001");
        LocalDate loanDate = LocalDate.of(2026, 12, 1);
        Loan studentLoan = service.createLoan("LN-TEST-1", student, Arrays.asList(bk1, bk2, mg1), loanDate);
        check("Peminjaman 3 item oleh siswa berhasil", studentLoan.getLoanStatus() == LoanStatus.ACTIVE);
        check("Jatuh tempo siswa = loanDate + 7 hari", studentLoan.getDueDate().equals(loanDate.plusDays(7)));
        check("Status koleksi berubah menjadi tidak tersedia", !bk1.isAvailable() && !bk2.isAvailable() && !mg1.isAvailable());

        // 5. Uji BorrowLimitExceededException (siswa sudah 3/3, pinjam 1 lagi)
        boolean limitExceededCaught = false;
        try {
            service.createLoan("LN-TEST-2", student, Collections.singletonList(service.findItemById("BK-003")), loanDate);
        } catch (BorrowLimitExceededException e) {
            limitExceededCaught = (e.getMaximumLimit() == 3 && e.getCurrentBorrowedCount() == 4);
        }
        check("BorrowLimitExceededException terlempar saat melebihi kuota siswa", limitExceededCaught);

        // 6. Uji ItemNotAvailableException (guru mencoba pinjam BK-001 yang sedang dipinjam)
        boolean notAvailableCaught = false;
        try {
            service.createLoan("LN-TEST-3", teacher, Collections.singletonList(bk1), loanDate);
        } catch (ItemNotAvailableException e) {
            notAvailableCaught = "BK-001".equals(e.getItemId());
        }
        check("ItemNotAvailableException terlempar saat koleksi sedang dipinjam", notAvailableCaught);

        // 7. Uji Pengembalian & Denda Keterlambatan (terlambat 2 hari x 3 item x Rp1.000 = Rp6.000)
        double fine = service.processLoanReturn("LN-TEST-1", loanDate.plusDays(9));
        check("Pengembalian mengubah status menjadi RETURNED", studentLoan.getLoanStatus() == LoanStatus.RETURNED);
        check("Koleksi kembali tersedia setelah dikembalikan", bk1.isAvailable() && bk2.isAvailable() && mg1.isAvailable());
        check("Perhitungan denda keterlambatan siswa akurat (Rp6.000)", fine == 6000.0);

        // 8. Uji Notifikasi Keterlambatan (LN-001 dari data demo sudah overdue)
        List<Loan> overdueLoans = service.getOverdueLoans(LocalDate.now());
        check("Deteksi transaksi overdue dari data demo berhasil", !overdueLoans.isEmpty());
        service.sendOverdueNotifications(LocalDate.now());

        // 9. Uji Validasi Input Tidak Valid
        boolean invalidEmailCaught = false;
        try {
            new StudentMember("ST-999", "Test", "email-salah", "081234567890", "NIS999", "X IPA 1");
        } catch (IllegalArgumentException e) {
            invalidEmailCaught = true;
        }
        check("Validasi email tidak valid ditolak", invalidEmailCaught);

        System.out.println("=== Hasil Pengujian: " + passed + " lulus, " + failed + " gagal ===");
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }
}
