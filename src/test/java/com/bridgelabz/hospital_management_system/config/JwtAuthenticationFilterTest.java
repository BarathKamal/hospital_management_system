
package com.bridgelabz.hospital_management_system.config;

import jakarta.servlet.FilterChain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import io.jsonwebtoken.JwtException;

/**
 * Tests the JwtAuthenticationFilter request processing functionality.
 * Verifies JWT extraction, validation, authentication, and error handling.
 */
@ExtendWith(MockitoExtension.class)
class JwtAuthenticationFilterTest {

    @Mock
    private JwtService jwtService;

    @Mock
    private UserDetailsService userDetailsService;

    private JwtAuthenticationFilter jwtAuthenticationFilter;

    // Initialize the filter and clear the security context before each test.
    @BeforeEach
    void setUp() {
        jwtAuthenticationFilter =
                new JwtAuthenticationFilter(jwtService, userDetailsService);

        SecurityContextHolder.clearContext();
    }

    // Test continuing the filter chain when Authorization header is missing.
    @Test
    void testDoFilterWithoutAuthorizationHeader() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();
        FilterChain chain = mock(FilterChain.class);

        jwtAuthenticationFilter.doFilterInternal(request, response, chain);

        verify(chain).doFilter(request, response);
        verifyNoInteractions(jwtService, userDetailsService);
    }

    // Test continuing the filter chain when Bearer prefix is missing.
    @Test
    void testDoFilterWithInvalidAuthorizationHeader() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Basic token123");

        MockHttpServletResponse response = new MockHttpServletResponse();
        FilterChain chain = mock(FilterChain.class);

        jwtAuthenticationFilter.doFilterInternal(request, response, chain);

        verify(chain).doFilter(request, response);
        verifyNoInteractions(jwtService, userDetailsService);
    }

    // Test setting authentication when a valid JWT token is provided.
    @Test
    void testDoFilterWithValidToken() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Bearer valid-token");

        MockHttpServletResponse response = new MockHttpServletResponse();
        FilterChain chain = mock(FilterChain.class);

        UserDetails userDetails = User.withUsername("john@gmail.com")
                .password("encodedPassword")
                .roles("ADMIN")
                .build();

        when(jwtService.extractUsername("valid-token"))
                .thenReturn("john@gmail.com");
        when(userDetailsService.loadUserByUsername("john@gmail.com"))
                .thenReturn(userDetails);
        when(jwtService.isTokenValid("valid-token", "john@gmail.com"))
                .thenReturn(true);

        jwtAuthenticationFilter.doFilterInternal(request, response, chain);

        assertNotNull(
                SecurityContextHolder.getContext().getAuthentication()
        );

        assertEquals(
                "john@gmail.com",
                SecurityContextHolder.getContext()
                        .getAuthentication().getName()
        );

        verify(chain).doFilter(request, response);
    }

    // Test clearing the security context when the JWT token is invalid.
    @Test
    void testDoFilterWithInvalidToken() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Bearer invalid-token");

        MockHttpServletResponse response = new MockHttpServletResponse();
        FilterChain chain = mock(FilterChain.class);

        when(jwtService.extractUsername("invalid-token"))
                .thenThrow(new JwtException("Invalid token"));

        jwtAuthenticationFilter.doFilterInternal(request, response, chain);

        assertNull(
                SecurityContextHolder.getContext().getAuthentication()
        );

        verify(chain).doFilter(request, response);
    }

    // Test clearing the security context when the username is not found.
    @Test
    void testDoFilterWhenUserNotFound() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Bearer valid-token");

        MockHttpServletResponse response = new MockHttpServletResponse();
        FilterChain chain = mock(FilterChain.class);

        when(jwtService.extractUsername("valid-token"))
                .thenReturn("unknown@gmail.com");

        when(userDetailsService.loadUserByUsername("unknown@gmail.com"))
                .thenThrow(
                        new org.springframework.security.core.userdetails
                                .UsernameNotFoundException("User not found")
                );

        jwtAuthenticationFilter.doFilterInternal(request, response, chain);

        assertNull(
                SecurityContextHolder.getContext().getAuthentication()
        );

        verify(chain).doFilter(request, response);
    }

    // Test skipping authentication when the security context already contains authentication.
    @Test
    void testDoFilterWhenAuthenticationAlreadyExists() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Bearer valid-token");

        MockHttpServletResponse response = new MockHttpServletResponse();
        FilterChain chain = mock(FilterChain.class);

        UsernamePasswordAuthenticationToken existingAuthentication =
                new UsernamePasswordAuthenticationToken(
                        "existing-user", null
                );

        SecurityContextHolder.getContext()
                .setAuthentication(existingAuthentication);

        when(jwtService.extractUsername("valid-token"))
                .thenReturn("john@gmail.com");

        jwtAuthenticationFilter.doFilterInternal(request, response, chain);

        assertSame(
                existingAuthentication,
                SecurityContextHolder.getContext().getAuthentication()
        );

        verifyNoInteractions(userDetailsService);
        verify(chain).doFilter(request, response);
    }

    // Test skipping user lookup when the extracted username is null.
    @Test
    void testDoFilterWithNullUsername() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Bearer valid-token");

        MockHttpServletResponse response = new MockHttpServletResponse();
        FilterChain chain = mock(FilterChain.class);

        when(jwtService.extractUsername("valid-token"))
                .thenReturn(null);

        jwtAuthenticationFilter.doFilterInternal(request, response, chain);

        assertNull(
                SecurityContextHolder.getContext().getAuthentication()
        );

        verifyNoInteractions(userDetailsService);
        verify(chain).doFilter(request, response);
    }
}

