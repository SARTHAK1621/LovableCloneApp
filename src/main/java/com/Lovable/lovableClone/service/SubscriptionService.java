package com.Lovable.lovableClone.service;

import com.Lovable.lovableClone.dto.subscription.CheckoutRequest;
import com.Lovable.lovableClone.dto.subscription.CheckoutResponse;
import com.Lovable.lovableClone.dto.subscription.PortalResponse;
import com.Lovable.lovableClone.dto.subscription.SubscriptionResponse;

public interface SubscriptionService {
    SubscriptionResponse getCurrentSubscription(Long userId);

    CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId);

    PortalResponse openCustomerPortal(Long userId);
}
