package com.trading.dto.response;

import java.math.BigDecimal;

public record UserStatsResponse(
        int gemCount,
        int rank,
        int tradeCount,
        BigDecimal portfolioValue,
        int streak
) {
}
