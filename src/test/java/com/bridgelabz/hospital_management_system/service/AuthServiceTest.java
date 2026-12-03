
package com.bridgelabz.hospital_management_system.service;

import com.bridgelabz.hospital_management_system.config.JwtService;
import com.bridgelabz.hospital_management_system.dto.AuthRequest;
import com.bridgelabz.hospital_management_system.dto.AuthResponse;
import com.bridgelabz.hospital_management_system.entity.Role;
import com.bridgelabz.hospital_management_system.entity.User;
import com.bridgelabz.hospital_management_system.repository.UserRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.ArgumentCaptor;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests the AuthService authentication and registration logic.
 * Verifies user registration, password encoding, login, and JWT generation.
 */
@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @Mock
    private AuthenticationManager authenticationManager;

    @InjectMocks
    private AuthService authService;

    // Test registering a new user successfully.
    @Test
    void testRegisterUser() {
        AuthRequest request = new AuthRequest(
                "John", "john@gmail.com", "password123"
        );

        when(userRepository.existsByEmail("john@gmail.com"))
                .thenReturn(false);
        when(passwordEncoder.encode("password123"))
                .thenReturn("encodedPassword");

        String result = authService.registerUser(request);

        assertEquals("User registered successfully", result);
        verify(userRepository).save(any(User.class));
    }

    // Test verifying registered user details and encoded password.
    @Test
    void testRegisterUserDetails() {
        AuthRequest request = new AuthRequest(
                "John", "john@gmail.com", "password123"
        );

        when(userRepository.existsByEmail("john@gmail.com"))
                .thenReturn(false);
        when(passwordEncoder.encode("password123"))
                .thenReturn("encodedPassword");

        authService.registerUser(request);

        ArgumentCaptor<User> captor =
                ArgumentCaptor.forClass(User.class);

        verify(userRepository).save(captor.capture());

        User savedUser = captor.getValue();

        assertEquals("John", savedUser.getName());
        assertEquals("john@gmail.com", savedUser.getEmail());
        assertEquals("encodedPassword", savedUser.getPassword());
        assertEquals(Role.ADMIN, savedUser.getRole());
    }

    // Test registering a user with an already registered email.
    @Test
    void testRegisterUserWithDuplicateEmail() {
        AuthRequest request = new AuthRequest(
                "John", "john@gmail.com", "password123"
        );

        when(userRepository.existsByEmail("john@gmail.com"))
                .thenReturn(true);

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> authService.registerUser(request)
        );

        assertEquals("Email already registered", exception.getMessage());

        verify(userRepository, never()).save(any(User.class));
        verify(passwordEncoder, never()).encode(anyString());
    }

    // Test logging in a user successfully.
    @Test
    void testLoginUser() {
        AuthRequest request = new AuthRequest(
                "John", "john@gmail.com", "password123"
        );

        Authentication authentication = mock(Authentication.class);

        when(authenticationManager.authenticate(any()))
                .thenReturn(authentication);
        when(jwtService.generateToken("john@gmail.com"))
                .thenReturn("jwt-token");

        AuthResponse response = authService.loginUser(request);

        assertNotNull(response);
        assertEquals("jwt-token", response.getToken());
        assertEquals("Login successful", response.getMessage());
        assertEquals("john@gmail.com", response.getUsername());
    }

    // Test verifying JWT generation during successful login.
    @Test
    void testJwtTokenGeneration() {
        AuthRequest request = new AuthRequest(
                "John", "john@gmail.com", "password123"
        );

        when(authenticationManager.authenticate(any()))
                .thenReturn(mock(Authentication.class));
        when(jwtService.generateToken("john@gmail.com"))
                .thenReturn("test-jwt-token");

        AuthResponse response = authService.loginUser(request);

        assertEquals("test-jwt-token", response.getToken());

        verify(jwtService).generateToken("john@gmail.com");
    }

    // Test authenticating a user with valid credentials.
    @Test
    void testAuthenticateUser() {
        Authentication authentication = mock(Authentication.class);

        when(authenticationManager.authenticate(any()))
                .thenReturn(authentication);

        Authentication result = authService.authenticate(
                "john@gmail.com", "password123"
        );

        assertNotNull(result);
        assertEquals(authentication, result);

        verify(authenticationManager).authenticate(any());
    }

    // Test authentication failure when invalid credentials are provided.
    @Test
    void testAuthenticateUserWithInvalidCredentials() {
        when(authenticationManager.authenticate(any()))
                .thenThrow(new BadCredentialsException("Invalid credentials"));

        assertThrows(
                BadCredentialsException.class,
                () -> authService.authenticate(
                        "john@gmail.com", "wrongPassword"
                )
        );

        verify(authenticationManager).authenticate(any());
    }
}
