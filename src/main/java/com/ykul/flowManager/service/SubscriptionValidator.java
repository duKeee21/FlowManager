package com.ykul.flowManager.service;

import com.ykul.flowManager.dto.SubscriptionDto;
import com.ykul.flowManager.exception.FileSizeLimitException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.unit.DataSize;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SubscriptionValidator {

    private final SubscriptionClientService subscriptionClientService;

    @Value("${subscription.max-free-file-size:100MB}")
    private DataSize maxFreeFileSize;

    public void validateUploadFile(String login, long fileSize) {
        SubscriptionDto sbscr = subscriptionClientService.getSubscription(login);

        boolean isPaidSubscription = "PAID".equals(sbscr.type())
                && !sbscr.expiresAt().isBefore(LocalDateTime.now());

        if (!isPaidSubscription && fileSize > maxFreeFileSize.toBytes()) {
            throw new FileSizeLimitException(
                    "Лимит без подписки: " + maxFreeFileSize.toMegabytes() + "Мб"
            );
        }
    }
}