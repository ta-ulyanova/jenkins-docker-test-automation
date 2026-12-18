package com.shawarma.config;

public final class CredentialsProvider {

    private CredentialsProvider() {
    }

    public static String getUsername() {
        return getRequiredEnv("SHAWARMA_USERNAME");
    }

    public static String getPassword() {
        return getRequiredEnv("SHAWARMA_PASSWORD");
    }

    private static String getRequiredEnv(String name) {
        String value = System.getenv(name);

        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Missing environment variable: " + name
            );
        }

        return value;
    }
}