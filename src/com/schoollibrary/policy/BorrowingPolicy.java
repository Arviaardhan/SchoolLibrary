package com.schoollibrary.policy;

public interface BorrowingPolicy {
    int getMaximumBorrowLimit();

    int getLoanDurationDays();

    double calculateFine(long lateDays);
}
