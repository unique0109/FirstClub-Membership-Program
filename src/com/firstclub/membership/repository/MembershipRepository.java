package com.firstclub.membership.repository;

import com.firstclub.membership.model.*;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class MembershipRepository {
    private final Map<String, MembershipPlan> plans = new ConcurrentHashMap<>();
    private final Map<TierType, TierBenefits> tierBenefitsConfig = new ConcurrentHashMap<>();
    private final Map<String, UserMembership> userMemberships = new ConcurrentHashMap<>();

    public MembershipRepository() {
        initializeMockData();
    }

    private void initializeMockData() {
        // Setup Plans
        plans.put("P_MONTHLY_SILVER", new MembershipPlan("P_MONTHLY_SILVER", PlanType.MONTHLY, TierType.SILVER, new BigDecimal("199")));
        plans.put("P_QUARTERLY_GOLD", new MembershipPlan("P_QUARTERLY_GOLD", PlanType.QUARTERLY, TierType.GOLD, new BigDecimal("499")));
        plans.put("P_YEARLY_PLATINUM", new MembershipPlan("P_YEARLY_PLATINUM", PlanType.YEARLY, TierType.PLATINUM, new BigDecimal("1499")));

        // Setup Configurable Tier Perks
        tierBenefitsConfig.put(TierType.SILVER, new TierBenefits(true, 5.0, false, false, Map.of("COUPON", "SILVER5")));
        tierBenefitsConfig.put(TierType.GOLD, new TierBenefits(true, 10.0, true, false, Map.of("COUPON", "GOLD10", "EARLY_ACCESS", "24_HOURS")));
        tierBenefitsConfig.put(TierType.PLATINUM, new TierBenefits(true, 15.0, true, true, Map.of("COUPON", "PLATINUM15", "EARLY_ACCESS", "48_HOURS")));
    }

    public List<MembershipPlan> getAllPlans() {
        return new ArrayList<>(plans.values());
    }

    public Optional<MembershipPlan> getPlanById(String planId) {
        return Optional.ofNullable(plans.get(planId));
    }

    public Optional<TierBenefits> getBenefitsForTier(TierType tierType) {
        return Optional.ofNullable(tierBenefitsConfig.get(tierType));
    }

    public void saveUserMembership(UserMembership membership) {
        userMemberships.put(membership.getUserId(), membership);
    }

    public Optional<UserMembership> getUserMembership(String userId) {
        return Optional.ofNullable(userMemberships.get(userId));
    }
}