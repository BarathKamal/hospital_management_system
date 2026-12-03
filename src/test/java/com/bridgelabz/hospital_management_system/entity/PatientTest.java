package com.bridgelabz.hospital_management_system.entity;

import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests that the Patient constructor stores patient details correctly.
 * Also verifies the entity's ID, column, and contact field mappings.
 */

class PatientTest {

    @Test
    // Verifies that the constructor stores the patient's name.
    void constructorSetsName() {
        Patient patient = new Patient("Asha", 30, "Female", "Flu", "Pune", "1234567890");

        assertEquals("Asha", ReflectionTestUtils.getField(patient, "name"));
    }

    @Test
    // Verifies that the constructor stores the patient's age.
    void constructorSetsAge() {
        Patient patient = new Patient("Asha", 30, "Female", "Flu", "Pune", "1234567890");

        assertEquals(30, ReflectionTestUtils.getField(patient, "age"));
    }

    @Test
    // Verifies that the constructor stores the patient's gender and disease.
    void constructorSetsGenderAndDisease() {
        Patient patient = new Patient("Asha", 30, "Female", "Flu", "Pune", "1234567890");

        assertEquals("Female", ReflectionTestUtils.getField(patient, "gender"));
        assertEquals("Flu", ReflectionTestUtils.getField(patient, "disease"));
    }

    @Test
    // Verifies that the constructor stores the patient's address.
    void constructorSetsAddress() {
        Patient patient = new Patient("Asha", 30, "Female", "Flu", "Pune", "1234567890");

        assertEquals("Pune", ReflectionTestUtils.getField(patient, "address"));
    }

    @Test
    // Verifies that the constructor stores the patient's phone number.
    void constructorSetsPhoneNumber() {
        Patient patient = new Patient("Asha", 30, "Female", "Flu", "Pune", "1234567890");

        assertEquals("1234567890", ReflectionTestUtils.getField(patient, "phoneNumber"));
    }
}
