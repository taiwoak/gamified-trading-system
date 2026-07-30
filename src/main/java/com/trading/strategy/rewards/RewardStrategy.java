package com.trading.strategy.rewards;

import com.trading.domain.model.User;

public interface RewardStrategy {

    int calculate(User user);
}
