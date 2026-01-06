package com.Lovable.lovableClone.service;

import com.Lovable.lovableClone.dto.subscription.CheckoutRequest;
import com.Lovable.lovableClone.dto.subscription.CheckoutResponse;
import com.Lovable.lovableClone.dto.subscription.PortalResponse;
import com.stripe.model.StripeObject;

import java.util.Map;

public interface PaymentProcessor {
    CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request);

    PortalResponse openCustomerPortal(Long userId);

    void handleWebhookEvent(String type, StripeObject stripeObject, Map<String, String> metadata);
}
