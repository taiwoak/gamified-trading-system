package com.trading.validator;

import com.trading.exception.DomainValidationException;
import org.springframework.stereotype.Component;

@Component
public class PasswordValidator {

    public void validate(String password) {
        if (password == null || password.length() < 8) {
            throw new DomainValidationException("Password must be at least 8 characters.");
        }
        if (!password.matches(".*[A-Z].*")) {
            throw new DomainValidationException("Password must contain an uppercase letter.");
        }
        if (!password.matches(".*[a-z].*")) {
            throw new DomainValidationException("Password must contain a lowercase letter.");
        }
        if (!password.matches(".*\\d.*")) {
            throw new DomainValidationException("Password must contain a digit.");
        }
        if (!password.matches(".*[^A-Za-z0-9].*")) {
            throw new DomainValidationException("Password must contain a special character.");
        }
    }
}
