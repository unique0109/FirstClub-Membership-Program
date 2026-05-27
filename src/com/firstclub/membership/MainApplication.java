package com.firstclub.membership;

import com.firstclub.membership.engine.DefaultTierEvaluationRule;
import com.firstclub.membership.model.*;
import com.firstclub.membership.repository.MembershipRepository;
import com.firstclub.membership.service.MembershipService;

import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MainApplication {
    public static void main(String[] args) throws InterruptedException {
        MembershipRepository repository = new MembershipRepository();
        DefaultTierEvaluationRule ruleEngine = new DefaultTierEvaluationRule();
        MembershipService service = new MembershipService(repository, ruleEngine);

        System.out.println("=================================================");
        System.out.println("  1. DISPLAYING CONFIGURABLE MEMBERSHIP PLANS    ");
        System.out.println("=================================================");
        List<MembershipPlan> activePlans = service.getAvailablePlans();
        for (MembershipPlan plan : activePlans) {
            System.out.printf("Plan Code: %s | Duration: %s | Base Tier: %s | Cost: $%s\n",
                    plan.getId(), plan.getPlanType(), plan.getTierType(), plan.getPrice());
        }

        System.out.println("\n=================================================");
        System.out.println("  2. SIMULATING USER SIGNUP & INITIALIZATION     ");
        System.out.println("=================================================");
        String userId = "USER_9921";
        UserMembership session = service.subscribe(userId, "P_MONTHLY_SILVER");
        System.out.printf("User Registration Successful! Active Tier: %s, Expiry Date: %s\n", 
                session.getTierType(), session.getExpiryDate());

        System.out.println("\n=================================================");
        System.out.println("  3. DYNAMIC MULTI-THREADED UPGRADE SIMULATION   ");
        System.out.println("=================================================");
        // Simulate high traffic or race conditions on the same user account using multiple threads
        ExecutorService concurrentExecutor = Executors.newFixedThreadPool(3);

        // Thread A: Processing a webhook showing high transaction volume
        Runnable taskA = () -> {
            UserActivitySnapshot snapshot = new UserActivitySnapshot(25, new BigDecimal("12500"), "STANDARD");
            service.processMembershipEvaluationHook(userId, snapshot);
        };

        // Thread B: Manual adjustment request coming from Customer Support
        Runnable taskB = () -> {
            service.changeTierManual(userId, TierType.GOLD);
        };

        // Thread C: Processing an alternative transaction webhook
        Runnable taskC = () -> {
            UserActivitySnapshot snapshot = new UserActivitySnapshot(2, new BigDecimal("150"), "VIP_COHORT");
            service.processMembershipEvaluationHook(userId, snapshot);
        };

        // Fire all actions concurrently
        concurrentExecutor.submit(taskA);
        concurrentExecutor.submit(taskB);
        concurrentExecutor.submit(taskC);

        concurrentExecutor.shutdown();
        concurrentExecutor.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("\n=================================================");
        System.out.println("  4. RECONCILING FINAL MEMORY STATE              ");
        System.out.println("=================================================");
        service.trackCurrentMembership(userId).ifPresent(finalState -> {
            System.out.println("Final System Confirmed Tier Level: " + finalState.getTierType());
            service.getActiveBenefits(userId).ifPresent(benefits -> {
                System.out.println("Allocated Discount Rate: " + benefits.getDiscountPercentage() + "%");
                System.out.println("Early Sales Access Provisioned: " + benefits.isEarlyAccessToSales());
                System.out.println("Current Active Promo Voucher: " + benefits.getDynamicPerks().get("COUPON"));
            });
        });
        
        System.out.println("\n=================================================");
        System.out.println("  5. SUBSCRIPTION CANCELLATION                   ");
        System.out.println("=================================================");
        service.cancelSubscription(userId);
        System.out.println("Is user subscription active? " + service.trackCurrentMembership(userId).get().isActive());
    }
}