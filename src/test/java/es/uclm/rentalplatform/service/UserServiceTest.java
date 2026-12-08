package es.uclm.rentalplatform.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.uclm.rentalplatform.domain.User;
import es.uclm.rentalplatform.repository.UserRepository;

/**
 * Pruebas unitarias de las reglas de registro de UserService.
 * El repositorio se simula para probar solo la lógica del servicio.
 * Casos documentados en docs/testing/TEST_PLAN.md.
 */
class UserServiceTest {

    private static final String REQUIRED_FIELDS_MESSAGE =
            "Todos los campos son obligatorios";
    private static final String DUPLICATED_EMAIL_MESSAGE =
            "Ese correo ya está registrado";

    private UserRepository repository;
    private UserService service;

    @BeforeEach
    void setUp() {
        repository = mock(UserRepository.class);
        service = new UserService(repository);
    }

    // RU-01
    @Test
    void shouldSaveUserWhenDataIsValidAndEmailIsNew() {
        // Arrange
        when(repository.findByEmail("ana@example.com"))
                .thenReturn(Optional.empty());
        when(repository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        User result = service.register("Ana", "ana@example.com");

        // Assert
        assertEquals("Ana", result.getName());
        assertEquals("ana@example.com", result.getEmail());
        verify(repository).save(any(User.class));
    }

    // RU-02
    @Test
    void shouldRejectUserWhenNameIsBlank() {
        // Act
        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class,
                () -> service.register("", "ana@example.com"));

        // Assert
        assertEquals(REQUIRED_FIELDS_MESSAGE, error.getMessage());
        verify(repository, never()).save(any(User.class));
    }

    // RU-03
    @Test
    void shouldRejectUserWhenEmailIsBlank() {
        // Act
        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class,
                () -> service.register("Ana", ""));

        // Assert
        assertEquals(REQUIRED_FIELDS_MESSAGE, error.getMessage());
        verify(repository, never()).save(any(User.class));
    }

    // RU-04
    @Test
    void shouldRejectUserWhenEmailIsAlreadyRegistered() {
        // Arrange
        when(repository.findByEmail("ana@example.com"))
                .thenReturn(Optional.of(new User("Ana", "ana@example.com")));

        // Act
        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class,
                () -> service.register("Ana", "ana@example.com"));

        // Assert
        assertEquals(DUPLICATED_EMAIL_MESSAGE, error.getMessage());
        verify(repository, never()).save(any(User.class));
    }

    // RU-05a
    @Test
    void shouldRejectUserWhenNameIsNull() {
        // Act
        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class,
                () -> service.register(null, "ana@example.com"));

        // Assert
        assertEquals(REQUIRED_FIELDS_MESSAGE, error.getMessage());
        verify(repository, never()).save(any(User.class));
    }

    // RU-05b
    @Test
    void shouldRejectUserWhenEmailIsOnlySpaces() {
        // Act
        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class,
                () -> service.register("Ana", "   "));

        // Assert
        assertEquals(REQUIRED_FIELDS_MESSAGE, error.getMessage());
        verify(repository, never()).save(any(User.class));
    }
}