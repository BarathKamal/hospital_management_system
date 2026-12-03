
package com.bridgelabz.hospital_management_system.service;

import com.bridgelabz.hospital_management_system.dto.PatientDto;
import com.bridgelabz.hospital_management_system.entity.Patient;
import com.bridgelabz.hospital_management_system.mapper.Mapper;
import com.bridgelabz.hospital_management_system.repository.PatientRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests the PatientService business logic.
 * Verifies patient creation, retrieval, updating, and deletion operations.
 */
@ExtendWith(MockitoExtension.class)
class PatientServiceTest {

    @Mock
    private PatientRepository patientRepository;

    @Mock
    private Mapper mapper;

    @InjectMocks
    private PatientService patientService;

    // Test creating a patient successfully.
    @Test
    void testCreatePatient() {
        PatientDto dto = new PatientDto(
                "John", 35, "Male", "Fever",
                "Chennai", "9876543210"
        );

        Patient patient = new Patient(
                "John", 35, "Male", "Fever",
                "Chennai", "9876543210"
        );

        when(mapper.toEntity(dto)).thenReturn(patient);
        when(patientRepository.save(patient)).thenReturn(patient);

        Patient result = patientService.createPatient(dto);

        assertNotNull(result);
        assertEquals("John", result.getName());
        verify(mapper).toEntity(dto);
        verify(patientRepository).save(patient);
    }

    // Test retrieving a patient using an existing ID.
    @Test
    void testGetPatientById() {
        Patient patient = new Patient(
                "John", 35, "Male", "Fever",
                "Chennai", "9876543210"
        );

        when(patientRepository.findById(1))
                .thenReturn(Optional.of(patient));

        Optional<Patient> result = patientService.getPatientById(1);

        assertTrue(result.isPresent());
        assertEquals("John", result.get().getName());
        verify(patientRepository).findById(1);
    }

    // Test retrieving a patient using a non-existing ID.
    @Test
    void testGetPatientByIdWhenNotFound() {
        when(patientRepository.findById(100))
                .thenReturn(Optional.empty());

        Optional<Patient> result = patientService.getPatientById(100);

        assertTrue(result.isEmpty());
        verify(patientRepository).findById(100);
    }

    // Test retrieving all patients.
    @Test
    void testGetAllPatients() {
        List<Patient> patients = List.of(
                new Patient("John", 35, "Male", "Fever",
                        "Chennai", "9876543210"),
                new Patient("David", 40, "Male", "Cold",
                        "Bangalore", "9123456780")
        );

        when(patientRepository.findAll()).thenReturn(patients);

        List<Patient> result = patientService.getAllPatients();

        assertEquals(2, result.size());
        verify(patientRepository).findAll();
    }

    // Test updating an existing patient.
    @Test
    void testUpdatePatient() {
        PatientDto dto = new PatientDto(
                "David", 40, "Male", "Diabetes",
                "Bangalore", "9123456780"
        );

        Patient mappedPatient = new Patient(
                "David", 40, "Male", "Diabetes",
                "Bangalore", "9123456780"
        );

        Patient existingPatient = new Patient(
                "John", 35, "Male", "Fever",
                "Chennai", "9876543210"
        );

        when(mapper.toEntity(dto)).thenReturn(mappedPatient);
        when(patientRepository.findById(1))
                .thenReturn(Optional.of(existingPatient));
        when(patientRepository.save(existingPatient))
                .thenReturn(existingPatient);

        Patient result = patientService.updatePatient(1, dto);

        assertNotNull(result);
        assertEquals("David", result.getName());
        assertEquals(40, result.getAge());
        assertEquals("Diabetes", result.getDisease());
        assertEquals("Bangalore", result.getAddress());

        verify(patientRepository).findById(1);
        verify(patientRepository).save(existingPatient);
    }

    // Test updating a patient that does not exist.
    @Test
    void testUpdatePatientWhenNotFound() {
        PatientDto dto = new PatientDto(
                "David", 40, "Male", "Diabetes",
                "Bangalore", "9123456780"
        );

        Patient mappedPatient = new Patient(
                "David", 40, "Male", "Diabetes",
                "Bangalore", "9123456780"
        );

        when(mapper.toEntity(dto)).thenReturn(mappedPatient);
        when(patientRepository.findById(100))
                .thenReturn(Optional.empty());

        assertThrows(
                RuntimeException.class,
                () -> patientService.updatePatient(100, dto)
        );

        verify(patientRepository).findById(100);
        verify(patientRepository, never()).save(any(Patient.class));
    }

    // Test deleting a patient using their ID.
    @Test
    void testDeletePatient() {
        doNothing().when(patientRepository).deleteById(1);

        assertDoesNotThrow(() -> patientService.deletePatient(1));

        verify(patientRepository).deleteById(1);
    }
}

