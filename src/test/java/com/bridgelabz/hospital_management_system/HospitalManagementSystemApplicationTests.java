package com.bridgelabz.hospital_management_system;
import com.bridgelabz.hospital_management_system.repository.PatientRepository; import org.junit.jupiter.api.Test; import org.springframework.data.jpa.repository.JpaRepository; import static org.junit.jupiter.api.Assertions.*;
class HospitalManagementSystemApplicationTests { @Test void patientRepositoryUsesJpaRepository(){assertTrue(JpaRepository.class.isAssignableFrom(PatientRepository.class));} }
