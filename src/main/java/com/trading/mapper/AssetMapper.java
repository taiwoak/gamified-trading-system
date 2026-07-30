package com.trading.mapper;

import com.trading.domain.model.MarketAsset;
import com.trading.dto.response.AssetResponse;
import org.springframework.stereotype.Component;

@Component
public class AssetMapper {

    public AssetResponse toResponse(MarketAsset asset) {
        return new AssetResponse(
                asset.getId(),
                asset.getTicker(),
                asset.getName(),
                asset.getCategory(),
                asset.getCurrentPrice(),
                asset.getPreviousPrice(),
                asset.getMarketVolume(),
                asset.isActive()
        );
    }
}
