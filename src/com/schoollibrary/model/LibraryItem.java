package com.schoollibrary.model;

import java.time.Year;

public abstract class LibraryItem {
    private final String itemId;
    protected String title;
    protected int publicationYear;
    private boolean availabilityStatus;

    public LibraryItem(String itemId, String title, int publicationYear) {
        if (itemId == null || itemId.trim().isEmpty()) {
            throw new IllegalArgumentException("ID koleksi tidak boleh kosong.");
        }
        this.itemId = itemId.trim();
        setTitle(title);
        setPublicationYear(publicationYear);
        this.availabilityStatus = true;
    }

    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().length() < 2) {
            throw new IllegalArgumentException("Judul koleksi minimal 2 karakter.");
        }
        this.title = title.trim();
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        int currentYear = Year.now().getValue();
        if (publicationYear < 1900 || publicationYear > currentYear) {
            throw new IllegalArgumentException(
                    "Tahun terbit harus berada di antara 1900 dan " + currentYear + ".");
        }
        this.publicationYear = publicationYear;
    }

    public boolean isAvailable() {
        return availabilityStatus;
    }

    public void setAvailabilityStatus(boolean status) {
        this.availabilityStatus = status;
    }

    public abstract String getItemDescription();
}
