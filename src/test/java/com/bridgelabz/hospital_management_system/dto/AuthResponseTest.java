package com.bridgelabz.hospital_management_system.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the AuthResponse DTO class functionality.
 * Verifies token, message, and username initialization and updates.
 */
class AuthResponseTest {

    // Test initializing AuthResponse with all constructor parameters.
    @Test
    void testAuthResponseConstructor() {
        AuthResponse response = new AuthResponse(
                "jwt-token", "Login successful", "John"
        );

        assertEquals("jwt-token", response.getToken());
        assertEquals("Login successful", response.getMessage());
        assertEquals("John", response.getUsername());
    }

    // Test retrieving all AuthResponse fields using getters.
    @Test
    void testGetters() {
        AuthResponse response = new AuthResponse(
                "jwt-token", "Login successful", "John"
        );

        assertAll(
                () -> assertEquals("jwt-token", response.getToken()),
                () -> assertEquals("Login successful", response.getMessage()),
                () -> assertEquals("John", response.getUsername())
        );
    }

    // Test updating the token using its setter.
    @Test
    void testSetToken() {
        AuthResponse response = new AuthResponse(
                "old-token", "Login successful", "John"
        );

        response.setToken("new-token");

        assertEquals("new-token", response.getToken());
    }

    // Test updating the message using its setter.
    @Test
    void testSetMessage() {
        AuthResponse response = new AuthResponse(
                "jwt-token", "Login successful", "John"
        );

        response.setMessage("Authentication successful");

        assertEquals("Authentication successful", response.getMessage());
    }

    // Test updating the username using its setter.
    @Test
    void testSetUsername() {
        AuthResponse response = new AuthResponse(
                "jwt-token", "Login successful", "John"
        );

        response.setUsername("David");

        assertEquals("David", response.getUsername());
    }
}
