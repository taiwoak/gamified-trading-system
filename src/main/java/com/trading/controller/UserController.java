package com.trading.controller;

import com.trading.dto.response.ApiResponse;
import com.trading.dto.response.UserResponse;
import com.trading.dto.response.UserStatsResponse;
import com.trading.mapper.UserMapper;
import com.trading.service.UserService;
import com.trading.util.SecurityUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    public UserController(UserService userService, UserMapper userMapper) {
        this.userService = userService;
        this.userMapper = userMapper;
    }

    @GetMapping("/me")
    public ApiResponse<UserResponse> currentUser() {
        return ApiResponse.success(
                "Current user retrieved successfully.",
                userMapper.toResponse(userService.getByUsername(SecurityUtils.currentUsername()))
        );
    }

    @GetMapping("/me/stats")
    public ApiResponse<UserStatsResponse> stats() {
        return ApiResponse.success(
                "User stats retrieved successfully.",
                userService.getStats(SecurityUtils.currentUsername())
        );
    }
}
