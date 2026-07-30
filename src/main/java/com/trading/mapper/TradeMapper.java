package com.trading.mapper;

import com.trading.domain.model.Trade;
import com.trading.dto.response.TradeResponse;
import org.springframework.stereotype.Component;

@Component
public class TradeMapper {

    public TradeResponse toResponse(Trade trade) {
        return new TradeResponse(
                trade.getId(),
                trade.getUserId(),
                trade.getPortfolioId(),
                trade.getAssetId(),
                trade.getTicker(),
                trade.getType(),
                trade.getQuantity(),
                trade.getPrice(),
                trade.getTotalAmount(),
                trade.getGemsAwarded(),
                trade.getStatus(),
                trade.getCreatedAt()
        );
    }
}
