package com.trading.mapper;

import com.trading.domain.model.Portfolio;
import com.trading.dto.response.PortfolioResponse;
import org.springframework.stereotype.Component;

@Component
public class PortfolioMapper {

    public PortfolioResponse toResponse(Portfolio portfolio) {
        var assets = portfolio.getAssets()
                .stream()
                .map(asset -> new PortfolioResponse.PortfolioAssetResponse(
                        asset.getAssetId(),
                        asset.getTicker(),
                        asset.getName(),
                        asset.getQuantity(),
                        asset.getPrice(),
                        asset.calculateMarketValue()
                ))
                .toList();

        var portfolioValue = portfolio.calculatePortfolioValue();
        return new PortfolioResponse(
                portfolio.getId(),
                portfolio.getUserId(),
                portfolio.getCashBalance(),
                portfolioValue,
                portfolio.getCashBalance().add(portfolioValue),
                assets
        );
    }
}
