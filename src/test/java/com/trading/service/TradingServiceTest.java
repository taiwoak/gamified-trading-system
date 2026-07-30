package com.trading.service;

import com.trading.domain.enums.AssetCategory;
import com.trading.domain.enums.TradeType;
import com.trading.domain.enums.UserRole;
import com.trading.domain.model.MarketAsset;
import com.trading.domain.model.Portfolio;
import com.trading.domain.model.Trade;
import com.trading.domain.model.User;
import com.trading.dto.request.CreatePortfolioRequest;
import com.trading.dto.request.TradeRequest;
import com.trading.exception.InsufficientFundsException;
import com.trading.repository.AssetRepository;
import com.trading.repository.PortfolioRepository;
import com.trading.repository.TradeRepository;
import com.trading.repository.UserRepository;
import com.trading.repository.memory.InMemoryAssetRepository;
import com.trading.repository.memory.InMemoryPortfolioRepository;
import com.trading.repository.memory.InMemoryTradeRepository;
import com.trading.repository.memory.InMemoryUserRepository;
import com.trading.validator.PortfolioValidator;
import com.trading.validator.TradeValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TradingServiceTest {

    private UserRepository userRepository;
    private PortfolioRepository portfolioRepository;
    private AssetRepository assetRepository;
    private TradeRepository tradeRepository;
    private PortfolioService portfolioService;
    private TradingService tradingService;
    private User taiwo;

    @BeforeEach
    void setUp() {
        userRepository = new InMemoryUserRepository();
        portfolioRepository = new InMemoryPortfolioRepository();
        assetRepository = new InMemoryAssetRepository();
        tradeRepository = new InMemoryTradeRepository();

        LeaderboardService leaderboardService = new LeaderboardService(userRepository);
        UserService userService = new UserService(userRepository, portfolioRepository, leaderboardService);
        portfolioService = new PortfolioService(
                portfolioRepository,
                assetRepository,
                userService,
                new PortfolioValidator()
        );
        AssetPricingService assetPricingService = new AssetPricingService(assetRepository);
        tradingService = new TradingService(
                userService,
                userRepository,
                portfolioService,
                assetPricingService,
                new GamificationService(),
                leaderboardService,
                tradeRepository,
                new TradeValidator()
        );

        taiwo = new User(UUID.randomUUID(), "taiwo", "taiwo@example.com", "hash", UserRole.TRADER);
        userRepository.save(taiwo);
        assetRepository.save(new MarketAsset(
                UUID.randomUUID(),
                "BTC",
                "Bitcoin",
                AssetCategory.CRYPTO,
                BigDecimal.valueOf(30000),
                1_000_000
        ));
        portfolioService.createPortfolio("taiwo", new CreatePortfolioRequest(BigDecimal.valueOf(100000)));
    }

    @Test
    void buyAndSellUpdateCashHoldingsTradeHistoryAndGems() {
        Trade buy = tradingService.executeTrade("taiwo", new TradeRequest("BTC", TradeType.BUY, BigDecimal.ONE));
        Portfolio portfolioAfterBuy = portfolioService.getPortfolioByUserId(taiwo.getId());

        assertThat(buy.getGemsAwarded()).isEqualTo(1);
        assertThat(portfolioAfterBuy.getCashBalance()).isEqualByComparingTo("70000");
        assertThat(portfolioAfterBuy.getAssets()).hasSize(1);
        assertThat(portfolioAfterBuy.getAssets().getFirst().getQuantity()).isEqualByComparingTo("1");

        Trade sell = tradingService.executeTrade("taiwo", new TradeRequest("BTC", TradeType.SELL, BigDecimal.valueOf(0.25)));
        Portfolio portfolioAfterSell = portfolioService.getPortfolioByUserId(taiwo.getId());

        assertThat(sell.getGemsAwarded()).isEqualTo(1);
        assertThat(portfolioAfterSell.getCashBalance()).isEqualByComparingTo("77500.00");
        assertThat(portfolioAfterSell.getAssets().getFirst().getQuantity()).isEqualByComparingTo("0.75");
        assertThat(taiwo.getGemCount()).isEqualTo(2);
        assertThat(taiwo.getTradeCount()).isEqualTo(2);
        assertThat(tradeRepository.findByUserId(taiwo.getId())).hasSize(2);
    }

    @Test
    void tenTradesAwardBaseMilestoneAndStreakGems() {
        assetRepository.save(new MarketAsset(
                UUID.randomUUID(),
                "PENNY",
                "Penny Stock",
                AssetCategory.STOCK,
                BigDecimal.ONE,
                100_000
        ));

        for (int i = 0; i < 10; i++) {
            tradingService.executeTrade("taiwo", new TradeRequest("PENNY", TradeType.BUY, BigDecimal.ONE));
        }

        assertThat(taiwo.getTradeCount()).isEqualTo(10);
        assertThat(taiwo.getGemCount()).isEqualTo(34);
        assertThat(taiwo.getRank()).isEqualTo(1);
    }

    @Test
    void buyFailsWhenCashBalanceIsInsufficient() {
        assertThatThrownBy(() -> tradingService.executeTrade(
                "taiwo",
                new TradeRequest("BTC", TradeType.BUY, BigDecimal.valueOf(10))
        )).isInstanceOf(InsufficientFundsException.class);
    }
}
