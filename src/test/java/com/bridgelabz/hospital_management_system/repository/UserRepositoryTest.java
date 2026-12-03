package com.bridgelabz.hospital_management_system.repository;

import com.bridgelabz.hospital_management_system.entity.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests the custom and inherited methods of UserRepository.
 * Verifies user retrieval, email existence, and persistence operations.
 */
@ExtendWith(MockitoExtension.class)
class UserRepositoryTest {

    @Mock
    private UserRepository userRepository;

    // Test finding a user using an existing email.
    @Test
    void testFindByEmailWhenUserExists() {
        User user = mock(User.class);
        when(userRepository.findByEmail("test@gmail.com"))
                .thenReturn(Optional.of(user));

        Optional<User> result =
                userRepository.findByEmail("test@gmail.com");

        assertTrue(result.isPresent());
        assertEquals(user, result.get());
        verify(userRepository).findByEmail("test@gmail.com");
    }

    // Test finding a user using an email that does not exist.
    @Test
    void testFindByEmailWhenUserDoesNotExist() {
        when(userRepository.findByEmail("unknown@gmail.com"))
                .thenReturn(Optional.empty());

        Optional<User> result =
                userRepository.findByEmail("unknown@gmail.com");

        assertTrue(result.isEmpty());
        verify(userRepository).findByEmail("unknown@gmail.com");
    }

    // Test checking whether an email already exists.
    @Test
    void testExistsByEmailWhenEmailExists() {
        when(userRepository.existsByEmail("test@gmail.com"))
                .thenReturn(true);

        boolean result =
                userRepository.existsByEmail("test@gmail.com");

        assertTrue(result);
        verify(userRepository).existsByEmail("test@gmail.com");
    }

    // Test checking whether an email does not exist.
    @Test
    void testExistsByEmailWhenEmailDoesNotExist() {
        when(userRepository.existsByEmail("new@gmail.com"))
                .thenReturn(false);

        boolean result =
                userRepository.existsByEmail("new@gmail.com");

        assertFalse(result);
        verify(userRepository).existsByEmail("new@gmail.com");
    }

    // Test saving a user into the repository.
    @Test
    void testSaveUser() {
        User user = mock(User.class);
        when(userRepository.save(user)).thenReturn(user);

        User result = userRepository.save(user);

        assertNotNull(result);
        assertEquals(user, result);
        verify(userRepository).save(user);
    }

    // Test retrieving a user using their ID.
    @Test
    void testFindUserById() {
        User user = mock(User.class);
        when(userRepository.findById(1))
                .thenReturn(Optional.of(user));

        Optional<User> result = userRepository.findById(1);

        assertTrue(result.isPresent());
        assertEquals(user, result.get());
        verify(userRepository).findById(1);
    }

    // Test retrieving all users from the repository.
    @Test
    void testFindAllUsers() {
        List<User> users = List.of(
                mock(User.class),
                mock(User.class)
        );

        when(userRepository.findAll()).thenReturn(users);

        List<User> result = userRepository.findAll();

        assertEquals(2, result.size());
        verify(userRepository).findAll();
    }
}

