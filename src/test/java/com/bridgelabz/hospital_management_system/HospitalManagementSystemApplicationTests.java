package com.bridgelabz.hospital_management_system;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import static org.junit.jupiter.api.Assertions.assertTrue;
class HospitalManagementSystemApplicationTests {
 @Test void applicationIsConfiguredAsSpringBootApplication() {
  assertTrue(HospitalManagementSystemApplication.class.isAnnotationPresent(SpringBootApplication.class));
 }
}
