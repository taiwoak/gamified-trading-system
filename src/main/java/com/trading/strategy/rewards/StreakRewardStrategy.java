package com.trading.strategy.rewards;

import com.trading.domain.model.User;
import com.trading.util.GemCalculator;
import org.springframework.stereotype.Component;

@Component
public class StreakRewardStrategy implements RewardStrategy {

    @Override
    public int calculate(User user) {
        return GemCalculator.streakBonus(user.getCurrentStreak());
    }
}
