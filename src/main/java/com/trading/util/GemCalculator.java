package com.trading.util;

import com.trading.constants.RewardConstants;

public final class GemCalculator {

    private GemCalculator() {
    }

    public static int milestoneBonus(int tradeCount) {
        int bonus = 0;
        if (tradeCount == RewardConstants.FIVE_TRADE_MILESTONE) {
            bonus += RewardConstants.FIVE_TRADE_BONUS;
        }
        if (tradeCount == RewardConstants.TEN_TRADE_MILESTONE) {
            bonus += RewardConstants.TEN_TRADE_BONUS;
        }
        return bonus;
    }

    public static int streakBonus(int currentStreak) {
        return currentStreak > 0 && currentStreak % RewardConstants.STREAK_TARGET == 0
                ? RewardConstants.STREAK_BONUS
                : 0;
    }
}
