package com.firstclub.membership.model;

import java.math.BigDecimal;

public class UserActivitySnapshot {
    private final int orderCountThisMonth;
    private final BigDecimal totalOrderValueThisMonth;
    private final String cohort;

    public UserActivitySnapshot(int orderCountThisMonth, BigDecimal totalOrderValueThisMonth, String cohort) {
        this.orderCountThisMonth = orderCountThisMonth;
        this.totalOrderValueThisMonth = totalOrderValueThisMonth;
        this.cohort = cohort;
    }

    public int getOrderCountThisMonth() { return orderCountThisMonth; }
    public BigDecimal getTotalOrderValueThisMonth() { return totalOrderValueThisMonth; }
    public String getCohort() { return cohort; }
}