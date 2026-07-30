package com.trading.controller;

import com.trading.dto.request.TradeRequest;
import com.trading.dto.response.ApiResponse;
import com.trading.dto.response.TradeResponse;
import com.trading.mapper.TradeMapper;
import com.trading.service.TradingService;
import com.trading.util.SecurityUtils;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/trades")
public class TradeController {

    private final TradingService tradingService;
    private final TradeMapper tradeMapper;

    public TradeController(TradingService tradingService, TradeMapper tradeMapper) {
        this.tradingService = tradingService;
        this.tradeMapper = tradeMapper;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TradeResponse>> trade(@Valid @RequestBody TradeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "Trade completed successfully.",
                        tradeMapper.toResponse(tradingService.executeTrade(SecurityUtils.currentUsername(), request))
                ));
    }

    @GetMapping
    public ApiResponse<List<TradeResponse>> listMine() {
        return ApiResponse.success(
                "Trades retrieved successfully.",
                tradingService.listTrades(SecurityUtils.currentUsername())
                        .stream()
                        .map(tradeMapper::toResponse)
                        .toList()
        );
    }
}
