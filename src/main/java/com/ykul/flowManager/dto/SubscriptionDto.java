package com.ykul.flowManager.dto;

import java.time.LocalDateTime;

public record SubscriptionDto(
        String login,
        String type,
        LocalDateTime expiresAt
) {}