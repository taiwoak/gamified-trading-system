package com.trading.dto.response;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record PortfolioResponse(
        UUID portfolioId,
        UUID userId,
        BigDecimal cashBalance,
        BigDecimal portfolioValue,
        BigDecimal totalAccountValue,
        List<PortfolioAssetResponse> assets
) {
    public record PortfolioAssetResponse(
            UUID assetId,
            String ticker,
            String name,
            BigDecimal quantity,
            BigDecimal price,
            BigDecimal marketValue
    ) {
    }
}
