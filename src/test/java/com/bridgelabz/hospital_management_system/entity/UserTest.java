package com.bridgelabz.hospital_management_system.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the User entity's JPA and database field mappings.
 * Checks identity generation, unique email, and role storage configuration.
 */
class UserTest {

    @Test
    // Verifies that User is marked as a JPA entity.
    void userIsJpaEntity() {
        assertTrue(User.class.isAnnotationPresent(Entity.class));
    }

    @Test
    // Verifies that the ID field is the entity's primary key.
    void idFieldIsMarkedAsPrimaryKey() throws NoSuchFieldException {
        assertTrue(User.class.getDeclaredField("id").isAnnotationPresent(Id.class));
    }

    @Test
    // Verifies that the ID uses identity generation.
    void idUsesIdentityGeneration() throws NoSuchFieldException {
        GeneratedValue generatedValue =
                User.class.getDeclaredField("id").getAnnotation(GeneratedValue.class);

        assertNotNull(generatedValue);
        assertEquals(GenerationType.IDENTITY, generatedValue.strategy());
    }

    @Test
    // Verifies that email is required and unique in the database mapping.
    void emailIsRequiredAndUnique() throws NoSuchFieldException {
        Column emailColumn = User.class.getDeclaredField("email").getAnnotation(Column.class);

        assertNotNull(emailColumn);
        assertFalse(emailColumn.nullable());
        assertTrue(emailColumn.unique());
    }

    @Test
    // Verifies that the role enum is stored as a string.
    void roleIsStoredAsText() throws NoSuchFieldException {
        Enumerated enumerated =
                User.class.getDeclaredField("role").getAnnotation(Enumerated.class);

        assertNotNull(enumerated);
        assertEquals(EnumType.STRING, enumerated.value());
    }
}
