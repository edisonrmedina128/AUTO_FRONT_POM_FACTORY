package com.sofka.foodtech.models;

public record Credentials(
        String identifier,
        String validPassword,
        String invalidPassword,
        String source
) {
}
