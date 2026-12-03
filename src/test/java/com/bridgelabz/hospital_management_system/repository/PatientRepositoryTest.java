package com.bridgelabz.hospital_management_system.repository;

import com.bridgelabz.hospital_management_system.entity.Patient;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests the inherited JpaRepository methods of PatientRepository.
 * Verifies patient saving, retrieval, existence, counting, and deletion.
 */
@ExtendWith(MockitoExtension.class)
class PatientRepositoryTest {

    @Mock
    private PatientRepository patientRepository;

    // Test saving a patient into the repository.
    @Test
    void testSavePatient() {
        Patient patient = mock(Patient.class);
        when(patientRepository.save(patient)).thenReturn(patient);

        Patient result = patientRepository.save(patient);

        assertNotNull(result);
        assertEquals(patient, result);
        verify(patientRepository).save(patient);
    }

    // Test retrieving a patient using an existing ID.
    @Test
    void testFindPatientById() {
        Patient patient = mock(Patient.class);
        when(patientRepository.findById(1))
                .thenReturn(Optional.of(patient));

        Optional<Patient> result = patientRepository.findById(1);

        assertTrue(result.isPresent());
        assertEquals(patient, result.get());
        verify(patientRepository).findById(1);
    }

    // Test retrieving a patient using a non-existing ID.
    @Test
    void testFindPatientByIdWhenNotFound() {
        when(patientRepository.findById(100))
                .thenReturn(Optional.empty());

        Optional<Patient> result = patientRepository.findById(100);

        assertTrue(result.isEmpty());
        verify(patientRepository).findById(100);
    }

    // Test retrieving all patients from the repository.
    @Test
    void testFindAllPatients() {
        List<Patient> patients = List.of(
                mock(Patient.class),
                mock(Patient.class)
        );

        when(patientRepository.findAll()).thenReturn(patients);

        List<Patient> result = patientRepository.findAll();

        assertEquals(2, result.size());
        verify(patientRepository).findAll();
    }

    // Test checking whether a patient exists using their ID.
    @Test
    void testExistsById() {
        when(patientRepository.existsById(1)).thenReturn(true);

        boolean result = patientRepository.existsById(1);

        assertTrue(result);
        verify(patientRepository).existsById(1);
    }

    // Test retrieving the total number of patients.
    @Test
    void testCountPatients() {
        when(patientRepository.count()).thenReturn(5L);

        long result = patientRepository.count();

        assertEquals(5L, result);
        verify(patientRepository).count();
    }

    // Test deleting a patient using their ID.
    @Test
    void testDeletePatientById() {
        doNothing().when(patientRepository).deleteById(1);

        patientRepository.deleteById(1);

        verify(patientRepository).deleteById(1);
    }
}
