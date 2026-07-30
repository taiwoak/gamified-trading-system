package com.trading.service;

import com.trading.domain.enums.UserRole;
import com.trading.domain.model.User;
import com.trading.dto.request.LoginRequest;
import com.trading.dto.request.RegisterRequest;
import com.trading.dto.response.JwtResponse;
import com.trading.exception.DuplicateUserException;
import com.trading.exception.UnauthorizedException;
import com.trading.mapper.UserMapper;
import com.trading.repository.UserRepository;
import com.trading.security.jwt.JwtService;
import com.trading.validator.PasswordValidator;
import com.trading.validator.UserValidator;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final PasswordValidator passwordValidator;
    private final UserValidator userValidator;
    private final UserMapper userMapper;
    private final JwtService jwtService;
    private final LeaderboardService leaderboardService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            PasswordValidator passwordValidator,
            UserValidator userValidator,
            UserMapper userMapper,
            JwtService jwtService,
            LeaderboardService leaderboardService
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.passwordValidator = passwordValidator;
        this.userValidator = userValidator;
        this.userMapper = userMapper;
        this.jwtService = jwtService;
        this.leaderboardService = leaderboardService;
    }

    public User register(RegisterRequest request) {
        userValidator.validateRegistration(request);
        passwordValidator.validate(request.password());

        if (userRepository.existsByUsername(request.username())) {
            throw new DuplicateUserException("Username already exists.");
        }
        if (userRepository.existsByEmail(request.email())) {
            throw new DuplicateUserException("Email already exists.");
        }

        User user = new User(
                UUID.randomUUID(),
                request.username(),
                request.email(),
                passwordEncoder.encode(request.password()),
                UserRole.TRADER
        );

        userRepository.save(user);
        leaderboardService.refreshRanks();
        return user;
    }

    public JwtResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new UnauthorizedException("Invalid username or password."));

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new UnauthorizedException("Invalid username or password.");
        }

        return new JwtResponse(
                jwtService.generateToken(user),
                jwtService.getExpirationSeconds(),
                userMapper.toResponse(user)
        );
    }
}
