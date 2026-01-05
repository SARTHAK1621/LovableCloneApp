package com.Lovable.lovableClone.service.impl;

import com.Lovable.lovableClone.dto.subscription.PlanResponse;
import com.Lovable.lovableClone.service.PlanService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanServiceImpl implements PlanService {
    @Override
    public List<PlanResponse> getAllActivePlans() {
        return List.of();
    }
}
