package com.example.membershipservice.config;

import com.example.membershipservice.domain.entity.MembershipPlan;
import com.example.membershipservice.domain.entity.PlanBenefit;
import com.example.membershipservice.domain.entity.TierConfig;
import com.example.membershipservice.domain.enums.BenefitType;
import com.example.membershipservice.domain.enums.MembershipTier;
import com.example.membershipservice.domain.enums.PlanType;
import com.example.membershipservice.domain.repository.MembershipPlanRepository;
import com.example.membershipservice.domain.repository.TierConfigRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
public class MembershipDataLoader implements ApplicationRunner {

    private final TierConfigRepository tierConfigRepository;
    private final MembershipPlanRepository planRepository;

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        seedTierConfigs();
        seedPlans();
    }

    private void seedTierConfigs() {
        if (tierConfigRepository.count() > 0) return;

        tierConfigRepository.saveAll(List.of(
                TierConfig.builder()
                        .tier(MembershipTier.SILVER)
                        .minOrderCount(5)
                        .minMonthlyOrderValue(new BigDecimal("1000.00"))
                        .eligibleCohorts(null)
                        .displayName("Silver Member")
                        .displayDescription("Entry-level membership tier")
                        .sortOrder(1)
                        .build(),
                TierConfig.builder()
                        .tier(MembershipTier.GOLD)
                        .minOrderCount(15)
                        .minMonthlyOrderValue(new BigDecimal("5000.00"))
                        .eligibleCohorts(null)
                        .displayName("Gold Member")
                        .displayDescription("Mid-tier membership with enhanced benefits")
                        .sortOrder(2)
                        .build(),
                TierConfig.builder()
                        .tier(MembershipTier.PLATINUM)
                        .minOrderCount(30)
                        .minMonthlyOrderValue(new BigDecimal("15000.00"))
                        .eligibleCohorts("VIP,CORPORATE")
                        .displayName("Platinum Member")
                        .displayDescription("Premium tier with exclusive benefits")
                        .sortOrder(3)
                        .build()
        ));
    }

    private void seedPlans() {
        if (planRepository.count() > 0) return;

        MembershipPlan monthly = MembershipPlan.builder()
                .name("Monthly Plan")
                .planType(PlanType.MONTHLY)
                .price(new BigDecimal("299.00"))
                .durationDays(30)
                .description("Month-to-month membership")
                .isActive(true)
                .build();
        PlanBenefit monthlyDiscount = PlanBenefit.builder()
                .benefitType(BenefitType.PERCENTAGE_DISCOUNT)
                .benefitKey("CART_DISCOUNT_5")
                .benefitValue("5")
                .description("5% off all orders")
                .isActive(true)
                .build();
        monthly.getBenefits().add(monthlyDiscount);
        monthlyDiscount.setPlan(monthly);

        MembershipPlan quarterly = MembershipPlan.builder()
                .name("Quarterly Plan")
                .planType(PlanType.QUARTERLY)
                .price(new BigDecimal("799.00"))
                .durationDays(90)
                .description("3-month membership — save 11%")
                .isActive(true)
                .build();
        PlanBenefit quarterlyDiscount = PlanBenefit.builder()
                .benefitType(BenefitType.PERCENTAGE_DISCOUNT)
                .benefitKey("CART_DISCOUNT_10")
                .benefitValue("10")
                .description("10% off all orders")
                .isActive(true)
                .build();
        PlanBenefit quarterlyShipping = PlanBenefit.builder()
                .benefitType(BenefitType.FREE_SHIPPING)
                .benefitKey("FREE_SHIPPING")
                .benefitValue("true")
                .description("Free shipping on all orders")
                .isActive(true)
                .build();
        quarterly.getBenefits().addAll(List.of(quarterlyDiscount, quarterlyShipping));
        quarterlyDiscount.setPlan(quarterly);
        quarterlyShipping.setPlan(quarterly);

        MembershipPlan yearly = MembershipPlan.builder()
                .name("Yearly Plan")
                .planType(PlanType.YEARLY)
                .price(new BigDecimal("2499.00"))
                .durationDays(365)
                .description("Annual membership — best value, save 30%")
                .isActive(true)
                .build();
        PlanBenefit yearlyDiscount = PlanBenefit.builder()
                .benefitType(BenefitType.PERCENTAGE_DISCOUNT)
                .benefitKey("CART_DISCOUNT_15")
                .benefitValue("15")
                .description("15% off all orders")
                .isActive(true)
                .build();
        PlanBenefit yearlyShipping = PlanBenefit.builder()
                .benefitType(BenefitType.FREE_SHIPPING)
                .benefitKey("FREE_SHIPPING")
                .benefitValue("true")
                .description("Free shipping on all orders")
                .isActive(true)
                .build();
        PlanBenefit yearlyCoupon = PlanBenefit.builder()
                .benefitType(BenefitType.COUPON_CODE)
                .benefitKey("ANNUAL_COUPON")
                .benefitValue("ANNUAL20")
                .description("20% off coupon for special occasions")
                .isActive(true)
                .build();
        yearly.getBenefits().addAll(List.of(yearlyDiscount, yearlyShipping, yearlyCoupon));
        yearlyDiscount.setPlan(yearly);
        yearlyShipping.setPlan(yearly);
        yearlyCoupon.setPlan(yearly);

        planRepository.saveAll(List.of(monthly, quarterly, yearly));
    }
}
