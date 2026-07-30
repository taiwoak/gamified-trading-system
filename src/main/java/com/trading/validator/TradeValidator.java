package com.trading.validator;

import com.trading.domain.model.MarketAsset;
import com.trading.dto.request.TradeRequest;
import com.trading.exception.DomainValidationException;
import com.trading.exception.InvalidTradeException;
import org.springframework.stereotype.Component;

@Component
public class TradeValidator {

    public void validate(TradeRequest request, MarketAsset asset) {
        if (request.type() == null) {
            throw new InvalidTradeException("Trade type is required.");
        }
        if (request.quantity() == null || request.quantity().signum() <= 0) {
            throw new InvalidTradeException("Trade quantity must be positive.");
        }
        if (asset == null || !asset.isActive()) {
            throw new InvalidTradeException("Asset is not available for trading.");
        }
        if (asset.getCurrentPrice().signum() <= 0) {
            throw new DomainValidationException("Asset price must be positive before trading.");
        }
    }
}
