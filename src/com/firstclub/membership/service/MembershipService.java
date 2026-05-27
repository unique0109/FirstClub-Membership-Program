package com.firstclub.membership.service;

import com.firstclub.membership.engine.TierEvaluationRule;
import com.firstclub.membership.model.*;
import com.firstclub.membership.repository.MembershipRepository;
import com.firstclub.membership.util.LockManager;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class MembershipService {
    private final MembershipRepository repository;
    private final TierEvaluationRule evaluationRule;
    private final LockManager lockManager = new LockManager();

    public MembershipService(MembershipRepository repository, TierEvaluationRule evaluationRule) {
        this.repository = repository;
        this.evaluationRule = evaluationRule;
    }

    public List<MembershipPlan> getAvailablePlans() {
        return repository.getAllPlans();
    }

    public UserMembership subscribe(String userId, String planId) {
        ReentrantReadWriteLock.WriteLock writeLock = lockManager.getLock(userId).writeLock();
        writeLock.lock();
        try {
            MembershipPlan plan = repository.getPlanById(planId)
                    .orElseThrow(() -> new IllegalArgumentException("Invalid plan ID specified."));

            LocalDateTime now = LocalDateTime.now();
            LocalDateTime expiry = now.plusMonths(plan.getPlanType().getMonths());

            UserMembership membership = new UserMembership(userId, planId, plan.getPlanType(), plan.getTierType(), now, expiry);
            repository.saveUserMembership(membership);
            return membership;
        } finally {
            writeLock.unlock();
        }
    }

    public UserMembership changeTierManual(String userId, TierType targetTier) {
        ReentrantReadWriteLock.WriteLock writeLock = lockManager.getLock(userId).writeLock();
        writeLock.lock();
        try {
            UserMembership membership = repository.getUserMembership(userId)
                    .orElseThrow(() -> new IllegalStateException("No active membership found to update."));

            if (!membership.isActive()) {
                throw new IllegalStateException("Cannot change tier on expired/cancelled membership.");
            }

            membership.setTierType(targetTier);
            return membership;
        } finally {
            writeLock.unlock();
        }
    }

    public void cancelSubscription(String userId) {
        ReentrantReadWriteLock.WriteLock writeLock = lockManager.getLock(userId).writeLock();
        writeLock.lock();
        try {
            UserMembership membership = repository.getUserMembership(userId)
                    .orElseThrow(() -> new IllegalStateException("Subscription record not located."));
            membership.cancel();
        } finally {
            writeLock.unlock();
        }
    }

    public Optional<UserMembership> trackCurrentMembership(String userId) {
        // Pure lock-free optimization using standard ConcurrentHashMap read guarantees
        return repository.getUserMembership(userId);
    }

    public Optional<TierBenefits> getActiveBenefits(String userId) {
        return repository.getUserMembership(userId)
                .filter(UserMembership::isActive)
                .flatMap(membership -> repository.getBenefitsForTier(membership.getTierType()));
    }

    /**
     * System hook responding to order updates. Evaluates upgrades based on recent user activity.
     */
    public void processMembershipEvaluationHook(String userId, UserActivitySnapshot snapshot) {
        ReentrantReadWriteLock.WriteLock writeLock = lockManager.getLock(userId).writeLock();
        writeLock.lock();
        try {
            repository.getUserMembership(userId).ifPresent(membership -> {
                if (membership.isActive()) {
                    TierType evaluatedTier = evaluationRule.evaluate(snapshot, membership.getTierType());
                    if (evaluatedTier != membership.getTierType()) {
                        System.out.println("[Engine Alert] Upgrading User " + userId + " from " + membership.getTierType() + " to " + evaluatedTier);
                        membership.setTierType(evaluatedTier);
                    }
                }
            });
        } finally {
            writeLock.unlock();
        }
    }
}