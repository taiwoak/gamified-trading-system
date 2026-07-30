package com.trading.dto.request;

import com.trading.domain.enums.AssetCategory;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record AddAssetRequest(
        @NotBlank String ticker,
        @NotBlank String name,
        @NotNull AssetCategory category,
        @NotNull @DecimalMin("0.01") BigDecimal currentPrice,
        @Min(0) long marketVolume
) {
}
