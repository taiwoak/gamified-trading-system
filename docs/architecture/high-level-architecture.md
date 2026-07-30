# High-Level Architecture

The Gamified Trading System is a Spring Boot 3 backend implemented with in-memory repositories, JWT authentication, and layered application structure. It is intentionally simple enough for an assessment, while keeping clear seams for later database or event-driven extensions.

## Responsibilities By Layer

```mermaid
flowchart TD
    Client["Client / Postman / Swagger"] --> Controller["REST Controllers"]
    Controller --> Validator["Request Validation"]
    Controller --> Service["Application Services"]
    Service --> Repository["In-Memory Repositories"]
    Service --> Domain["Domain Models"]
    Service --> Mapper["Mappers"]
    Mapper --> DTO["Response DTOs"]
    Repository --> Domain
```

## Runtime Components

```mermaid
flowchart LR
    AuthController["AuthController"] --> AuthService["AuthService"]
    UserController["UserController"] --> UserService["UserService"]
    PortfolioController["PortfolioController"] --> PortfolioService["PortfolioService"]
    TradeController["TradeController"] --> TradingService["TradingService"]
    AssetController["AssetController"] --> AssetPricingService["AssetPricingService"]
    LeaderboardController["LeaderboardController"] --> LeaderboardService["LeaderboardService"]
    AnalyticsController["AnalyticsController"] --> AnalyticsService["AnalyticsService"]

    AuthService --> UserRepository["UserRepository"]
    AuthService --> JwtService["JwtService"]
    PortfolioService --> PortfolioRepository["PortfolioRepository"]
    TradingService --> TradeRepository["TradeRepository"]
    TradingService --> GamificationService["GamificationService"]
    TradingService --> LeaderboardService
    AssetPricingService --> AssetRepository["AssetRepository"]
    AnalyticsService --> TradeRepository
    AnalyticsService --> PortfolioRepository
```

## Domain Model

```mermaid
classDiagram
    class User {
        UUID id
        String username
        String email
        int gemCount
        int rank
        int tradeCount
        int currentStreak
    }

    class Portfolio {
        UUID id
        UUID userId
        BigDecimal cashBalance
        List~PortfolioAsset~ assets
        calculatePortfolioValue()
    }

    class PortfolioAsset {
        UUID assetId
        String ticker
        String name
        BigDecimal quantity
        BigDecimal price
        calculateMarketValue()
    }

    class MarketAsset {
        UUID id
        String ticker
        String name
        AssetCategory category
        BigDecimal currentPrice
        BigDecimal previousPrice
        boolean active
    }

    class Trade {
        UUID id
        UUID userId
        UUID portfolioId
        UUID assetId
        TradeType type
        BigDecimal quantity
        BigDecimal price
        int gemsAwarded
        TradeStatus status
    }

    User "1" --> "1" Portfolio
    Portfolio "1" --> "*" PortfolioAsset
    PortfolioAsset "*" --> "1" MarketAsset
    User "1" --> "*" Trade
    Trade "*" --> "1" MarketAsset
```

## Key Design Decisions

- The platform separates global tradable assets (`MarketAsset`) from user-owned holdings (`PortfolioAsset`). This keeps dynamic market pricing independent of each user's quantity.
- Each user owns one portfolio. The portfolio stores cash balance and owned assets.
- Successful trades are coordinated by `TradingService`, which updates the portfolio, records the trade, awards gems, and refreshes ranks.
- Ranking uses competition ranking. Tied users share a rank, and the next rank skips by the tie count.
- Repositories are in-memory and thread-safe enough for the assessment. They can be replaced by database-backed implementations behind the same interfaces.
- JWT security protects all `/api/v1/**` endpoints except `/api/v1/auth/register` and `/api/v1/auth/login`.
- Asset prices move through a scheduled random-walk update to satisfy the dynamic price requirement without external APIs.

## Package Map

```text
com.trading
  bootstrap       Startup data loading
  config          Spring Security, scheduler, JWT, OpenAPI config
  controller      REST endpoints
  domain          Domain models, enums, and events
  dto             Request and response contracts
  exception       Application exceptions and global handler
  mapper          Domain to response mapping
  repository      Repository interfaces and in-memory adapters
  scheduler       Dynamic asset price update task
  security        JWT, user details, and authorization helpers
  service         Business use cases
  strategy        Pricing and reward extension points
  util            Calculators and small helpers
  validator       Domain/request validation
```

## Extension Path

- Replace in-memory repositories with database-backed adapters.
- Persist audit logs for user registration, trades, and asset changes.
- Move price updates and leaderboard refreshes to asynchronous events if the system grows.
- Add admin-only role enforcement to asset mutation endpoints if assessment scope expands.
- Add more reward strategies without changing trade execution flow.
