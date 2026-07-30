package com.trading.service;

import com.trading.domain.model.User;
import com.trading.dto.response.UserStatsResponse;
import com.trading.exception.UserNotFoundException;
import com.trading.repository.PortfolioRepository;
import com.trading.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PortfolioRepository portfolioRepository;
    private final LeaderboardService leaderboardService;

    public UserService(
            UserRepository userRepository,
            PortfolioRepository portfolioRepository,
            LeaderboardService leaderboardService
    ) {
        this.userRepository = userRepository;
        this.portfolioRepository = portfolioRepository;
        this.leaderboardService = leaderboardService;
    }

    public User getByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException("User not found."));
    }

    public User getById(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found."));
    }

    public UserStatsResponse getStats(String username) {
        leaderboardService.refreshRanks();
        User user = getByUsername(username);
        BigDecimal portfolioValue = portfolioRepository.findByUserId(user.getId())
                .map(portfolio -> portfolio.calculatePortfolioValue().add(portfolio.getCashBalance()))
                .orElse(BigDecimal.ZERO);

        return new UserStatsResponse(
                user.getGemCount(),
                user.getRank(),
                user.getTradeCount(),
                portfolioValue,
                user.getCurrentStreak()
        );
    }
}
