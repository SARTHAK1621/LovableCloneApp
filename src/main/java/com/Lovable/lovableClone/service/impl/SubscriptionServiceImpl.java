package com.Lovable.lovableClone.service.impl;

import com.Lovable.lovableClone.dto.subscription.CheckoutRequest;
import com.Lovable.lovableClone.dto.subscription.CheckoutResponse;
import com.Lovable.lovableClone.dto.subscription.PortalResponse;
import com.Lovable.lovableClone.dto.subscription.SubscriptionResponse;
import com.Lovable.lovableClone.service.SubscriptionService;
import org.springframework.stereotype.Service;

@Service
public class SubscriptionServiceImpl implements SubscriptionService {
    @Override
    public SubscriptionResponse getCurrentSubscription(Long userId) {
        return null;
    }

    @Override
    public CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId) {
        return null;
    }

    @Override
    public PortalResponse openCustomerPortal(Long userId) {
        return null;
    }
}
