package com.trading.domain.model;

import com.trading.exception.DomainValidationException;
import com.trading.exception.InsufficientAssetQuantityException;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public class PortfolioAsset {

    private final UUID assetId;
    private final String ticker;
    private final String name;
    private BigDecimal quantity;
    private BigDecimal price;

    public PortfolioAsset(UUID assetId, String ticker, String name, BigDecimal quantity, BigDecimal price) {
        this.assetId = Objects.requireNonNull(assetId, "Asset id cannot be null");
        this.ticker = validateRequired(ticker, "Ticker is required").toUpperCase();
        this.name = validateRequired(name, "Asset name is required");
        this.quantity = validatePositive(quantity, "Quantity must be positive.");
        this.price = validateNonNegative(price, "Price cannot be negative.");
    }

    public static PortfolioAsset fromMarketAsset(MarketAsset marketAsset, BigDecimal quantity) {
        return new PortfolioAsset(
                marketAsset.getId(),
                marketAsset.getTicker(),
                marketAsset.getName(),
                quantity,
                marketAsset.getCurrentPrice()
        );
    }

    public UUID getAssetId() {
        return assetId;
    }

    public String getTicker() {
        return ticker;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void increaseQuantity(BigDecimal amount) {
        quantity = quantity.add(validatePositive(amount, "Quantity must be positive."));
    }

    public void decreaseQuantity(BigDecimal amount) {
        BigDecimal validatedAmount = validatePositive(amount, "Quantity must be positive.");
        if (quantity.compareTo(validatedAmount) < 0) {
            throw new InsufficientAssetQuantityException("Insufficient asset quantity to complete this trade.");
        }
        quantity = quantity.subtract(validatedAmount);
    }

    public void refreshPrice(BigDecimal latestPrice) {
        price = validateNonNegative(latestPrice, "Price cannot be negative.");
    }

    public BigDecimal calculateMarketValue() {
        return quantity.multiply(price);
    }

    private String validateRequired(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new DomainValidationException(message);
        }
        return value.trim();
    }

    private BigDecimal validatePositive(BigDecimal amount, String message) {
        if (amount == null || amount.signum() <= 0) {
            throw new DomainValidationException(message);
        }
        return amount;
    }

    private BigDecimal validateNonNegative(BigDecimal amount, String message) {
        if (amount == null || amount.signum() < 0) {
            throw new DomainValidationException(message);
        }
        return amount;
    }
}
