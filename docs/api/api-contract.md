# Gamified Trading System API Contract

Base URL: `http://localhost:8080`

API prefix: `/api/v1`

Protected endpoints require:

```http
Authorization: Bearer {{token}}
```

Successful responses use this envelope:

```json
{
  "success": true,
  "message": "Operation completed successfully.",
  "data": {},
  "timestamp": "2026-07-30T11:30:00Z"
}
```

Error responses use this envelope:

```json
{
  "success": false,
  "message": "Validation failed.",
  "errors": ["field: message"],
  "timestamp": "2026-07-30T11:30:00Z"
}
```

## Authentication

### Register User

`POST /api/v1/auth/register`

Auth: none

Request:

```json
{
  "username": "taiwo",
  "email": "taiwo@example.com",
  "password": "Password@123"
}
```

Response `201 Created`:

```json
{
  "success": true,
  "message": "User registered successfully.",
  "data": {
    "id": "e3f8a52b-4f4f-4a6f-8c0a-e46c4f40a123",
    "username": "taiwo",
    "email": "taiwo@example.com",
    "gemCount": 0,
    "rank": 1,
    "tradeCount": 0,
    "currentStreak": 0,
    "role": "TRADER"
  },
  "timestamp": "2026-07-30T11:30:00Z"
}
```

Validation:

- `username`: required and unique.
- `email`: required, valid email, and unique.
- `password`: minimum 8 characters, uppercase, lowercase, digit, and special character.

Possible errors: `400 Bad Request`, `409 Conflict`.

### Login

`POST /api/v1/auth/login`

Auth: none

Request:

```json
{
  "username": "taiwo",
  "password": "Password@123"
}
```

Response `200 OK`:

```json
{
  "success": true,
  "message": "Login successful.",
  "data": {
    "token": "jwt-token",
    "expiresIn": 3600,
    "user": {
      "id": "e3f8a52b-4f4f-4a6f-8c0a-e46c4f40a123",
      "username": "taiwo",
      "email": "taiwo@example.com",
      "gemCount": 0,
      "rank": 1,
      "tradeCount": 0,
      "currentStreak": 0,
      "role": "TRADER"
    }
  },
  "timestamp": "2026-07-30T11:30:00Z"
}
```

Possible errors: `400 Bad Request`, `401 Unauthorized`.

## Users

### Get Current User

`GET /api/v1/users/me`

Auth: bearer token

Response `200 OK`:

```json
{
  "success": true,
  "message": "Current user retrieved successfully.",
  "data": {
    "id": "e3f8a52b-4f4f-4a6f-8c0a-e46c4f40a123",
    "username": "taiwo",
    "email": "taiwo@example.com",
    "gemCount": 17,
    "rank": 2,
    "tradeCount": 11,
    "currentStreak": 4,
    "role": "TRADER"
  },
  "timestamp": "2026-07-30T11:30:00Z"
}
```

Possible errors: `401 Unauthorized`.

### Get Current User Stats

`GET /api/v1/users/me/stats`

Auth: bearer token

Response `200 OK`:

```json
{
  "success": true,
  "message": "User stats retrieved successfully.",
  "data": {
    "gemCount": 17,
    "rank": 2,
    "tradeCount": 11,
    "portfolioValue": 23000,
    "streak": 4
  },
  "timestamp": "2026-07-30T11:30:00Z"
}
```

Possible errors: `401 Unauthorized`.

## Portfolios

### Create Portfolio

`POST /api/v1/portfolios`

Auth: bearer token

Request:

```json
{
  "initialBalance": 100000
}
```

Response `201 Created`:

```json
{
  "success": true,
  "message": "Portfolio created successfully.",
  "data": {
    "portfolioId": "d4a71aae-3e70-4e23-90d7-d2ac4e4db111",
    "userId": "e3f8a52b-4f4f-4a6f-8c0a-e46c4f40a123",
    "cashBalance": 100000,
    "portfolioValue": 0,
    "totalAccountValue": 100000,
    "assets": []
  },
  "timestamp": "2026-07-30T11:30:00Z"
}
```

Validation:

- `initialBalance`: required and non-negative.
- A user may own one portfolio.

Possible errors: `400 Bad Request`, `401 Unauthorized`.

### Get Current User Portfolio

`GET /api/v1/portfolios/me`

Auth: bearer token

Response `200 OK`:

```json
{
  "success": true,
  "message": "Portfolio retrieved successfully.",
  "data": {
    "portfolioId": "d4a71aae-3e70-4e23-90d7-d2ac4e4db111",
    "userId": "e3f8a52b-4f4f-4a6f-8c0a-e46c4f40a123",
    "cashBalance": 70000,
    "portfolioValue": 30000,
    "totalAccountValue": 100000,
    "assets": [
      {
        "assetId": "65bd5736-19e8-4d3e-a18c-9219f27a1234",
        "ticker": "BTC",
        "name": "Bitcoin",
        "quantity": 1,
        "price": 30000,
        "marketValue": 30000
      }
    ]
  },
  "timestamp": "2026-07-30T11:30:00Z"
}
```

