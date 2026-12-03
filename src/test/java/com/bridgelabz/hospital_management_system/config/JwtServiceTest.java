
package com.bridgelabz.hospital_management_system.config;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.test.util.ReflectionTestUtils;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the JwtService token management functionality.
 * Verifies JWT generation, username extraction, validation, and expiration.
 */
class JwtServiceTest {

    private JwtService jwtService;

    private String secretKey;

    // Initialize JwtService with test configuration properties.
    @BeforeEach
    void setUp() {
        jwtService = new JwtService();

        byte[] keyBytes =
                "0123456789abcdef0123456789abcdef".getBytes();

        secretKey = Base64.getEncoder().encodeToString(keyBytes);

        ReflectionTestUtils.setField(jwtService, "secretKey", secretKey);
        ReflectionTestUtils.setField(jwtService, "jwtExpiration", 60000L);
    }

    // Test generating a JWT token for a username.
    @Test
    void testGenerateToken() {
        String token = jwtService.generateToken("john@gmail.com");

        assertNotNull(token);
        assertFalse(token.isEmpty());
    }

    // Test extracting the username from a generated JWT token.
    @Test
    void testExtractUsername() {
        String token = jwtService.generateToken("john@gmail.com");

        String username = jwtService.extractUsername(token);

        assertEquals("john@gmail.com", username);
    }

    // Test validating a token with the correct username.
    @Test
    void testIsTokenValidWithCorrectUsername() {
        String token = jwtService.generateToken("john@gmail.com");

        boolean result = jwtService.isTokenValid(
                token, "john@gmail.com"
        );

        assertTrue(result);
    }

    // Test rejecting a token when the username does not match.
    @Test
    void testIsTokenValidWithIncorrectUsername() {
        String token = jwtService.generateToken("john@gmail.com");

        boolean result = jwtService.isTokenValid(
                token, "david@gmail.com"
        );

        assertFalse(result);
    }

    // Test checking the expiration status of a valid token.
    @Test
    void testIsTokenExpiredWhenTokenIsValid() {
        String token = jwtService.generateToken("john@gmail.com");

        boolean result = jwtService.isTokenExpired(token);

        assertFalse(result);
    }

    // Test identifying a JWT token that has already expired.
    @Test
    void testIsTokenExpiredWhenTokenHasExpired() {
        String expiredToken = createToken(
                "john@gmail.com",
                new Date(System.currentTimeMillis() - 10000)
        );

        assertThrows(
                io.jsonwebtoken.ExpiredJwtException.class,
                () -> jwtService.isTokenExpired(expiredToken)
        );
    }

    // Test handling an invalid JWT token.
    @Test
    void testExtractUsernameFromInvalidToken() {
        assertThrows(
                RuntimeException.class,
                () -> jwtService.extractUsername("invalid-token")
        );
    }

    // Create a signed JWT token with the specified expiration date.
    private String createToken(String username, Date expiration) {
        SecretKey key = Keys.hmacShaKeyFor(
                Base64.getDecoder().decode(secretKey)
        );

        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date(System.currentTimeMillis() - 20000))
                .expiration(expiration)
                .signWith(key)
                .compact();
    }
}
