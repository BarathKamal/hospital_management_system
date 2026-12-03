package com.bridgelabz.hospital_management_system.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the AuthRequest DTO class functionality.
 * Verifies constructor initialization, getters, and setters.
 */
class AuthRequestTest {

    // Test initializing AuthRequest with all constructor parameters.
    @Test
    void testAuthRequestConstructor() {
        AuthRequest request = new AuthRequest(
                "John", "john@gmail.com", "password123"
        );

        assertEquals("John", request.getName());
        assertEquals("john@gmail.com", request.getEmail());
        assertEquals("password123", request.getPassword());
    }

    // Test retrieving all AuthRequest fields using getters.
    @Test
    void testGetters() {
        AuthRequest request = new AuthRequest(
                "John", "john@gmail.com", "password123"
        );

        assertAll(
                () -> assertEquals("John", request.getName()),
                () -> assertEquals("john@gmail.com", request.getEmail()),
                () -> assertEquals("password123", request.getPassword())
        );
    }

    // Test updating the name using its setter.
    @Test
    void testSetName() {
        AuthRequest request = new AuthRequest(
                "John", "john@gmail.com", "password123"
        );

        request.setName("David");

        assertEquals("David", request.getName());
    }

    // Test updating the email using its setter.
    @Test
    void testSetEmail() {
        AuthRequest request = new AuthRequest(
                "John", "john@gmail.com", "password123"
        );

        request.setEmail("david@gmail.com");

        assertEquals("david@gmail.com", request.getEmail());
    }

    // Test updating the password using its setter.
    @Test
    void testSetPassword() {
        AuthRequest request = new AuthRequest(
                "John", "john@gmail.com", "password123"
        );

        request.setPassword("newPassword123");

        assertEquals("newPassword123", request.getPassword());
    }
}
