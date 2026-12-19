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

public class SkeletonStructureTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("=== Verifikasi Struktur Class School Library ===");

        // 1. Verifikasi abstract class & interface
        check("LibraryItem adalah abstract class", Modifier.isAbstract(LibraryItem.class.getModifiers()));
        check("LibraryMember adalah abstract class", Modifier.isAbstract(LibraryMember.class.getModifiers()));
        check("BorrowingPolicy adalah interface", BorrowingPolicy.class.isInterface());
        check("Notifiable adalah interface", Notifiable.class.isInterface());
        check("LoanStatus adalah enum dengan 3 nilai", LoanStatus.class.isEnum() && LoanStatus.values().length == 3);

        // 2. Verifikasi inheritance & polymorphism
        Book book = new Book("B001", "Pemrograman Java", 2024, "9781234567890", "Budi", "Erlangga", 320);
        Magazine magazine = new Magazine("M001", "Majalah Sains", 2025, "12345678", 12, "Gramedia");
        StudentMember student = new StudentMember("S001", "Ani", "ani@sekolah.sch.id", "081234567890", "NIS001", "XI IPA 1");
        TeacherMember teacher = new TeacherMember("T001", "Pak Joko", "joko@sekolah.sch.id", "081298765432", "NIP001", "Informatika");

        check("Book mewarisi LibraryItem", book instanceof LibraryItem);
        check("Magazine mewarisi LibraryItem", magazine instanceof LibraryItem);
        check("StudentMember mewarisi LibraryMember & Notifiable", student instanceof LibraryMember && student instanceof Notifiable);
        check("TeacherMember mewarisi LibraryMember & Notifiable", teacher instanceof LibraryMember && teacher instanceof Notifiable);
        check("StudentMember memakai StudentBorrowingPolicy", student.getBorrowingPolicy() instanceof StudentBorrowingPolicy);
        check("TeacherMember memakai TeacherBorrowingPolicy", teacher.getBorrowingPolicy() instanceof TeacherBorrowingPolicy);

        // 3. Verifikasi getter & setter sederhana
        check("Book getter bekerja", "B001".equals(book.getItemId()) && book.isAvailable());
        book.setAvailabilityStatus(false);
        check("Book setter bekerja", !book.isAvailable());

        Loan loan = new Loan("L001", student, LocalDate.of(2026, 12, 19), LocalDate.of(2026, 12, 26));
        check("Loan status awal ACTIVE", loan.getLoanStatus() == LoanStatus.ACTIVE);

        // 4. Verifikasi Custom Exception (checked exception)
        BorrowLimitExceededException limitEx = new BorrowLimitExceededException("Batas terlampaui", 4, 3);
        ItemNotAvailableException availEx = new ItemNotAvailableException("Item tidak tersedia", "B001");
        check("BorrowLimitExceededException adalah checked Exception", (limitEx instanceof Exception) && limitEx.getMaximumLimit() == 3);
        check("ItemNotAvailableException adalah checked Exception", (availEx instanceof Exception) && "B001".equals(availEx.getItemId()));

        // 5. Verifikasi method skeleton melempar UnsupportedOperationException
        LibraryService service = new LibraryService();
        checkThrowsTodo("Book.getItemDescription()", book::getItemDescription);
        checkThrowsTodo("StudentBorrowingPolicy.getMaximumBorrowLimit()", () -> student.getBorrowingPolicy().getMaximumBorrowLimit());
        checkThrowsTodo("StudentMember.sendNotification()", () -> student.sendNotification("Pengingat"));
        checkThrowsTodo("LibraryService.addLibraryItem()", () -> service.addLibraryItem(book));

        System.out.println("=== Hasil: " + passed + " lulus, " + failed + " gagal ===");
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

    private static void checkThrowsTodo(String name, Runnable action) {
        try {
            action.run();
            failed++;
            System.out.println("[FAIL] " + name + " (tidak melempar UnsupportedOperationException)");
        } catch (UnsupportedOperationException e) {
            if ("TODO: Implementasi di Praktikum".equals(e.getMessage())) {
                passed++;
                System.out.println("[PASS] " + name + " -> UnsupportedOperationException");
            } else {
                failed++;
                System.out.println("[FAIL] " + name + " (pesan tidak sesuai: " + e.getMessage() + ")");
            }
        }
    }
}
