package com.example;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertThrows;

class UserServiceTest {

    @Test
    void shouldReturnFormattedUserName_usingMockito() {

        // Arrange
        UserRepository repository = Mockito.mock(UserRepository.class);
        when(repository.findById(1))
                .thenReturn(new User("Blaze", "blaze@example.com"));

        UserService service = new UserService(repository);

        // Act
        String result = service.getUserDisplayName(1);

        // Assert
        assertEquals("Blaze <blaze@example.com>", result);
    }

    @Test
    void shouldThrowExceptionForInvalidUserId() {

        // Arrange
        UserRepository repository = Mockito.mock(UserRepository.class);
        UserService service = new UserService(repository);

        // Act + Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> service.getUserDisplayName(0)
        );
    }

    @Test
    void shouldThrowExceptionWhenUserNotFound() {

        // Arrange
        UserRepository repository = Mockito.mock(UserRepository.class);
        when(repository.findById(2)).thenReturn(null);

        UserService service = new UserService(repository);

        // Act + Assert
        assertThrows(
                IllegalStateException.class,
                () -> service.getUserDisplayName(2)
        );
    }
}