package com.sofka.foodtech.data;

import com.sofka.foodtech.models.Credentials;

public final class CredentialProvider {
    private static final String DEFAULT_INVALID_PASSWORD = "definitely-wrong-password";

    private CredentialProvider() {
    }

    public static Credentials loadFromEnvironment() {
        String identifier = read("login.user.username", "LOGIN_USERNAME");
        String validPassword = read("login.user.password", "LOGIN_USER_PASSWORD");
        String configuredInvalidPassword = firstNonBlank(
                System.getProperty("login.invalid.password"),
                System.getenv("LOGIN_INVALID_PASSWORD")
        );
        String invalidPassword = firstNonBlank(configuredInvalidPassword, DEFAULT_INVALID_PASSWORD);

        if (identifier == null || identifier.isBlank()) {
            throw new IllegalStateException("Missing required login identifier. Set LOGIN_USERNAME or login.user.username before running the suite.");
        }
        if (validPassword == null || validPassword.isBlank()) {
            throw new IllegalStateException("Missing required login password. Set LOGIN_USER_PASSWORD or login.user.password before running the suite.");
        }
        if (validPassword.equals(invalidPassword)) {
            throw new IllegalStateException("The invalid password must differ from the valid password.");
        }

        return new Credentials(identifier, validPassword, invalidPassword, "environment");
    }

    private static String read(String systemKey, String envKey) {
        return firstNonBlank(System.getProperty(systemKey), System.getenv(envKey));
    }

    private static String firstNonBlank(String first, String second) {
        if (first != null && !first.isBlank()) {
            return first;
        }
        if (second != null && !second.isBlank()) {
            return second;
        }
        return null;
    }
}
