package com.trading.bootstrap;

import com.trading.domain.enums.AssetCategory;
import com.trading.domain.model.MarketAsset;
import com.trading.service.AssetPricingService;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Component
public class AssetLoader {

    private final AssetPricingService assetPricingService;

    public AssetLoader(AssetPricingService assetPricingService) {
        this.assetPricingService = assetPricingService;
    }

    public void loadInitialAssets() {
        if (!assetPricingService.listAssets().isEmpty()) {
            return;
        }

        initialAssets().forEach(assetPricingService::save);
    }

    private List<MarketAsset> initialAssets() {
        return List.of(
                new MarketAsset(UUID.randomUUID(), "BTC", "Bitcoin", AssetCategory.CRYPTO, BigDecimal.valueOf(30000), 1_000_000),
                new MarketAsset(UUID.randomUUID(), "ETH", "Ethereum", AssetCategory.CRYPTO, BigDecimal.valueOf(1800), 1_500_000),
                new MarketAsset(UUID.randomUUID(), "AAPL", "Apple", AssetCategory.STOCK, BigDecimal.valueOf(210), 500_000),
                new MarketAsset(UUID.randomUUID(), "GLD", "Gold", AssetCategory.COMMODITY, BigDecimal.valueOf(2400), 250_000),
                new MarketAsset(UUID.randomUUID(), "SPY", "S&P 500 ETF", AssetCategory.ETF, BigDecimal.valueOf(560), 750_000)
        );
    }
}
