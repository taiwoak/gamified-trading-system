package com.trading.dto.response;

import java.math.BigDecimal;

public record AnalyticsResponse(
        String mostTradedAsset,
        BigDecimal highestPortfolioValue,
        String highestPortfolioOwner,
        long totalTrades
) {
}
