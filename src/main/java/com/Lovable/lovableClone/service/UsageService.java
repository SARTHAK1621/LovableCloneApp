package com.Lovable.lovableClone.service;

import com.Lovable.lovableClone.dto.subscription.PlanLimitsResponse;
import com.Lovable.lovableClone.dto.subscription.UsageTodayResponse;

public interface UsageService {
    UsageTodayResponse getTodayUsageOfUser(Long userId);

    PlanLimitsResponse getCurrentSubscriptionLimitsOfUser(Long userId);
}

