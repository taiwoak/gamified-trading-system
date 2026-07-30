package com.trading.domain.events;

import com.trading.domain.model.Trade;

public record TradeCompletedEvent(Trade trade) {
}
