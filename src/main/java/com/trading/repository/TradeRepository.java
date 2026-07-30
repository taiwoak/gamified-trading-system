package com.trading.repository;

import com.trading.domain.model.Trade;

import java.util.List;
import java.util.UUID;

public interface TradeRepository {

    Trade save(Trade trade);

    List<Trade> findByUserId(UUID userId);

    List<Trade> findAll();

    void deleteAll();
}
