package com.trading.dto.response;

import java.util.UUID;

public record LeaderboardResponse(UUID userId, String username, int gemCount, int rank, int tradeCount) {
}
