package com.trading.service;

import com.trading.config.JwtConfig;
import com.trading.dto.request.LoginRequest;
import com.trading.dto.request.RegisterRequest;
import com.trading.exception.DuplicateUserException;
import com.trading.mapper.UserMapper;
import com.trading.repository.UserRepository;
import com.trading.repository.memory.InMemoryPortfolioRepository;
import com.trading.repository.memory.InMemoryUserRepository;
import com.trading.security.jwt.JwtService;
import com.trading.validator.PasswordValidator;
import com.trading.validator.UserValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AuthServiceTest {

    private AuthService authService;

    @BeforeEach
    void setUp() {
        UserRepository userRepository = new InMemoryUserRepository();
        LeaderboardService leaderboardService = new LeaderboardService(userRepository);
        JwtConfig jwtConfig = new JwtConfig();
        jwtConfig.setExpiration(3_600_000);

        authService = new AuthService(
                userRepository,
                new BCryptPasswordEncoder(),
                new PasswordValidator(),
                new UserValidator(),
                new UserMapper(),
                new JwtService(jwtConfig),
                leaderboardService
        );
    }

    @Test
    void registersAndLogsInUserWithJwtToken() {
        authService.register(new RegisterRequest("taiwo", "taiwo@example.com", "Password@123"));

        var login = authService.login(new LoginRequest("taiwo", "Password@123"));

        assertThat(login.token()).isNotBlank();
        assertThat(login.expiresIn()).isEqualTo(3600);
        assertThat(login.user().username()).isEqualTo("taiwo");
    }

    @Test
    void rejectsDuplicateUsername() {
        authService.register(new RegisterRequest("taiwo", "taiwo@example.com", "Password@123"));

        assertThatThrownBy(() -> authService.register(
                new RegisterRequest("taiwo", "another@example.com", "Password@123")
        )).isInstanceOf(DuplicateUserException.class);
    }
}
