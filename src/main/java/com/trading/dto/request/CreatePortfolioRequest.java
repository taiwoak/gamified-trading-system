package com.trading.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CreatePortfolioRequest(@NotNull @DecimalMin("0.00") BigDecimal initialBalance) {
}
