package com.trading.repository.memory;

import com.trading.domain.model.Portfolio;
import com.trading.repository.PortfolioRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryPortfolioRepository implements PortfolioRepository {

    private final Map<UUID, Portfolio> portfoliosById = new ConcurrentHashMap<>();
    private final Map<UUID, UUID> portfolioIdsByUserId = new ConcurrentHashMap<>();

    @Override
    public Portfolio save(Portfolio portfolio) {
        portfoliosById.put(portfolio.getId(), portfolio);
        portfolioIdsByUserId.put(portfolio.getUserId(), portfolio.getId());
        return portfolio;
    }

    @Override
    public Optional<Portfolio> findById(UUID id) {
        return Optional.ofNullable(portfoliosById.get(id));
    }

    @Override
    public Optional<Portfolio> findByUserId(UUID userId) {
        UUID portfolioId = portfolioIdsByUserId.get(userId);
        return portfolioId == null ? Optional.empty() : findById(portfolioId);
    }

    @Override
    public List<Portfolio> findAll() {
        return new ArrayList<>(portfoliosById.values());
    }

    @Override
    public boolean existsByUserId(UUID userId) {
        return portfolioIdsByUserId.containsKey(userId);
    }

    @Override
    public void deleteAll() {
        portfoliosById.clear();
        portfolioIdsByUserId.clear();
    }
}
