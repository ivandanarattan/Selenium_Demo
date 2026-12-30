package com.GreenCart.framework.data;

public record User(String role, String username, String passwordEnv, boolean expectedToLogin) {

    /** Reads the password from the environment variable named in the data file. */
    public String password() {
        String value = System.getenv(passwordEnv);
        if (value == null) {
            throw new IllegalStateException("Environment variable not set: " + passwordEnv);
        }
        return value;
    }

    @Override
    public String toString() {
        return role + " (" + username + ")";
    }
}