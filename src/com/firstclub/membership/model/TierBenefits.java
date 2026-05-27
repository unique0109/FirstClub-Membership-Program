package com.firstclub.membership.model;

import java.math.BigDecimal;
import java.util.Map;

public class TierBenefits {
    private final boolean freeDelivery;
    private final double discountPercentage;
    private final boolean earlyAccessToSales;
    private final boolean prioritySupport;
    private final Map<String, String> dynamicPerks; // Configurable key-value coupons or perks

    public TierBenefits(boolean freeDelivery, double discountPercentage, boolean earlyAccessToSales, 
                        boolean prioritySupport, Map<String, String> dynamicPerks) {
        this.freeDelivery = freeDelivery;
        this.discountPercentage = discountPercentage;
        this.earlyAccessToSales = earlyAccessToSales;
        this.prioritySupport = prioritySupport;
        this.dynamicPerks = dynamicPerks;
    }

    public boolean isFreeDelivery() { return freeDelivery; }
    public double getDiscountPercentage() { return discountPercentage; }
    public boolean isEarlyAccessToSales() { return earlyAccessToSales; }
    public boolean isPrioritySupport() { return prioritySupport; }
    public Map<String, String> getDynamicPerks() { return dynamicPerks; }
}