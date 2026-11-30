package com.bridgelabz.hospital_management_system;
import com.bridgelabz.hospital_management_system.config.JwtService; import org.junit.jupiter.api.Test; import static org.junit.jupiter.api.Assertions.*;
class HospitalManagementSystemApplicationTests { @Test void jwtServiceExposesTokenOperations(){assertAll(()->assertDoesNotThrow(()->JwtService.class.getMethod("generateToken",String.class)),()->assertDoesNotThrow(()->JwtService.class.getMethod("extractUsername",String.class)),()->assertDoesNotThrow(()->JwtService.class.getMethod("isTokenValid",String.class,String.class)));} }
