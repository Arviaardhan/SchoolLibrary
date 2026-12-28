package com.schoollibrary.policy;

public class StudentBorrowingPolicy implements BorrowingPolicy {
    private static final int MAX_BORROW_LIMIT = 3;
    private static final int LOAN_DURATION_DAYS = 7;
    private static final double FINE_PER_DAY = 1000.0;

    public StudentBorrowingPolicy() {
    }

    @Override
    public int getMaximumBorrowLimit() {
        return MAX_BORROW_LIMIT;
    }

    @Override
    public int getLoanDurationDays() {
        return LOAN_DURATION_DAYS;
    }

    @Override
    public double calculateFine(long lateDays) {
        if (lateDays <= 0) {
            return 0.0;
        }
        return lateDays * FINE_PER_DAY;
    }
}
