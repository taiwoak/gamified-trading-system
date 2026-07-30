package com.trading.bootstrap;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final AssetLoader assetLoader;

    public DataLoader(AssetLoader assetLoader) {
        this.assetLoader = assetLoader;
    }

    @Override
    public void run(String... args) {
        assetLoader.loadInitialAssets();
    }
}
