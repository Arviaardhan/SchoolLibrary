package com.schoollibrary.model;

public class Book extends LibraryItem {
    private String isbn;
    private String author;
    private String publisher;
    private int pageCount;

    public Book(String itemId, String title, int publicationYear,
                String isbn, String author, String publisher, int pageCount) {
        super(itemId, title, publicationYear);
        // TODO: Validasi ISBN, penulis, penerbit, dan halaman di Praktikum PBO
        this.isbn = isbn;
        this.author = author;
        this.publisher = publisher;
        this.pageCount = pageCount;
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
        // TODO: Validasi dan perbarui data buku di Praktikum PBO
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String getItemDescription() {
        // TODO: Implementasikan format deskripsi buku di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
