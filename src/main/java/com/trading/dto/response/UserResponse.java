package com.trading.dto.response;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String username,
        String email,
        int gemCount,
        int rank,
        int tradeCount,
        int currentStreak,
        String role
) {
}
