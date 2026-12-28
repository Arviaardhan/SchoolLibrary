package com.schoollibrary.model;

public class Magazine extends LibraryItem {
    private String issn;
    private int editionNumber;
    private String publisher;

    public Magazine(String itemId, String title, int publicationYear,
                    String issn, int editionNumber, String publisher) {
        super(itemId, title, publicationYear);
        validateIssn(issn);
        validateEditionNumber(editionNumber);
        if (publisher == null || publisher.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama penerbit tidak boleh kosong.");
        }
        this.issn = issn.trim();
        this.editionNumber = editionNumber;
        this.publisher = publisher.trim();
    }

    private void validateIssn(String issn) {
        if (issn == null || issn.trim().isEmpty()) {
            throw new IllegalArgumentException("ISSN tidak boleh kosong.");
        }
        String compact = issn.replaceAll("[-\\s]", "");
        if (compact.length() != 8) {
            throw new IllegalArgumentException("ISSN harus terdiri dari 8 karakter (contoh: 1234-5678).");
        }
    }

    private void validateEditionNumber(int editionNumber) {
        if (editionNumber <= 0) {
            throw new IllegalArgumentException("Nomor edisi harus lebih dari 0.");
        }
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
        validateEditionNumber(editionNumber);
        setPublicationYear(publicationYear);
        this.editionNumber = editionNumber;
    }

    @Override
    public String getItemDescription() {
        String status = isAvailable() ? "Tersedia" : "Dipinjam";
        return String.format("[MAJALAH] %s | %s (%d) | Edisi #%d | Penerbit: %s | ISSN: %s | Status: %s",
                getItemId(), getTitle(), getPublicationYear(), editionNumber, publisher, issn, status);
    }
}
