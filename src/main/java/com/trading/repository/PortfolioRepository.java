package com.trading.repository;

import com.trading.domain.model.Portfolio;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PortfolioRepository {

    Portfolio save(Portfolio portfolio);

    Optional<Portfolio> findById(UUID id);

    Optional<Portfolio> findByUserId(UUID userId);

    List<Portfolio> findAll();

    boolean existsByUserId(UUID userId);

    void deleteAll();
}
