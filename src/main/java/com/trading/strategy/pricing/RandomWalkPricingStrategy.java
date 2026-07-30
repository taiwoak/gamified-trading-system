package com.trading.strategy.pricing;

import com.trading.util.AssetPriceGenerator;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class RandomWalkPricingStrategy implements AssetPricingStrategy {

    @Override
    public BigDecimal nextPrice(BigDecimal currentPrice) {
        return AssetPriceGenerator.nextPrice(currentPrice);
    }
}
