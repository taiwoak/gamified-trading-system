package com.trading.service;

import com.trading.domain.enums.TradeStatus;
import com.trading.domain.enums.TradeType;
import com.trading.domain.model.MarketAsset;
import com.trading.domain.model.Portfolio;
import com.trading.domain.model.Trade;
import com.trading.domain.model.User;
import com.trading.dto.request.TradeRequest;
import com.trading.repository.TradeRepository;
import com.trading.repository.UserRepository;
import com.trading.validator.TradeValidator;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class TradingService {

    private final UserService userService;
    private final UserRepository userRepository;
    private final PortfolioService portfolioService;
    private final AssetPricingService assetPricingService;
    private final GamificationService gamificationService;
    private final LeaderboardService leaderboardService;
    private final TradeRepository tradeRepository;
    private final TradeValidator tradeValidator;

    public TradingService(
            UserService userService,
            UserRepository userRepository,
            PortfolioService portfolioService,
            AssetPricingService assetPricingService,
            GamificationService gamificationService,
            LeaderboardService leaderboardService,
            TradeRepository tradeRepository,
            TradeValidator tradeValidator
    ) {
        this.userService = userService;
        this.userRepository = userRepository;
        this.portfolioService = portfolioService;
        this.assetPricingService = assetPricingService;
        this.gamificationService = gamificationService;
        this.leaderboardService = leaderboardService;
        this.tradeRepository = tradeRepository;
        this.tradeValidator = tradeValidator;
    }

    public synchronized Trade executeTrade(String username, TradeRequest request) {
        User user = userService.getByUsername(username);
        Portfolio portfolio = portfolioService.getPortfolioByUserId(user.getId());
        MarketAsset asset = assetPricingService.getActiveByTicker(request.ticker());
        tradeValidator.validate(request, asset);

        if (request.type() == TradeType.BUY) {
            portfolio.debit(asset.getCurrentPrice().multiply(request.quantity()));
            portfolio.addOrIncreaseAsset(asset, request.quantity());
        } else {
            portfolio.reduceAsset(asset, request.quantity());
            portfolio.credit(asset.getCurrentPrice().multiply(request.quantity()));
        }

        int awardedGems = gamificationService.rewardForSuccessfulTrade(user);
        portfolioService.save(portfolio);
        userRepository.save(user);
        leaderboardService.refreshRanks();

        Trade trade = new Trade(
                UUID.randomUUID(),
                user.getId(),
                portfolio.getId(),
                asset.getId(),
                asset.getTicker(),
                request.type(),
                request.quantity(),
                asset.getCurrentPrice(),
                awardedGems,
                TradeStatus.COMPLETED,
                Instant.now()
        );

        return tradeRepository.save(trade);
    }

    public List<Trade> listTrades(String username) {
        User user = userService.getByUsername(username);
        return tradeRepository.findByUserId(user.getId());
    }
}
