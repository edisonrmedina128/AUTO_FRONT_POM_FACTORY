package com.sofka.foodtech.utils;

import com.sofka.foodtech.models.EnvironmentConfig;

public final class EnvironmentReader {
    private static final String DEFAULT_APP_BASE_URL = "http://localhost:5173";
    private static final String DEFAULT_AUTH_API_BASE_URL = "http://localhost:8080";
    private static final String DEFAULT_BROWSER = "chrome";
    private static final int DEFAULT_TIMEOUT = 15;
    private static final String DEFAULT_LOGIN_PATH = "/login";

    private EnvironmentReader() {
    }

    public static EnvironmentConfig load() {
        return new EnvironmentConfig(
                read("app.base.url", "APP_BASE_URL", DEFAULT_APP_BASE_URL),
                read("auth.api.base.url", "AUTH_API_BASE_URL", DEFAULT_AUTH_API_BASE_URL),
                read("webdriver.driver", "BROWSER", DEFAULT_BROWSER),
                Boolean.parseBoolean(read("headless.mode", "HEADLESS", "false")),
                Integer.parseInt(read("app.explicit.timeout.seconds", null, String.valueOf(DEFAULT_TIMEOUT))),
                read("app.login.path", null, DEFAULT_LOGIN_PATH)
        );
    }

    private static String read(String systemKey, String envKey, String defaultValue) {
        String systemValue = System.getProperty(systemKey);
        if (systemValue != null && !systemValue.isBlank()) {
            return systemValue;
        }
        if (envKey != null) {
            String envValue = System.getenv(envKey);
            if (envValue != null && !envValue.isBlank()) {
                return envValue;
            }
        }
        return defaultValue;
    }
}
