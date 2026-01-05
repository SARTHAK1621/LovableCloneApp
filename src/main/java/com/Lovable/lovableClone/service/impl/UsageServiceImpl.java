package com.Lovable.lovableClone.service.impl;

import com.Lovable.lovableClone.dto.subscription.PlanLimitsResponse;
import com.Lovable.lovableClone.dto.subscription.UsageTodayResponse;
import com.Lovable.lovableClone.service.UsageService;
import org.springframework.stereotype.Service;

@Service
public class UsageServiceImpl implements UsageService {
    @Override
    public UsageTodayResponse getTodayUsageOfUser(Long userId) {
        return null;
    }

    @Override
    public PlanLimitsResponse getCurrentSubscriptionLimitsOfUser(Long userId) {
        return null;
    }
}
