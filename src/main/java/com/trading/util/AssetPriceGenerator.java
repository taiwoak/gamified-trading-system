package com.trading.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.concurrent.ThreadLocalRandom;

public final class AssetPriceGenerator {

    private static final BigDecimal MIN_PRICE = BigDecimal.valueOf(0.01);

    private AssetPriceGenerator() {
    }

    public static BigDecimal nextPrice(BigDecimal currentPrice) {
        double movement = ThreadLocalRandom.current().nextDouble(-0.03, 0.0301);
        BigDecimal multiplier = BigDecimal.ONE.add(BigDecimal.valueOf(movement));
        BigDecimal nextPrice = currentPrice.multiply(multiplier).setScale(2, RoundingMode.HALF_UP);
        return nextPrice.max(MIN_PRICE);
    }
}
