package com.trading.service;

import com.trading.domain.model.Portfolio;
import com.trading.domain.model.Trade;
import com.trading.dto.response.AnalyticsResponse;
import com.trading.repository.PortfolioRepository;
import com.trading.repository.TradeRepository;
import com.trading.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class AnalyticsService {

    private final TradeRepository tradeRepository;
    private final PortfolioRepository portfolioRepository;
    private final UserRepository userRepository;

    public AnalyticsService(
            TradeRepository tradeRepository,
            PortfolioRepository portfolioRepository,
            UserRepository userRepository
    ) {
        this.tradeRepository = tradeRepository;
        this.portfolioRepository = portfolioRepository;
        this.userRepository = userRepository;
    }

    public AnalyticsResponse getPortfolioInsights() {
        var trades = tradeRepository.findAll();
        String mostTradedAsset = trades.stream()
                .map(Trade::getTicker)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);

        var highestPortfolio = portfolioRepository.findAll()
                .stream()
                .max(Comparator.comparing(Portfolio::calculatePortfolioValue))
                .orElse(null);

        BigDecimal highestValue = highestPortfolio == null
                ? BigDecimal.ZERO
                : highestPortfolio.calculatePortfolioValue().add(highestPortfolio.getCashBalance());

        String owner = highestPortfolio == null
                ? null
                : userRepository.findById(highestPortfolio.getUserId())
                .map(user -> Objects.toString(user.getUsername(), null))
                .orElse(null);

        return new AnalyticsResponse(mostTradedAsset, highestValue, owner, trades.size());
    }
}
