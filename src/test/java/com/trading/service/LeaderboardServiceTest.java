package com.trading.service;

import com.trading.domain.enums.UserRole;
import com.trading.domain.model.User;
import com.trading.repository.UserRepository;
import com.trading.repository.memory.InMemoryUserRepository;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class LeaderboardServiceTest {

    @Test
    void appliesCompetitionRankingWhenUsersHaveTiedGemCounts() {
        UserRepository userRepository = new InMemoryUserRepository();
        User anna = user("anna", 20);
        User ben = user("ben", 20);
        User chidi = user("chidi", 18);

        userRepository.save(chidi);
        userRepository.save(ben);
        userRepository.save(anna);

        LeaderboardService leaderboardService = new LeaderboardService(userRepository);
        var leaderboard = leaderboardService.getTopUsers(10);

        assertThat(leaderboard).extracting("username").containsExactly("anna", "ben", "chidi");
        assertThat(leaderboard).extracting("rank").containsExactly(1, 1, 3);
    }

    private User user(String username, int gems) {
        User user = new User(UUID.randomUUID(), username, username + "@example.com", "hash", UserRole.TRADER);
        user.awardGems(gems);
        return user;
    }
}
