package com.trading.domain.model;

import com.trading.domain.enums.TradeStatus;
import com.trading.domain.enums.TradeType;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class Trade {

    private final UUID id;
    private final UUID userId;
    private final UUID portfolioId;
    private final UUID assetId;
    private final String ticker;
    private final TradeType type;
    private final BigDecimal quantity;
    private final BigDecimal price;
    private final BigDecimal totalAmount;
    private final int gemsAwarded;
    private final TradeStatus status;
    private final Instant createdAt;

    public Trade(
            UUID id,
            UUID userId,
            UUID portfolioId,
            UUID assetId,
            String ticker,
            TradeType type,
            BigDecimal quantity,
            BigDecimal price,
            int gemsAwarded,
            TradeStatus status,
            Instant createdAt
    ) {
        this.id = Objects.requireNonNull(id, "Trade id cannot be null");
        this.userId = Objects.requireNonNull(userId, "User id cannot be null");
        this.portfolioId = Objects.requireNonNull(portfolioId, "Portfolio id cannot be null");
        this.assetId = Objects.requireNonNull(assetId, "Asset id cannot be null");
        this.ticker = Objects.requireNonNull(ticker, "Ticker cannot be null");
        this.type = Objects.requireNonNull(type, "Trade type cannot be null");
        this.quantity = Objects.requireNonNull(quantity, "Quantity cannot be null");
        this.price = Objects.requireNonNull(price, "Price cannot be null");
        this.totalAmount = price.multiply(quantity);
        this.gemsAwarded = gemsAwarded;
        this.status = Objects.requireNonNull(status, "Trade status cannot be null");
        this.createdAt = Objects.requireNonNull(createdAt, "Created time cannot be null");
    }

    public UUID getId() {
        return id;
    }

    public UUID getUserId() {
        return userId;
    }

    public UUID getPortfolioId() {
        return portfolioId;
    }

    public UUID getAssetId() {
        return assetId;
    }

    public String getTicker() {
        return ticker;
    }

    public TradeType getType() {
        return type;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public int getGemsAwarded() {
        return gemsAwarded;
    }

    public TradeStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
