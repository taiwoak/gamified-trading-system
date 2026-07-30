package com.trading.dto.request;

import com.trading.domain.enums.TradeType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record TradeRequest(
        @NotBlank String ticker,
        @NotNull TradeType type,
        @NotNull @DecimalMin("0.000001") BigDecimal quantity
) {
}
