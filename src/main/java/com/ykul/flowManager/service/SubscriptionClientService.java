package com.ykul.flowManager.service;

import com.ykul.flowManager.client.SubscriptionClient;
import com.ykul.flowManager.dto.SubscriptionDto;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SubscriptionClientService {

    private final SubscriptionClient subscriptionClient;

    @Cacheable(value = "subscriptions", key = "#login")
    public SubscriptionDto getSubscription(String login) {
        return subscriptionClient.getSubscription(login);
    }
}
