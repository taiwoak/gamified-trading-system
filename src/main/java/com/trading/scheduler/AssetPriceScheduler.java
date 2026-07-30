package com.trading.scheduler;

import com.trading.service.AssetPricingService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class AssetPriceScheduler {

    private final AssetPricingService assetPricingService;

    public AssetPriceScheduler(AssetPricingService assetPricingService) {
        this.assetPricingService = assetPricingService;
    }

    @Scheduled(fixedRateString = "${trading.asset-price-update-interval-ms:10000}")
    public void updatePrices() {
        assetPricingService.updatePrices();
    }
}
