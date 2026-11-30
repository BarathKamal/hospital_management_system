package com.bridgelabz.hospital_management_system;
import com.bridgelabz.hospital_management_system.entity.*; import org.junit.jupiter.api.Test; import static org.junit.jupiter.api.Assertions.*;
class HospitalManagementSystemApplicationTests { @Test void patientKeepsItsDetails(){Patient p=new Patient("Asha",30,"Female","Flu","Pune","1234567890"); assertAll(()->assertEquals("Asha",p.getName()),()->assertEquals(30,p.getAge()),()->assertEquals("Flu",p.getDisease()));} @Test void roleValuesAreAvailable(){assertArrayEquals(new Role[]{Role.ADMIN,Role.USER},Role.values());} }
