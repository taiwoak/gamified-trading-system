package com.trading.service;

import com.trading.exception.DomainValidationException;
import org.springframework.stereotype.Service;

@Service
public class ValidationService {

    public void requireCurrentUser(String username) {
        if (username == null || username.isBlank()) {
            throw new DomainValidationException("Authenticated username is required.");
        }
    }
}
