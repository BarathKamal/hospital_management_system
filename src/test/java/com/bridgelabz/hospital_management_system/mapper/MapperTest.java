package com.bridgelabz.hospital_management_system.mapper;

import com.bridgelabz.hospital_management_system.dto.PatientDto;
import com.bridgelabz.hospital_management_system.entity.Patient;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the Mapper class functionality.
 * Verifies conversion between PatientDto and Patient entity objects.
 */
class MapperTest {

    private final Mapper mapper = new Mapper();

    // Test converting PatientDto into Patient entity.
    @Test
    void testToEntity() {
        PatientDto dto = new PatientDto(
                "John", 35, "Male", "Fever",
                "Chennai", "9876543210"
        );

        Patient patient = mapper.toEntity(dto);

        assertAll(
                () -> assertEquals("John", patient.getName()),
                () -> assertEquals(35, patient.getAge()),
                () -> assertEquals("Male", patient.getGender()),
                () -> assertEquals("Fever", patient.getDisease()),
                () -> assertEquals("Chennai", patient.getAddress()),
                () -> assertEquals("9876543210", patient.getPhoneNumber())
        );
    }

    // Test converting PatientDto containing empty and default values.
    @Test
    void testToEntityWithDefaultValues() {
        PatientDto dto = new PatientDto(
                "", 0, "", "", "", ""
        );

        Patient patient = mapper.toEntity(dto);

        assertEquals("", patient.getName());
        assertEquals(0, patient.getAge());
        assertEquals("", patient.getGender());
    }

    // Test handling null PatientDto input.
    @Test
    void testToEntityWithNullInput() {
        assertThrows(
                NullPointerException.class,
                () -> mapper.toEntity(null)
        );
    }

    // Test converting Patient entity into PatientDto.
    @Test
    void testToDto() {
        Patient patient = new Patient(
                "John", 35, "Male", "Fever",
                "Chennai", "9876543210"
        );

        PatientDto dto = mapper.toDto(patient);

        assertAll(
                () -> assertEquals("John", dto.getName()),
                () -> assertEquals(35, dto.getAge()),
                () -> assertEquals("Male", dto.getGender()),
                () -> assertEquals("Fever", dto.getDisease()),
                () -> assertEquals("Chennai", dto.getAddress()),
                () -> assertEquals("9876543210", dto.getPhoneNumber())
        );
    }

    // Test converting Patient entity containing default values into DTO.
    @Test
    void testToDtoWithDefaultValues() {
        Patient patient = new Patient(
                "", 0, "", "", "", ""
        );

        PatientDto dto = mapper.toDto(patient);

        assertEquals("", dto.getName());
        assertEquals(0, dto.getAge());
        assertEquals("", dto.getGender());
    }

    // Test handling null Patient entity input.
    @Test
    void testToDtoWithNullInput() {
        assertThrows(
                NullPointerException.class,
                () -> mapper.toDto(null)
        );
    }
}
