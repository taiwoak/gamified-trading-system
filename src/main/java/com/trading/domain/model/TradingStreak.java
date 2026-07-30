package com.trading.domain.model;

import java.time.Instant;
import java.util.UUID;

public record TradingStreak(UUID userId, int currentStreak, Instant lastTradeAt) {
}
