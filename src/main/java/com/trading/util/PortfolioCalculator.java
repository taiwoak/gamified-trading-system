package com.trading.util;

import com.trading.domain.model.Portfolio;

import java.math.BigDecimal;

public final class PortfolioCalculator {

    private PortfolioCalculator() {
    }

    public static BigDecimal portfolioValue(Portfolio portfolio) {
        return portfolio.calculatePortfolioValue();
    }
}
