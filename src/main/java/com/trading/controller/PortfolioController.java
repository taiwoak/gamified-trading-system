package com.trading.controller;

import com.trading.dto.request.CreatePortfolioRequest;
import com.trading.dto.response.ApiResponse;
import com.trading.dto.response.PortfolioResponse;
import com.trading.mapper.PortfolioMapper;
import com.trading.service.PortfolioService;
import com.trading.util.SecurityUtils;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/portfolios")
public class PortfolioController {

    private final PortfolioService portfolioService;
    private final PortfolioMapper portfolioMapper;

    public PortfolioController(PortfolioService portfolioService, PortfolioMapper portfolioMapper) {
        this.portfolioService = portfolioService;
        this.portfolioMapper = portfolioMapper;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PortfolioResponse>> create(@Valid @RequestBody CreatePortfolioRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "Portfolio created successfully.",
                        portfolioMapper.toResponse(portfolioService.createPortfolio(SecurityUtils.currentUsername(), request))
                ));
    }

    @GetMapping("/me")
    public ApiResponse<PortfolioResponse> getMine() {
        return ApiResponse.success(
                "Portfolio retrieved successfully.",
                portfolioMapper.toResponse(portfolioService.getPortfolio(SecurityUtils.currentUsername()))
        );
    }
}
