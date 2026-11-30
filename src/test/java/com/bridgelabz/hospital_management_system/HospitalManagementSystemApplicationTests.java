package com.bridgelabz.hospital_management_system;
import com.bridgelabz.hospital_management_system.service.PatientService; import org.junit.jupiter.api.Test; import static org.junit.jupiter.api.Assertions.*;
class HospitalManagementSystemApplicationTests { @Test void patientServiceExposesPatientLookup(){assertDoesNotThrow(()->PatientService.class.getMethod("getPatientById",int.class));} }
