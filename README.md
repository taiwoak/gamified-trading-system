# Gamified Trading System

Spring Boot backend for a gamified in-memory trading system with JWT authentication, portfolios, simulated asset trading, gem rewards, streak and milestone bonuses, leaderboard ranking, dynamic asset prices, analytics, OpenAPI, tests, and Postman documentation.

## Requirements

- Java 21 or newer
- Maven 3.9 or newer

## Run

For production-like runs, set `JWT_SECRET` to a base64-encoded HMAC secret. Spring Boot reads OS environment variables automatically; it does not load a `.env` file by default. A `.env.example` file is included as a local setup reference, while real `.env` files are ignored by git.

If `JWT_SECRET` is omitted, the app generates an in-memory signing key for local development, and existing tokens become invalid after restart.

```powershell
mvn spring-boot:run
```

The API runs at:

```text
http://localhost:8080
```

Swagger/OpenAPI:

```text
http://localhost:8080/swagger-ui.html
http://localhost:8080/v3/api-docs
```

## Test

```powershell
mvn test
```

Current coverage includes:

- Registration and login with JWT issuance
- Protected endpoint access through Spring MVC
- Portfolio cash and holdings updates
- Buy and sell trade execution
- Insufficient funds validation
- Gem awards, trade milestones, and streak bonuses
- Competition ranking with tied users

## Main API Flow

1. `POST /api/v1/auth/register`
2. `POST /api/v1/auth/login`
3. `GET /api/v1/assets`
4. `POST /api/v1/portfolios`
5. `POST /api/v1/trades`
6. `GET /api/v1/users/me/stats`
7. `GET /api/v1/leaderboard`

## Documentation

- API contract: `docs/api/api-contract.md`
- High-level architecture: `docs/architecture/high-level-architecture.md`
- Sequence diagrams: `docs/architecture/sequence-diagrams.md`
- Postman collection: `docs/postman/gamified-trading-system.postman_collection.json`
