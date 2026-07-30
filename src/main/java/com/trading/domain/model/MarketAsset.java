package com.trading.domain.model;

import com.trading.domain.enums.AssetCategory;
import com.trading.exception.DomainValidationException;
import com.trading.constants.ErrorMessages;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public class MarketAsset {

    private final UUID id;
    private final String ticker;
    private final String name;
    private final AssetCategory category;

    private BigDecimal previousPrice;
    private BigDecimal currentPrice;
    private long marketVolume;
    private boolean active;

    public MarketAsset(
            UUID id,
            String ticker,
            String name,
            AssetCategory category,
            BigDecimal currentPrice,
            long marketVolume
    ) {
        this.id = Objects.requireNonNull(id, "Asset id cannot be null");

        this.ticker = validateTicker(ticker);

        this.name = validateName(name);

        this.category = Objects.requireNonNull(category, "Category cannot be null");

        this.currentPrice = validatePrice(currentPrice);

        this.previousPrice = this.currentPrice;

        validateMarketVolume(marketVolume);
        this.marketVolume = marketVolume;

        this.active = true;
    }

    public UUID getId() {
        return id;
    }

    public String getTicker() {
        return ticker;
    }

    public String getName() {
        return name;
    }

    public AssetCategory getCategory() {
        return category;
    }

    public BigDecimal getCurrentPrice() {
        return currentPrice;
    }

    public BigDecimal getPreviousPrice() {
        return previousPrice;
    }

    public long getMarketVolume() {
        return marketVolume;
    }

    public boolean isActive() {
        return active;
    }

    public void updatePrice(BigDecimal newPrice) {

        BigDecimal validatedPrice = validatePrice(newPrice);

        this.previousPrice = this.currentPrice;
        this.currentPrice = validatedPrice;
    }

    public void updateMarketVolume(long volume) {

        validateMarketVolume(volume);

        this.marketVolume = volume;
    }

    public void activate() {
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
    }

    private String validateTicker(String ticker) {

        if (ticker == null || ticker.isBlank()) {
            throw new DomainValidationException(ErrorMessages.INVALID_TICKER);
        }

        return ticker.trim().toUpperCase();
    }

    private String validateName(String name) {

        if (name == null || name.isBlank()) {
            throw new DomainValidationException(ErrorMessages.INVALID_NAME);
        }

        return name.trim();
    }

    private BigDecimal validatePrice(BigDecimal price) {

        if (price == null) {
            throw new DomainValidationException(ErrorMessages.NULL_PRICE);
        }

        if (price.signum() < 0) {
            throw new DomainValidationException(ErrorMessages.INVALID_PRICE);
        }

        return price;
    }

    private void validateMarketVolume(long volume) {

        if (volume < 0) {
            throw new DomainValidationException(ErrorMessages.INVALID_MARKET_VOLUME);
        }
    }

    @Override
    public boolean equals(Object object) {

        if (this == object) {
            return true;
        }

        if (!(object instanceof MarketAsset other)) {
            return false;
        }

        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

}