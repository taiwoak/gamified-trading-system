package com.trading.constants;

import java.math.BigDecimal;

public final class ApplicationConstants {

    private ApplicationConstants() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static final String API_VERSION = "v1";

    public static final int DEFAULT_TOP_USERS = 10;

    public static final int DEFAULT_PAGE_SIZE = 20;

    public static final long ASSET_PRICE_UPDATE_INTERVAL = 10000L;

    public static final BigDecimal INITIAL_WALLET_BALANCE = BigDecimal.valueOf(100000);

}
