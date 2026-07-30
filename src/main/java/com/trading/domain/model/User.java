package com.trading.domain.model;

import com.trading.domain.enums.UserRole;
import com.trading.exception.DomainValidationException;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class User {

    private final UUID id;
    private final String username;
    private final String email;
    private final String passwordHash;
    private final UserRole role;

    private int gemCount;
    private int rank;
    private int tradeCount;
    private int currentStreak;
    private Instant lastTradeAt;

    public User(UUID id, String username, String email, String passwordHash, UserRole role) {
        this.id = Objects.requireNonNull(id, "User id cannot be null");
        this.username = validateRequired(username, "Username is required");
        this.email = validateRequired(email, "Email is required").toLowerCase();
        this.passwordHash = validateRequired(passwordHash, "Password hash is required");
        this.role = Objects.requireNonNull(role, "Role cannot be null");
        this.rank = 0;
    }

    public UUID getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public UserRole getRole() {
        return role;
    }

    public int getGemCount() {
        return gemCount;
    }

    public int getRank() {
        return rank;
    }

    public int getTradeCount() {
        return tradeCount;
    }

    public int getCurrentStreak() {
        return currentStreak;
    }

    public Instant getLastTradeAt() {
        return lastTradeAt;
    }

    public void awardGems(int gems) {
        if (gems < 0) {
            throw new DomainValidationException("Gems cannot be negative.");
        }
        this.gemCount += gems;
    }

    public int recordSuccessfulTrade(Instant tradeTime) {
        this.tradeCount++;
        this.currentStreak++;
        this.lastTradeAt = Objects.requireNonNull(tradeTime, "Trade time cannot be null");
        return this.currentStreak;
    }

    public void resetStreak() {
        this.currentStreak = 0;
    }

    public void setRank(int rank) {
        if (rank < 0) {
            throw new DomainValidationException("Rank cannot be negative.");
        }
        this.rank = rank;
    }

    private String validateRequired(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new DomainValidationException(message);
        }
        return value.trim();
    }
}
