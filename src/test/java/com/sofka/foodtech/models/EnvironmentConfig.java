package com.sofka.foodtech.models;

public record EnvironmentConfig(
        String appBaseUrl,
        String authApiBaseUrl,
        String browser,
        boolean headless,
        int explicitTimeoutSeconds,
        String loginPath
) {
    public String loginUrl() {
        return appBaseUrl + loginPath;
    }
}
