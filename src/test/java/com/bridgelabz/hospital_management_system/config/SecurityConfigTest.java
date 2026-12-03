
package com.bridgelabz.hospital_management_system.config;

import com.bridgelabz.hospital_management_system.entity.Role;
import com.bridgelabz.hospital_management_system.entity.User;
import com.bridgelabz.hospital_management_system.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests the SecurityConfig Spring Security configuration.
 * Verifies password encoding, user loading, and authentication manager creation.
 */
@ExtendWith(MockitoExtension.class)
class SecurityConfigTest {

    @Mock
    private UserRepository userRepository;

    private SecurityConfig securityConfig;

    // Initialize SecurityConfig before each test.
    @BeforeEach
    void setUp() {
        securityConfig = new SecurityConfig(userRepository);
    }

    // Test creating the BCrypt password encoder bean.
    @Test
    void testPasswordEncoderBean() {
        PasswordEncoder passwordEncoder =
                securityConfig.passwordEncoder();

        assertNotNull(passwordEncoder);
        assertInstanceOf(
                org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder.class,
                passwordEncoder
        );
    }

    // Test encoding a plain-text password.
    @Test
    void testPasswordEncoding() {
        PasswordEncoder passwordEncoder =
                securityConfig.passwordEncoder();

        String encodedPassword =
                passwordEncoder.encode("password123");

        assertNotNull(encodedPassword);
        assertNotEquals("password123", encodedPassword);
    }

    // Test matching a plain-text password against its encoded value.
    @Test
    void testPasswordMatching() {
        PasswordEncoder passwordEncoder =
                securityConfig.passwordEncoder();

        String encodedPassword =
                passwordEncoder.encode("password123");

        assertTrue(
                passwordEncoder.matches(
                        "password123", encodedPassword
                )
        );

        assertFalse(
                passwordEncoder.matches(
                        "wrongPassword", encodedPassword
                )
        );
    }

    // Test loading an existing user through UserDetailsService.
    @Test
    void testUserDetailsServiceWithExistingUser() {
        User user = mock(User.class);

        when(user.getEmail()).thenReturn("john@gmail.com");
        when(user.getPassword()).thenReturn("encodedPassword");
        when(user.getRole()).thenReturn(Role.ADMIN);

        when(userRepository.findByEmail("john@gmail.com"))
                .thenReturn(Optional.of(user));

        UserDetailsService userDetailsService =
                securityConfig.userDetailsService();

        UserDetails userDetails =
                userDetailsService.loadUserByUsername("john@gmail.com");

        assertNotNull(userDetails);
        assertEquals("john@gmail.com", userDetails.getUsername());
        assertEquals("encodedPassword", userDetails.getPassword());
        assertTrue(
                userDetails.getAuthorities().stream()
                        .anyMatch(authority ->
                                authority.getAuthority().equals("ROLE_ADMIN"))
        );

        verify(userRepository).findByEmail("john@gmail.com");
    }

    // Test throwing an exception when the requested user does not exist.
    @Test
    void testUserDetailsServiceWithNonExistingUser() {
        when(userRepository.findByEmail("unknown@gmail.com"))
                .thenReturn(Optional.empty());

        UserDetailsService userDetailsService =
                securityConfig.userDetailsService();

        assertThrows(
                UsernameNotFoundException.class,
                () -> userDetailsService.loadUserByUsername(
                        "unknown@gmail.com"
                )
        );

        verify(userRepository).findByEmail("unknown@gmail.com");
    }

    // Test retrieving the AuthenticationManager bean.
    @Test
    void testAuthenticationManagerBean() throws Exception {
        AuthenticationConfiguration configuration =
                mock(AuthenticationConfiguration.class);

        AuthenticationManager expectedManager =
                mock(AuthenticationManager.class);

        when(configuration.getAuthenticationManager())
                .thenReturn(expectedManager);

        AuthenticationManager actualManager =
                securityConfig.authenticationManager(configuration);

        assertNotNull(actualManager);
        assertSame(expectedManager, actualManager);

        verify(configuration).getAuthenticationManager();
    }
}
