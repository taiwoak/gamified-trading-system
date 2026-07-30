package com.trading.dto.response;

public record JwtResponse(String token, long expiresIn, UserResponse user) {
}
