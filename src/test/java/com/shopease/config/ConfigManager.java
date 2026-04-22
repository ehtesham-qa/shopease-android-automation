package com.shopease.config;

import org.aeonbits.owner.ConfigFactory;

public class ConfigManager {

    private static AppConfig config;

    private ConfigManager() {}

    public static AppConfig getConfig() {
        if (config == null) {
            synchronized (ConfigManager.class) {
                if (config == null) {
                    config = ConfigFactory.create(AppConfig.class, System.getProperties());
                }
            }
        }
        return config;
    }
}
