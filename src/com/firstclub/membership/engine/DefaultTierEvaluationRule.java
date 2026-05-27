package com.firstclub.membership.engine;

import com.firstclub.membership.model.TierType;
import com.firstclub.membership.model.UserActivitySnapshot;
import java.math.BigDecimal;

public class DefaultTierEvaluationRule implements TierEvaluationRule {

    @Override
    public TierType evaluate(UserActivitySnapshot snapshot, TierType currentTier) {
        // Executive VIP Cohort immediately routes to Platinum
        if ("VIP_COHORT".equalsIgnoreCase(snapshot.getCohort())) {
            return TierType.PLATINUM;
        }

        // Evaluate milestones for Platinum
        if (snapshot.getOrderCountThisMonth() >= 20 || 
            snapshot.getTotalOrderValueThisMonth().compareTo(new BigDecimal("10000")) >= 0) {
            return TierType.PLATINUM;
        }

        // Evaluate milestones for Gold
        if (snapshot.getOrderCountThisMonth() >= 10 || 
            snapshot.getTotalOrderValueThisMonth().compareTo(new BigDecimal("4000")) >= 0) {
            // Do not degrade automatically if they are already Platinum
            return (currentTier == TierType.PLATINUM) ? TierType.PLATINUM : TierType.GOLD;
        }

        return currentTier;
    }
}