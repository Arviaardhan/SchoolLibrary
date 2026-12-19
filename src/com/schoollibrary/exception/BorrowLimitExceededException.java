package com.schoollibrary.exception;

public class BorrowLimitExceededException extends Exception {
    private final int currentBorrowedCount;
    private final int maximumLimit;

    public BorrowLimitExceededException(String message, int currentBorrowedCount, int maximumLimit) {
        super(message);
        // TODO: Tambahkan validasi parameter di Praktikum PBO
        this.currentBorrowedCount = currentBorrowedCount;
        this.maximumLimit = maximumLimit;
    }

    public int getCurrentBorrowedCount() {
        return currentBorrowedCount;
    }

    public int getMaximumLimit() {
        return maximumLimit;
    }
}
