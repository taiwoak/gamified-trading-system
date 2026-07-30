package com.trading.domain.model;

import java.util.UUID;

public record LeaderboardEntry(UUID userId, String username, int gemCount, int rank, int tradeCount) {
}
