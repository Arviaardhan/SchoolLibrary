package com.schoollibrary.exception;

public class ItemNotAvailableException extends Exception {
    private final String itemId;

    public ItemNotAvailableException(String message, String itemId) {
        super(message);
        // TODO: Tambahkan validasi itemId di Praktikum PBO
        this.itemId = itemId;
    }

    public String getItemId() {
        return itemId;
    }
}
