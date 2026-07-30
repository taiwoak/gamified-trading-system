package com.trading.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record SellAssetRequest(@NotBlank String ticker, @NotNull @DecimalMin("0.000001") BigDecimal quantity) {
}
