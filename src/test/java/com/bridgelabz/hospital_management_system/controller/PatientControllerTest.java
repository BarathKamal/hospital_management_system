
package com.bridgelabz.hospital_management_system.controller;

import com.bridgelabz.hospital_management_system.dto.PatientDto;
import com.bridgelabz.hospital_management_system.entity.Patient;
import com.bridgelabz.hospital_management_system.service.PatientService;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Tests the PatientController REST API endpoints.
 * Verifies patient creation, retrieval, updating, and deletion responses.
 */
@WebMvcTest(PatientController.class)
@AutoConfigureMockMvc(addFilters = false)
class PatientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private PatientService patientService;

    // Test adding a patient through the POST endpoint.
    @Test
    void testAddPatient() throws Exception {
        PatientDto dto = new PatientDto(
                "John", 35, "Male", "Fever",
                "Chennai", "9876543210"
        );

        Patient patient = new Patient(
                "John", 35, "Male", "Fever",
                "Chennai", "9876543210"
        );

        when(patientService.createPatient(any(PatientDto.class)))
                .thenReturn(patient);

        mockMvc.perform(post("/api/patients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John"))
                .andExpect(jsonPath("$.age").value(35));

        verify(patientService).createPatient(any(PatientDto.class));
    }

    // Test retrieving all patients through the GET endpoint.
    @Test
    void testGetAllPatients() throws Exception {
        List<Patient> patients = List.of(
                new Patient("John", 35, "Male", "Fever",
                        "Chennai", "9876543210"),
                new Patient("David", 40, "Male", "Cold",
                        "Bangalore", "9123456780")
        );

        when(patientService.getAllPatients()).thenReturn(patients);

        mockMvc.perform(get("/api/patients"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("John"));

        verify(patientService).getAllPatients();
    }

    // Test retrieving a patient using an existing ID.
    @Test
    void testGetPatientById() throws Exception {
        Patient patient = new Patient(
                "John", 35, "Male", "Fever",
                "Chennai", "9876543210"
        );

        when(patientService.getPatientById(1))
                .thenReturn(Optional.of(patient));

        mockMvc.perform(get("/api/patients/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John"));

        verify(patientService).getPatientById(1);
    }

    // Test retrieving a patient using a non-existing ID.
    @Test
    void testGetPatientByIdWhenNotFound() throws Exception {
        when(patientService.getPatientById(100))
                .thenReturn(Optional.empty());

        mockMvc.perform(get("/api/patients/100"))
                .andExpect(status().isNotFound());

        verify(patientService).getPatientById(100);
    }

    // Test updating an existing patient through the PUT endpoint.
    @Test
    void testUpdatePatient() throws Exception {
        PatientDto dto = new PatientDto(
                "David", 40, "Male", "Diabetes",
                "Bangalore", "9123456780"
        );

        Patient updatedPatient = new Patient(
                "David", 40, "Male", "Diabetes",
                "Bangalore", "9123456780"
        );

        when(patientService.updatePatient(eq(1), any(PatientDto.class)))
                .thenReturn(updatedPatient);

        mockMvc.perform(put("/api/patients/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("David"))
                .andExpect(jsonPath("$.disease").value("Diabetes"));

        verify(patientService).updatePatient(
                eq(1), any(PatientDto.class)
        );
    }

    // Test deleting a patient through the DELETE endpoint.
    @Test
    void testDeletePatient() throws Exception {
        doNothing().when(patientService).deletePatient(1);

        mockMvc.perform(delete("/api/patients/1"))
                .andExpect(status().isNoContent());

        verify(patientService).deletePatient(1);
    }

    // Test verifying that the correct patient details reach the service.
    @Test
    void testAddPatientServiceInteraction() throws Exception {
        PatientDto dto = new PatientDto(
                "David", 40, "Male", "Cold",
                "Bangalore", "9123456780"
        );

        when(patientService.createPatient(any(PatientDto.class)))
                .thenReturn(new Patient(
                        "David", 40, "Male", "Cold",
                        "Bangalore", "9123456780"
                ));

        mockMvc.perform(post("/api/patients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk());

        verify(patientService).createPatient(argThat(request ->
                request.getName().equals("David")
                        && request.getAge() == 40
                        && request.getDisease().equals("Cold")
        ));
    }
}
