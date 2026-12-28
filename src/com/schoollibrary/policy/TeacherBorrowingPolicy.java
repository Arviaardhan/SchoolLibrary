package com.schoollibrary.policy;

public class TeacherBorrowingPolicy implements BorrowingPolicy {
    private static final int MAX_BORROW_LIMIT = 5;
    private static final int LOAN_DURATION_DAYS = 14;
    private static final double FINE_PER_DAY = 500.0;

    public TeacherBorrowingPolicy() {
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
