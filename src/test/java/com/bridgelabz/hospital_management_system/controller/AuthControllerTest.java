
package com.bridgelabz.hospital_management_system.controller;

import com.bridgelabz.hospital_management_system.dto.AuthRequest;
import com.bridgelabz.hospital_management_system.dto.AuthResponse;
import com.bridgelabz.hospital_management_system.service.AuthService;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Tests the AuthController REST API endpoints.
 * Verifies user registration, login, and authentication responses.
 */
@WebMvcTest(AuthController.class)
@AutoConfigureMockMvc(addFilters = false)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private AuthService authService;

    // Test registering a user through the POST endpoint.
    @Test
    void testRegisterUser() throws Exception {
        AuthRequest request = new AuthRequest(
                "John", "john@gmail.com", "password123"
        );

        when(authService.registerUser(any(AuthRequest.class)))
                .thenReturn("User registered successfully");

        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(content().string(
                        "User registered successfully"
                ));

        verify(authService).registerUser(any(AuthRequest.class));
    }

    // Test logging in a user through the POST endpoint.
    @Test
    void testLoginUser() throws Exception {
        AuthRequest request = new AuthRequest(
                "John", "john@gmail.com", "password123"
        );

        AuthResponse response = new AuthResponse(
                "jwt-token",
                "Login successful",
                "john@gmail.com"
        );

        when(authService.loginUser(any(AuthRequest.class)))
                .thenReturn(response);

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("jwt-token"))
                .andExpect(jsonPath("$.message").value("Login successful"))
                .andExpect(jsonPath("$.username").value("john@gmail.com"));

        verify(authService).loginUser(any(AuthRequest.class));
    }

    // Test verifying registration details passed to AuthService.
    @Test
    void testRegisterUserServiceInteraction() throws Exception {
        AuthRequest request = new AuthRequest(
                "David", "david@gmail.com", "password123"
        );

        when(authService.registerUser(any(AuthRequest.class)))
                .thenReturn("User registered successfully");

        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());

        ArgumentCaptor<AuthRequest> captor =
                ArgumentCaptor.forClass(AuthRequest.class);

        verify(authService).registerUser(captor.capture());

        AuthRequest capturedRequest = captor.getValue();

        assertEquals("David", capturedRequest.getName());
        assertEquals("david@gmail.com", capturedRequest.getEmail());
        assertEquals("password123", capturedRequest.getPassword());
    }

    // Test verifying login credentials passed to AuthService.
    @Test
    void testLoginUserServiceInteraction() throws Exception {
        AuthRequest request = new AuthRequest(
                "John", "john@gmail.com", "password123"
        );

        when(authService.loginUser(any(AuthRequest.class)))
                .thenReturn(new AuthResponse(
                        "jwt-token",
                        "Login successful",
                        "john@gmail.com"
                ));

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());

        ArgumentCaptor<AuthRequest> captor =
                ArgumentCaptor.forClass(AuthRequest.class);

        verify(authService).loginUser(captor.capture());

        AuthRequest capturedRequest = captor.getValue();

        assertEquals("john@gmail.com", capturedRequest.getEmail());
        assertEquals("password123", capturedRequest.getPassword());
    }

    // Test verifying all fields returned in the login response.
    @Test
    void testLoginResponseDetails() throws Exception {
        AuthRequest request = new AuthRequest(
                "John", "john@gmail.com", "password123"
        );

        AuthResponse response = new AuthResponse(
                "generated-jwt-token",
                "Login successful",
                "john@gmail.com"
        );

        when(authService.loginUser(any(AuthRequest.class)))
                .thenReturn(response);

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token")
                        .value("generated-jwt-token"))
                .andExpect(jsonPath("$.message")
                        .value("Login successful"))
                .andExpect(jsonPath("$.username")
                        .value("john@gmail.com"));
    }
}
