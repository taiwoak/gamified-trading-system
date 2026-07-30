package com.trading.strategy.rewards;

import com.trading.constants.RewardConstants;
import com.trading.domain.model.User;
import org.springframework.stereotype.Component;

@Component
public class TradeRewardStrategy implements RewardStrategy {

    @Override
    public int calculate(User user) {
        return RewardConstants.GEMS_PER_TRADE;
    }
}
