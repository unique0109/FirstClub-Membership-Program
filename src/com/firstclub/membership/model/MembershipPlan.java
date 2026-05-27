package com.firstclub.membership.model;

import java.math.BigDecimal;

public class MembershipPlan {
    private final String id;
    private final PlanType planType;
    private final TierType tierType;
    private final BigDecimal price;

    public MembershipPlan(String id, PlanType planType, TierType tierType, BigDecimal price) {
        this.id = id;
        this.planType = planType;
        this.tierType = tierType;
        this.price = price;
    }

    public String getId() { return id; }
    public PlanType getPlanType() { return planType; }
    public TierType getTierType() { return tierType; }
    public BigDecimal getPrice() { return price; }
}