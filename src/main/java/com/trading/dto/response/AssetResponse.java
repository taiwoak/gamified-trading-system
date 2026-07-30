package com.trading.dto.response;

import com.trading.domain.enums.AssetCategory;

import java.math.BigDecimal;
import java.util.UUID;

public record AssetResponse(
        UUID assetId,
        String ticker,
        String name,
        AssetCategory category,
        BigDecimal currentPrice,
        BigDecimal previousPrice,
        long marketVolume,
        boolean active
) {
}
