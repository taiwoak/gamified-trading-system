package com.trading.service;

import com.trading.domain.model.Portfolio;
import com.trading.domain.model.User;
import com.trading.dto.request.CreatePortfolioRequest;
import com.trading.exception.DomainValidationException;
import com.trading.exception.PortfolioNotFoundException;
import com.trading.repository.AssetRepository;
import com.trading.repository.PortfolioRepository;
import com.trading.validator.PortfolioValidator;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class PortfolioService {

    private final PortfolioRepository portfolioRepository;
    private final AssetRepository assetRepository;
    private final UserService userService;
    private final PortfolioValidator portfolioValidator;

    public PortfolioService(
            PortfolioRepository portfolioRepository,
            AssetRepository assetRepository,
            UserService userService,
            PortfolioValidator portfolioValidator
    ) {
        this.portfolioRepository = portfolioRepository;
        this.assetRepository = assetRepository;
        this.userService = userService;
        this.portfolioValidator = portfolioValidator;
    }

    public Portfolio createPortfolio(String username, CreatePortfolioRequest request) {
        portfolioValidator.validateCreate(request);
        User user = userService.getByUsername(username);
        if (portfolioRepository.existsByUserId(user.getId())) {
            throw new DomainValidationException("User already has a portfolio.");
        }

        Portfolio portfolio = new Portfolio(UUID.randomUUID(), user.getId(), request.initialBalance());
        return portfolioRepository.save(portfolio);
    }

    public Portfolio getPortfolio(String username) {
        User user = userService.getByUsername(username);
        Portfolio portfolio = getPortfolioByUserId(user.getId());
        portfolio.refreshPrices(assetRepository.findAll());
        return portfolioRepository.save(portfolio);
    }

    public Portfolio getPortfolioByUserId(UUID userId) {
        return portfolioRepository.findByUserId(userId)
                .orElseThrow(() -> new PortfolioNotFoundException("Portfolio not found."));
    }

    public Portfolio save(Portfolio portfolio) {
        return portfolioRepository.save(portfolio);
    }
}
