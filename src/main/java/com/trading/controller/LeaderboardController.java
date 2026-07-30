package com.trading.controller;

import com.trading.dto.response.ApiResponse;
import com.trading.dto.response.LeaderboardResponse;
import com.trading.service.LeaderboardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/leaderboard")
public class LeaderboardController {

    private final LeaderboardService leaderboardService;

    public LeaderboardController(LeaderboardService leaderboardService) {
        this.leaderboardService = leaderboardService;
    }

    @GetMapping
    public ApiResponse<List<LeaderboardResponse>> top(@RequestParam(defaultValue = "10") int limit) {
        return ApiResponse.success("Leaderboard retrieved successfully.", leaderboardService.getTopUsers(limit));
    }

    @GetMapping("/top/{limit}")
    public ApiResponse<List<LeaderboardResponse>> topPath(@PathVariable int limit) {
        return ApiResponse.success("Leaderboard retrieved successfully.", leaderboardService.getTopUsers(limit));
    }
}
