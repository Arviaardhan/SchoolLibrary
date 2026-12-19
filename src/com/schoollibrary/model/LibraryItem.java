package com.schoollibrary.model;

public abstract class LibraryItem {
    private final String itemId;
    protected String title;
    protected int publicationYear;
    private boolean availabilityStatus;

    public LibraryItem(String itemId, String title, int publicationYear) {
        // TODO: Validasi itemId, title, dan tahun terbit di Praktikum PBO
        this.itemId = itemId;
        this.title = title;
        this.publicationYear = publicationYear;
        this.availabilityStatus = true;
    }

    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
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
