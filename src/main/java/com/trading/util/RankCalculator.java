package com.trading.util;

import com.trading.domain.model.User;

import java.util.Comparator;
import java.util.List;

public final class RankCalculator {

    private RankCalculator() {
    }

    public static List<User> applyCompetitionRanks(List<User> users) {
        List<User> sortedUsers = users.stream()
                .sorted(Comparator.comparingInt(User::getGemCount).reversed()
                        .thenComparing(User::getUsername))
                .toList();

        int previousGemCount = Integer.MIN_VALUE;
        int currentRank = 0;
        for (int index = 0; index < sortedUsers.size(); index++) {
            User user = sortedUsers.get(index);
            if (user.getGemCount() != previousGemCount) {
                currentRank = index + 1;
                previousGemCount = user.getGemCount();
            }
            user.setRank(currentRank);
        }
        return sortedUsers;
    }
}
