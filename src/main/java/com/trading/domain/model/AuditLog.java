package com.trading.domain.model;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public record AuditLog(UUID id, String action, String actor, Map<String, Object> metadata, Instant createdAt) {
}
