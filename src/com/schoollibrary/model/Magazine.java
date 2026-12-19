package com.schoollibrary.model;

public class Magazine extends LibraryItem {
    private String issn;
    private int editionNumber;
    private String publisher;

    public Magazine(String itemId, String title, int publicationYear,
                    String issn, int editionNumber, String publisher) {
        super(itemId, title, publicationYear);
        // TODO: Validasi ISSN, nomor edisi, dan penerbit di Praktikum PBO
        this.issn = issn;
        this.editionNumber = editionNumber;
        this.publisher = publisher;
    }

    public String getIssn() {
        return issn;
    }

    public int getEditionNumber() {
        return editionNumber;
    }

    public String getPublisher() {
        return publisher;
    }

    public void updateEdition(int editionNumber, int publicationYear) {
        // TODO: Validasi dan perbarui nomor edisi serta tahun di Praktikum PBO
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String getItemDescription() {
        // TODO: Implementasikan format deskripsi majalah di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
