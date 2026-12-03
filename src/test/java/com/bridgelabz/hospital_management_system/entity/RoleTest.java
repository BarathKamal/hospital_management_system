package com.bridgelabz.hospital_management_system.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests the available Role enum values and their ordering.
 * Ensures each role can be resolved by its declared name.
 */
class RoleTest {

    @Test
    // Verifies that the ADMIN role is available by name.
    void adminRoleExists() {
        assertEquals(Role.ADMIN, Role.valueOf("ADMIN"));
    }

    @Test
    // Verifies that the USER role is available by name.
    void userRoleExists() {
        assertEquals(Role.USER, Role.valueOf("USER"));
    }

    @Test
    // Verifies that the enum contains exactly two roles.
    void roleHasTwoValues() {
        assertEquals(2, Role.values().length);
    }

    @Test
    // Verifies that ADMIN is declared before USER.
    void adminIsFirstRole() {
        assertEquals(0, Role.ADMIN.ordinal());
    }

    @Test
    // Verifies that USER is declared after ADMIN.
    void userIsSecondRole() {
        assertEquals(1, Role.USER.ordinal());
    }
}
