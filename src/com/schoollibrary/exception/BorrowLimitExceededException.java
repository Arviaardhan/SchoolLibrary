package com.schoollibrary.exception;

public class BorrowLimitExceededException extends Exception {
    private final int currentBorrowedCount;
    private final int maximumLimit;

    public BorrowLimitExceededException(String message, int currentBorrowedCount, int maximumLimit) {
        super(message == null || message.trim().isEmpty()
                ? "Batas maksimum peminjaman terlampaui."
                : message);
        this.currentBorrowedCount = Math.max(0, currentBorrowedCount);
        this.maximumLimit = Math.max(0, maximumLimit);
    }

    public int getCurrentBorrowedCount() {
        return currentBorrowedCount;
    }

    public int getMaximumLimit() {
        return maximumLimit;
    }
}
