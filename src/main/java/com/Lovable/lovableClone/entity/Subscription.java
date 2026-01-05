package com.Lovable.lovableClone.entity;

import com.Lovable.lovableClone.enums.SubscriptionStatus;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter
@Setter
@FieldDefaults(level= AccessLevel.PRIVATE)
public class Subscription {

    Long id;

    User user;

    Plan plan;

    String stripeCustomerId;

    String stripeSubscriptionId;

    SubscriptionStatus subscriptionStatus;

    Instant currentPerionStart;
    Instant currentPeriodEnd;
    Boolean cancelAtPeriodEnd=false;
    Instant createdAt;
    Instant updatedAt;
}
