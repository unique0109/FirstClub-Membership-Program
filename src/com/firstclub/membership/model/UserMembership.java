package com.firstclub.membership.model;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicReference;

public class UserMembership {
    private final String userId;
    private final String planId;
    private final PlanType planType;
    private final AtomicReference<TierType> tierType;
    private final LocalDateTime startDate;
    private final LocalDateTime expiryDate;
    private volatile boolean isActive;

    public UserMembership(String userId, String planId, PlanType planType, TierType initialTier, 
                          LocalDateTime startDate, LocalDateTime expiryDate) {
        this.userId = userId;
        this.planId = planId;
        this.planType = planType;
        this.tierType = new AtomicReference<>(initialTier);
        this.startDate = startDate;
        this.expiryDate = expiryDate;
        this.isActive = true;
    }

    public String getUserId() { return userId; }
    public String getPlanId() { return planId; }
    public PlanType getPlanType() { return planType; }
    
    public TierType getTierType() { return tierType.get(); }
    public void setTierType(TierType newTier) { this.tierType.set(newTier); }

    public LocalDateTime getStartDate() { return startDate; }
    public LocalDateTime getExpiryDate() { return expiryDate; }
    
    public boolean isActive() { 
        return isActive && LocalDateTime.now().isBefore(expiryDate); 
    }
    
    public void cancel() { this.isActive = false; }
}