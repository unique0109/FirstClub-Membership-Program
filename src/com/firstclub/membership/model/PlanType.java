package com.firstclub.membership.model;

public enum PlanType {
    MONTHLY(1),
    QUARTERLY(3),
    YEARLY(12);

    private final int months;

    PlanType(int months) {
        this.months = months;
    }

    public int getMonths() {
        return months;
    }
}
