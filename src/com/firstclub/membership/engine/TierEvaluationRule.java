package com.firstclub.membership.engine;

import com.firstclub.membership.model.TierType;
import com.firstclub.membership.model.UserActivitySnapshot;

public interface TierEvaluationRule {
    TierType evaluate(UserActivitySnapshot snapshot, TierType currentTier);
}