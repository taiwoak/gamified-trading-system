package com.trading.repository;

import com.trading.domain.model.MarketAsset;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AssetRepository {

    MarketAsset save(MarketAsset asset);

    Optional<MarketAsset> findById(UUID id);

    Optional<MarketAsset> findByTicker(String ticker);

    List<MarketAsset> findAll();

    void deleteAll();
}
