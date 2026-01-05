package com.Lovable.lovableClone.service;
import java.util.List;
import com.Lovable.lovableClone.dto.subscription.PlanResponse;

public interface PlanService {
    List<PlanResponse> getAllActivePlans();
}
