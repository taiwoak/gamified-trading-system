package com.trading.validator;

import com.trading.dto.request.CreatePortfolioRequest;
import com.trading.exception.DomainValidationException;
import org.springframework.stereotype.Component;

@Component
public class PortfolioValidator {

    public void validateCreate(CreatePortfolioRequest request) {
        if (request.initialBalance() == null || request.initialBalance().signum() < 0) {
            throw new DomainValidationException("Initial balance cannot be negative.");
        }
    }
}
