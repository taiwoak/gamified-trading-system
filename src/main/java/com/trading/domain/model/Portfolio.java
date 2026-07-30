package com.trading.domain.model;

import com.trading.exception.DomainValidationException;
import com.trading.exception.InsufficientAssetQuantityException;
import com.trading.exception.InsufficientFundsException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

public class Portfolio {

    private final UUID id;
    private final UUID userId;
    private BigDecimal cashBalance;
    private final Map<UUID, PortfolioAsset> assets = new LinkedHashMap<>();

    public Portfolio(UUID id, UUID userId, BigDecimal cashBalance) {
        this.id = Objects.requireNonNull(id, "Portfolio id cannot be null");
        this.userId = Objects.requireNonNull(userId, "User id cannot be null");
        this.cashBalance = validateNonNegative(cashBalance, "Cash balance cannot be negative.");
    }

    public UUID getId() {
        return id;
    }

    public UUID getUserId() {
        return userId;
    }

    public BigDecimal getCashBalance() {
        return cashBalance;
    }

    public List<PortfolioAsset> getAssets() {
        return List.copyOf(assets.values());
    }

    public void debit(BigDecimal amount) {
        BigDecimal validatedAmount = validatePositive(amount, "Debit amount must be positive.");
        if (cashBalance.compareTo(validatedAmount) < 0) {
            throw new InsufficientFundsException("Insufficient funds to complete this trade.");
        }
        cashBalance = cashBalance.subtract(validatedAmount);
    }

    public void credit(BigDecimal amount) {
        cashBalance = cashBalance.add(validatePositive(amount, "Credit amount must be positive."));
    }

    public void addOrIncreaseAsset(MarketAsset marketAsset, BigDecimal quantity) {
        Objects.requireNonNull(marketAsset, "Market asset cannot be null");
        BigDecimal validatedQuantity = validatePositive(quantity, "Asset quantity must be positive.");

        assets.compute(marketAsset.getId(), (id, existingAsset) -> {
            if (existingAsset == null) {
                return PortfolioAsset.fromMarketAsset(marketAsset, validatedQuantity);
            }

            existingAsset.increaseQuantity(validatedQuantity);
            existingAsset.refreshPrice(marketAsset.getCurrentPrice());
            return existingAsset;
        });
    }

    public void reduceAsset(MarketAsset marketAsset, BigDecimal quantity) {
        Objects.requireNonNull(marketAsset, "Market asset cannot be null");
        BigDecimal validatedQuantity = validatePositive(quantity, "Asset quantity must be positive.");

        PortfolioAsset existingAsset = assets.get(marketAsset.getId());
        if (existingAsset == null) {
            throw new InsufficientAssetQuantityException("Asset is not present in this portfolio.");
        }

        existingAsset.decreaseQuantity(validatedQuantity);
        existingAsset.refreshPrice(marketAsset.getCurrentPrice());

        if (existingAsset.getQuantity().compareTo(BigDecimal.ZERO) == 0) {
            assets.remove(marketAsset.getId());
        }
    }

    public void refreshPrices(List<MarketAsset> marketAssets) {
        Map<UUID, MarketAsset> latestAssets = new LinkedHashMap<>();
        for (MarketAsset marketAsset : marketAssets) {
            latestAssets.put(marketAsset.getId(), marketAsset);
        }

        for (PortfolioAsset asset : new ArrayList<>(assets.values())) {
            MarketAsset latestAsset = latestAssets.get(asset.getAssetId());
            if (latestAsset != null) {
                asset.refreshPrice(latestAsset.getCurrentPrice());
            }
        }
    }

    public BigDecimal calculatePortfolioValue() {
        return assets.values()
                .stream()
                .map(PortfolioAsset::calculateMarketValue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private BigDecimal validateNonNegative(BigDecimal amount, String message) {
        if (amount == null || amount.signum() < 0) {
            throw new DomainValidationException(message);
        }
        return amount;
    }

    private BigDecimal validatePositive(BigDecimal amount, String message) {
        if (amount == null || amount.signum() <= 0) {
            throw new DomainValidationException(message);
        }
        return amount;
    }
}
