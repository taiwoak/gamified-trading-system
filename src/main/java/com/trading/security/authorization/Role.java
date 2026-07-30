package com.trading.security.authorization;

import java.util.Set;

public enum Role {

    TRADER(Set.of(
            Permission.PORTFOLIO_READ,
            Permission.PORTFOLIO_WRITE,
            Permission.TRADE_EXECUTE,
            Permission.ASSET_READ,
            Permission.LEADERBOARD_READ,
            Permission.ANALYTICS_READ
    )),

    ADMIN(Set.of(Permission.values()));

    private final Set<Permission> permissions;

    Role(Set<Permission> permissions) {
        this.permissions = permissions;
    }

    public Set<Permission> permissions() {
        return permissions;
    }
}
