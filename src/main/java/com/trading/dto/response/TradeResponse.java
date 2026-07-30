package com.trading.dto.response;

import com.trading.domain.enums.TradeStatus;
import com.trading.domain.enums.TradeType;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record TradeResponse(
        UUID id,
        UUID userId,
        UUID portfolioId,
        UUID assetId,
        String ticker,
        TradeType type,
        BigDecimal quantity,
        BigDecimal price,
        BigDecimal totalAmount,
        int gemsAwarded,
        TradeStatus status,
        Instant createdAt
) {
}
