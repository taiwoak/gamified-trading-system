package com.trading.controller;

import com.trading.dto.request.AddAssetRequest;
import com.trading.dto.response.ApiResponse;
import com.trading.dto.response.AssetResponse;
import com.trading.mapper.AssetMapper;
import com.trading.service.AssetPricingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/assets")
public class AssetController {

    private final AssetPricingService assetPricingService;
    private final AssetMapper assetMapper;

    public AssetController(AssetPricingService assetPricingService, AssetMapper assetMapper) {
        this.assetPricingService = assetPricingService;
        this.assetMapper = assetMapper;
    }

    @GetMapping
    public ApiResponse<List<AssetResponse>> listAssets() {
        return ApiResponse.success(
                "Assets retrieved successfully.",
                assetPricingService.listAssets().stream().map(assetMapper::toResponse).toList()
        );
    }

    @GetMapping("/{ticker}")
    public ApiResponse<AssetResponse> getAsset(@PathVariable String ticker) {
        return ApiResponse.success(
                "Asset retrieved successfully.",
                assetMapper.toResponse(assetPricingService.getByTicker(ticker))
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<AssetResponse>> addAsset(@Valid @RequestBody AddAssetRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Asset added successfully.", assetMapper.toResponse(assetPricingService.addAsset(request))));
    }

    @DeleteMapping("/{assetId}")
    public ResponseEntity<ApiResponse<Void>> deactivate(@PathVariable UUID assetId) {
        assetPricingService.deactivate(assetId);
        return ResponseEntity.ok(ApiResponse.success("Asset deactivated successfully.", null));
    }
}
