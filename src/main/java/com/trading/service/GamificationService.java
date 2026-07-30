package com.trading.service;

import com.trading.constants.RewardConstants;
import com.trading.domain.model.User;
import com.trading.util.GemCalculator;
import com.trading.util.TimeUtils;
import org.springframework.stereotype.Service;

@Service
public class GamificationService {

    public int rewardForSuccessfulTrade(User user) {
        int currentStreak = user.recordSuccessfulTrade(TimeUtils.now());
        int awardedGems = RewardConstants.GEMS_PER_TRADE
                + GemCalculator.milestoneBonus(user.getTradeCount())
                + GemCalculator.streakBonus(currentStreak);
        user.awardGems(awardedGems);
        return awardedGems;
    }
}
