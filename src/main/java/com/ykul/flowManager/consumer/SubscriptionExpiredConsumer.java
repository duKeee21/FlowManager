package com.ykul.flowManager.consumer;

import lombok.RequiredArgsConstructor;
import org.springframework.cache.CacheManager;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SubscriptionExpiredConsumer {

    private final CacheManager cacheManager;

    @KafkaListener(topics = "subscription-expired", containerFactory = "stringKafkaListenerContainerFactory")
    public void onSubscriptionExpired(String login) {

        var cache = cacheManager.getCache("subscriptions");
        if (cache!= null) {
            cache.evict(login);
        }
    }
}
