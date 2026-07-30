package com.trading.service;

import com.trading.domain.model.User;
import com.trading.dto.response.LeaderboardResponse;
import com.trading.repository.UserRepository;
import com.trading.util.RankCalculator;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaderboardService {

    private final UserRepository userRepository;

    public LeaderboardService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<LeaderboardResponse> getTopUsers(int limit) {
        int normalizedLimit = limit <= 0 ? 10 : limit;
        return refreshRanks().stream()
                .limit(normalizedLimit)
                .map(this::toResponse)
                .toList();
    }

    public List<User> refreshRanks() {
        List<User> rankedUsers = RankCalculator.applyCompetitionRanks(userRepository.findAll());
        rankedUsers.forEach(userRepository::save);
        return rankedUsers;
    }

    private LeaderboardResponse toResponse(User user) {
        return new LeaderboardResponse(
                user.getId(),
                user.getUsername(),
                user.getGemCount(),
                user.getRank(),
                user.getTradeCount()
        );
    }
}
