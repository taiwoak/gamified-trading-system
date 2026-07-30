package com.trading.validator;

import com.trading.dto.request.RegisterRequest;
import com.trading.exception.DomainValidationException;
import org.springframework.stereotype.Component;

@Component
public class UserValidator {

    public void validateRegistration(RegisterRequest request) {
        if (request.username() == null || request.username().isBlank()) {
            throw new DomainValidationException("Username is required.");
        }
        if (request.email() == null || request.email().isBlank()) {
            throw new DomainValidationException("Email is required.");
        }
        if (!request.email().contains("@")) {
            throw new DomainValidationException("Email must be valid.");
        }
    }
}
