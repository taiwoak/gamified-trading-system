package com.trading.controller;

import com.trading.dto.response.AnalyticsResponse;
import com.trading.dto.response.ApiResponse;
import com.trading.service.AnalyticsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/analytics")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping
    public ApiResponse<AnalyticsResponse> insights() {
        return ApiResponse.success("Analytics retrieved successfully.", analyticsService.getPortfolioInsights());
    }
}
