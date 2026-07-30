package com.trading.repository.memory;

import com.trading.domain.model.Trade;
import com.trading.repository.TradeRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class InMemoryTradeRepository implements TradeRepository {

    private final List<Trade> trades = new CopyOnWriteArrayList<>();

    @Override
    public Trade save(Trade trade) {
        trades.add(trade);
        return trade;
    }

    @Override
    public List<Trade> findByUserId(UUID userId) {
        return trades.stream()
                .filter(trade -> trade.getUserId().equals(userId))
                .sorted(Comparator.comparing(Trade::getCreatedAt).reversed())
                .toList();
    }

    @Override
    public List<Trade> findAll() {
        List<Trade> copy = new ArrayList<>(trades);
        copy.sort(Comparator.comparing(Trade::getCreatedAt).reversed());
        return copy;
    }

    @Override
    public void deleteAll() {
        trades.clear();
    }
}