Possible errors: `401 Unauthorized`, `404 Not Found`.

## Assets

### List Assets

`GET /api/v1/assets`

Auth: bearer token

Response `200 OK`:

```json
{
  "success": true,
  "message": "Assets retrieved successfully.",
  "data": [
    {
      "assetId": "65bd5736-19e8-4d3e-a18c-9219f27a1234",
      "ticker": "BTC",
      "name": "Bitcoin",
      "category": "CRYPTO",
      "currentPrice": 30000,
      "previousPrice": 30000,
      "marketVolume": 1000000,
      "active": true
    }
  ],
  "timestamp": "2026-07-30T11:30:00Z"
}
```

### Get Asset

`GET /api/v1/assets/{ticker}`

Auth: bearer token

Path parameters:

- `ticker`: asset ticker, for example `BTC`.

Response `200 OK`: one asset object in the standard envelope.

Possible errors: `401 Unauthorized`, `404 Not Found`.

### Add Asset

`POST /api/v1/assets`

Auth: bearer token

Request:

```json
{
  "ticker": "TSLA",
  "name": "Tesla",
  "category": "STOCK",
  "currentPrice": 250,
  "marketVolume": 500000
}
```

Response `201 Created`: created asset in the standard envelope.

Possible errors: `400 Bad Request`, `401 Unauthorized`.

### Deactivate Asset

`DELETE /api/v1/assets/{assetId}`

Auth: bearer token

Response `200 OK`:

```json
{
  "success": true,
  "message": "Asset deactivated successfully.",
  "data": null,
  "timestamp": "2026-07-30T11:30:00Z"
}
```

Possible errors: `401 Unauthorized`, `404 Not Found`.

## Trades

### Execute Trade

`POST /api/v1/trades`

Auth: bearer token

Request:

```json
{
  "ticker": "BTC",
  "type": "BUY",
  "quantity": 1
}
```

Allowed `type` values: `BUY`, `SELL`.

Response `201 Created`:

```json
{
  "success": true,
  "message": "Trade completed successfully.",
  "data": {
    "id": "2e8fce94-0f4c-4fb3-a8aa-b47ee7a11111",
    "userId": "e3f8a52b-4f4f-4a6f-8c0a-e46c4f40a123",
    "portfolioId": "d4a71aae-3e70-4e23-90d7-d2ac4e4db111",
    "assetId": "65bd5736-19e8-4d3e-a18c-9219f27a1234",
    "ticker": "BTC",
    "type": "BUY",
    "quantity": 1,
    "price": 30000,
    "totalAmount": 30000,
    "gemsAwarded": 1,
    "status": "COMPLETED",
    "createdAt": "2026-07-30T11:30:00Z"
  },
  "timestamp": "2026-07-30T11:30:00Z"
}
```

Rules:

- Buy requires enough portfolio cash.
- Sell requires enough owned asset quantity.
- Every completed trade awards 1 gem.
- Trade 5 awards +5 bonus gems.
- Trade 10 awards +10 bonus gems.
- Every 3-trade streak awards +3 bonus gems.
- Leaderboard ranks refresh after each successful trade.

Possible errors: `400 Bad Request`, `401 Unauthorized`, `404 Not Found`.

### List Current User Trades

`GET /api/v1/trades`

Auth: bearer token

Response `200 OK`: list of trade objects in the standard envelope.

## Leaderboard

### Get Leaderboard

`GET /api/v1/leaderboard?limit=10`

Auth: bearer token

Response `200 OK`:

```json
{
  "success": true,
  "message": "Leaderboard retrieved successfully.",
  "data": [
    {
      "userId": "e3f8a52b-4f4f-4a6f-8c0a-e46c4f40a123",
      "username": "taiwo",
      "gemCount": 17,
      "rank": 1,
      "tradeCount": 11
    }
  ],
  "timestamp": "2026-07-30T11:30:00Z"
}
```

Ranking uses competition ranking. If two users tie for rank 1, the next user is rank 3.

### Get Top N Users

`GET /api/v1/leaderboard/top/{limit}`

Auth: bearer token

Response `200 OK`: same shape as leaderboard.

## Analytics

### Get Portfolio Insights

`GET /api/v1/analytics`

Auth: bearer token

Response `200 OK`:

```json
{
  "success": true,
  "message": "Analytics retrieved successfully.",
  "data": {
    "mostTradedAsset": "BTC",
    "highestPortfolioValue": 250000,
    "highestPortfolioOwner": "taiwo",
    "totalTrades": 45
  },
  "timestamp": "2026-07-30T11:30:00Z"
}
```

Possible errors: `401 Unauthorized`.
