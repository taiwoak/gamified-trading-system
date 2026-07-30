package com.trading.service;

import com.trading.domain.model.MarketAsset;
import com.trading.dto.request.AddAssetRequest;
import com.trading.exception.AssetNotFoundException;
import com.trading.exception.DomainValidationException;
import com.trading.repository.AssetRepository;
import com.trading.util.AssetPriceGenerator;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AssetPricingService {

    private final AssetRepository assetRepository;

    public AssetPricingService(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    public MarketAsset addAsset(AddAssetRequest request) {
        if (assetRepository.findByTicker(request.ticker()).isPresent()) {
            throw new DomainValidationException("Asset ticker already exists.");
        }

        MarketAsset asset = new MarketAsset(
                UUID.randomUUID(),
                request.ticker(),
                request.name(),
                request.category(),
                request.currentPrice(),
                request.marketVolume()
        );
        return assetRepository.save(asset);
    }

    public MarketAsset save(MarketAsset asset) {
        return assetRepository.save(asset);
    }

    public MarketAsset getByTicker(String ticker) {
        return assetRepository.findByTicker(ticker)
                .orElseThrow(() -> new AssetNotFoundException("Asset not found."));
    }

    public MarketAsset getActiveByTicker(String ticker) {
        MarketAsset asset = getByTicker(ticker);
        if (!asset.isActive()) {
            throw new AssetNotFoundException("Asset is not active.");
        }
        return asset;
    }

    public MarketAsset getById(UUID assetId) {
        return assetRepository.findById(assetId)
                .orElseThrow(() -> new AssetNotFoundException("Asset not found."));
    }

    public List<MarketAsset> listAssets() {
        return assetRepository.findAll();
    }

    public void deactivate(UUID assetId) {
        MarketAsset asset = getById(assetId);
        asset.deactivate();
        assetRepository.save(asset);
    }

    public void updatePrices() {
        assetRepository.findAll().stream()
                .filter(MarketAsset::isActive)
                .forEach(asset -> {
                    asset.updatePrice(AssetPriceGenerator.nextPrice(asset.getCurrentPrice()));
                    assetRepository.save(asset);
                });
    }
}
