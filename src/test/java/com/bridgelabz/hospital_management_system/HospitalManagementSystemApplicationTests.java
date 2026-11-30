package com.bridgelabz.hospital_management_system;
import com.bridgelabz.hospital_management_system.controller.*; import org.junit.jupiter.api.Test; import org.springframework.web.bind.annotation.RequestMapping; import static org.junit.jupiter.api.Assertions.*;
class HospitalManagementSystemApplicationTests { @Test void controllersExposeTheirApiPaths(){assertAll(()->assertEquals("/api/auth",AuthController.class.getAnnotation(RequestMapping.class).value()[0]),()->assertEquals("/api/patients",PatientController.class.getAnnotation(RequestMapping.class).value()[0]));} }
