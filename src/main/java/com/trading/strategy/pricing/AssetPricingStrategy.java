package com.trading.strategy.pricing;

import java.math.BigDecimal;

public interface AssetPricingStrategy {

    BigDecimal nextPrice(BigDecimal currentPrice);
}
