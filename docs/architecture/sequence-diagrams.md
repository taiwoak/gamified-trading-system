# Sequence Diagrams

## Register And Login

```mermaid
sequenceDiagram
    participant Client
    participant AuthController
    participant AuthService
    participant UserRepository
    participant JwtService

    Client->>AuthController: POST /api/v1/auth/register
    AuthController->>AuthService: register(request)
    AuthService->>UserRepository: existsByUsername / existsByEmail
    AuthService->>UserRepository: save(user)
    AuthService-->>AuthController: User
    AuthController-->>Client: 201 ApiResponse<UserResponse>

    Client->>AuthController: POST /api/v1/auth/login
    AuthController->>AuthService: login(request)
    AuthService->>UserRepository: findByUsername(username)
    AuthService->>JwtService: generateToken(user)
    AuthService-->>AuthController: JwtResponse
    AuthController-->>Client: 200 ApiResponse<JwtResponse>
```

## Create Portfolio

```mermaid
sequenceDiagram
    participant Client
    participant JwtFilter
    participant PortfolioController
    participant PortfolioService
    participant UserService
    participant PortfolioRepository

    Client->>JwtFilter: Authorization Bearer token
    JwtFilter->>JwtFilter: validate JWT and set security context
    Client->>PortfolioController: POST /api/v1/portfolios
    PortfolioController->>PortfolioService: createPortfolio(username, request)
    PortfolioService->>UserService: getByUsername(username)
    PortfolioService->>PortfolioRepository: existsByUserId(userId)
    PortfolioService->>PortfolioRepository: save(portfolio)
    PortfolioService-->>PortfolioController: Portfolio
    PortfolioController-->>Client: 201 ApiResponse<PortfolioResponse>
```

## Execute Buy Trade

```mermaid
sequenceDiagram
    participant Client
    participant TradeController
    participant TradingService
    participant PortfolioService
    participant AssetPricingService
    participant GamificationService
    participant LeaderboardService
    participant TradeRepository

    Client->>TradeController: POST /api/v1/trades
    TradeController->>TradingService: executeTrade(username, BUY BTC qty)
    TradingService->>PortfolioService: getPortfolioByUserId(userId)
    TradingService->>AssetPricingService: getActiveByTicker(BTC)
    TradingService->>TradingService: validate cash and quantity
    TradingService->>TradingService: debit cash and add PortfolioAsset
    TradingService->>GamificationService: rewardForSuccessfulTrade(user)
    GamificationService-->>TradingService: awarded gems
    TradingService->>LeaderboardService: refreshRanks()
    TradingService->>TradeRepository: save(completed trade)
    TradingService-->>TradeController: Trade
    TradeController-->>Client: 201 ApiResponse<TradeResponse>
```

## Execute Sell Trade

```mermaid
sequenceDiagram
    participant Client
    participant TradeController
    participant TradingService
    participant Portfolio
    participant GamificationService
    participant LeaderboardService
    participant TradeRepository

    Client->>TradeController: POST /api/v1/trades
    TradeController->>TradingService: executeTrade(username, SELL BTC qty)
    TradingService->>Portfolio: reduceAsset(asset, quantity)
    Portfolio-->>TradingService: updated holdings
    TradingService->>Portfolio: credit(sale proceeds)
    TradingService->>GamificationService: rewardForSuccessfulTrade(user)
    TradingService->>LeaderboardService: refreshRanks()
    TradingService->>TradeRepository: save(completed trade)
    TradingService-->>TradeController: Trade
    TradeController-->>Client: 201 ApiResponse<TradeResponse>
```

## Leaderboard Ranking

```mermaid
sequenceDiagram
    participant Client
    participant LeaderboardController
    participant LeaderboardService
    participant UserRepository

    Client->>LeaderboardController: GET /api/v1/leaderboard?limit=10
    LeaderboardController->>LeaderboardService: getTopUsers(limit)
    LeaderboardService->>UserRepository: findAll()
    LeaderboardService->>LeaderboardService: sort by gem count descending
    LeaderboardService->>LeaderboardService: apply competition ranks
    LeaderboardService-->>LeaderboardController: List<LeaderboardResponse>
    LeaderboardController-->>Client: 200 ApiResponse<List<LeaderboardResponse>>
```

## Dynamic Price Update

```mermaid
sequenceDiagram
    participant Scheduler
    participant AssetPricingService
    participant AssetRepository
    participant PricingStrategy

    Scheduler->>AssetPricingService: updatePrices()
    AssetPricingService->>AssetRepository: findAll()
    loop active asset
        AssetPricingService->>PricingStrategy: nextPrice(currentPrice)
        PricingStrategy-->>AssetPricingService: simulated price
        AssetPricingService->>AssetRepository: save(asset)
    end
```
