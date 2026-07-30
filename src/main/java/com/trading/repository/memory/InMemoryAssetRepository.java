package com.trading.repository.memory;

import com.trading.domain.model.MarketAsset;
import com.trading.repository.AssetRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryAssetRepository implements AssetRepository {

    private final Map<UUID, MarketAsset> assetsById = new ConcurrentHashMap<>();
    private final Map<String, UUID> idsByTicker = new ConcurrentHashMap<>();

    @Override
    public MarketAsset save(MarketAsset asset) {
        assetsById.put(asset.getId(), asset);
        idsByTicker.put(normalize(asset.getTicker()), asset.getId());
        return asset;
    }

    @Override
    public Optional<MarketAsset> findById(UUID id) {
        return Optional.ofNullable(assetsById.get(id));
    }

    @Override
    public Optional<MarketAsset> findByTicker(String ticker) {
        UUID id = idsByTicker.get(normalize(ticker));
        return id == null ? Optional.empty() : findById(id);
    }

    @Override
    public List<MarketAsset> findAll() {
        return assetsById.values()
                .stream()
                .sorted(Comparator.comparing(MarketAsset::getTicker))
                .toList();
    }

    @Override
    public void deleteAll() {
        assetsById.clear();
        idsByTicker.clear();
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim().toUpperCase(Locale.ROOT);
    }
}
