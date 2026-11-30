package com.bridgelabz.hospital_management_system;
import org.junit.jupiter.api.Test; import java.nio.file.Files; import java.nio.file.Path; import static org.junit.jupiter.api.Assertions.*;
class HospitalManagementSystemApplicationTests { @Test void readmeDocumentsUseCase7ControllerLayer() throws Exception {assertTrue(Files.readString(Path.of("README.md")).contains("Use Case 7: Create Controller Layer"));} }
