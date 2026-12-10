package com.ykul.flowManager.client;

import com.ykul.flowManager.dto.SubscriptionDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "subscription-service", url = "${subscription.service.url}")
public interface SubscriptionClient {

    @GetMapping("/api/v1/subscriptions/{login}")
    SubscriptionDto getSubscription(@PathVariable String login);

}
