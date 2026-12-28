package com.schoollibrary.exception;

public class ItemNotAvailableException extends Exception {
    private final String itemId;

    public ItemNotAvailableException(String message, String itemId) {
        super(message == null || message.trim().isEmpty()
                ? "Koleksi sedang tidak tersedia untuk dipinjam."
                : message);
        this.itemId = itemId == null ? "" : itemId.trim();
    }

    public String getItemId() {
        return itemId;
    }
}
