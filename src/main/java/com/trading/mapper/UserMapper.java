package com.trading.mapper;

import com.trading.domain.model.User;
import com.trading.dto.response.UserResponse;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getGemCount(),
                user.getRank(),
                user.getTradeCount(),
                user.getCurrentStreak(),
                user.getRole().name()
        );
    }
}
