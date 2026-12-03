package com.bridgelabz.hospital_management_system.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the PatientDto class functionality.
 * Verifies patient data initialization, getters, and setters.
 */
class PatientDtoTest {

    // Test initializing PatientDto with all constructor parameters.
    @Test
    void testPatientDtoConstructor() {
        PatientDto dto = new PatientDto(
                "John", 35, "Male", "Fever",
                "Chennai", "9876543210"
        );

        assertAll(
                () -> assertEquals("John", dto.getName()),
                () -> assertEquals(35, dto.getAge()),
                () -> assertEquals("Male", dto.getGender()),
                () -> assertEquals("Fever", dto.getDisease()),
                () -> assertEquals("Chennai", dto.getAddress()),
                () -> assertEquals("9876543210", dto.getPhoneNumber())
        );
    }

    // Test retrieving all PatientDto fields using getters.
    @Test
    void testGetters() {
        PatientDto dto = new PatientDto(
                "John", 35, "Male", "Fever",
                "Chennai", "9876543210"
        );

        assertAll(
                () -> assertNotNull(dto.getName()),
                () -> assertEquals(35, dto.getAge()),
                () -> assertNotNull(dto.getGender()),
                () -> assertNotNull(dto.getDisease()),
                () -> assertNotNull(dto.getAddress()),
                () -> assertNotNull(dto.getPhoneNumber())
        );
    }

    // Test updating the patient name.
    @Test
    void testSetName() {
        PatientDto dto = new PatientDto(
                "John", 35, "Male", "Fever",
                "Chennai", "9876543210"
        );

        dto.setName("David");

        assertEquals("David", dto.getName());
    }

    // Test updating the patient age.
    @Test
    void testSetAge() {
        PatientDto dto = new PatientDto(
                "John", 35, "Male", "Fever",
                "Chennai", "9876543210"
        );

        dto.setAge(40);

        assertEquals(40, dto.getAge());
    }

    // Test updating the patient gender.
    @Test
    void testSetGender() {
        PatientDto dto = new PatientDto(
                "John", 35, "Male", "Fever",
                "Chennai", "9876543210"
        );

        dto.setGender("Female");

        assertEquals("Female", dto.getGender());
    }

    // Test updating the patient disease.
    @Test
    void testSetDisease() {
        PatientDto dto = new PatientDto(
                "John", 35, "Male", "Fever",
                "Chennai", "9876543210"
        );

        dto.setDisease("Diabetes");

        assertEquals("Diabetes", dto.getDisease());
    }

    // Test updating the patient address and phone number.
    @Test
    void testSetAddressAndPhoneNumber() {
        PatientDto dto = new PatientDto(
                "John", 35, "Male", "Fever",
                "Chennai", "9876543210"
        );

        dto.setAddress("Bangalore");
        dto.setPhoneNumber("9123456780");

        assertEquals("Bangalore", dto.getAddress());
        assertEquals("9123456780", dto.getPhoneNumber());
    }
}
