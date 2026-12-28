package com.schoollibrary.model;

public class Book extends LibraryItem {
    private String isbn;
    private String author;
    private String publisher;
    private int pageCount;

    public Book(String itemId, String title, int publicationYear,String isbn, String author, String publisher, int pageCount) {
        super(itemId, title, publicationYear);
        validateIsbn(isbn);
        validateText(author, "Nama penulis");
        validateText(publisher, "Nama penerbit");
        validatePageCount(pageCount);
        this.isbn = isbn.trim();
        this.author = author.trim();
        this.publisher = publisher.trim();
        this.pageCount = pageCount;
    }

    private void validateIsbn(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN tidak boleh kosong.");
        }
        String digits = isbn.replaceAll("[-\\s]", "");
        if (!digits.matches("\\d{10}|\\d{13}")) {
            throw new IllegalArgumentException("ISBN harus terdiri dari 10 atau 13 digit angka.");
        }
    }

    private void validateText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " tidak boleh kosong.");
        }
    }

    private void validatePageCount(int pageCount) {
        if (pageCount <= 0) {
            throw new IllegalArgumentException("Jumlah halaman harus lebih dari 0.");
        }
    }

    public String getIsbn() {
        return isbn;
    }

    public String getAuthor() {
        return author;
    }

    public String getPublisher() {
        return publisher;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void updateBookInformation(String title, String author, String publisher, int pageCount) {
        setTitle(title);
        validateText(author, "Nama penulis");
        validateText(publisher, "Nama penerbit");
        validatePageCount(pageCount);
        this.author = author.trim();
        this.publisher = publisher.trim();
        this.pageCount = pageCount;
    }

    @Override
    public String getItemDescription() {
        String status = isAvailable() ? "Tersedia" : "Dipinjam";
        return String.format("[BUKU] %s | %s (%d) | Penulis: %s | Penerbit: %s | ISBN: %s | %d hal | Status: %s",
                getItemId(), getTitle(), getPublicationYear(), author, publisher, isbn, pageCount, status);
    }
}
