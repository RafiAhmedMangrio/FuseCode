package com.rafi.fusecode.service;

import com.rafi.fusecode.dto.UserRequestDTO;
import com.rafi.fusecode.exception.EmailAlreadyExistsException;
import com.rafi.fusecode.exception.InvalidCredentialsException;
import com.rafi.fusecode.exception.UserNotFoundException;
import com.rafi.fusecode.model.Users;
import com.rafi.fusecode.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private JWTService jwtService;

    @InjectMocks
    private UserService userService;

    private UserRequestDTO validUserRequest;
    private Users mockUser;

    @BeforeEach
    void setUp() {
        validUserRequest = new UserRequestDTO();
        validUserRequest.setEmail("john@example.com");
        validUserRequest.setPassword("password123");

        mockUser = new Users();
        mockUser.setId(UUID.randomUUID());
        mockUser.setEmail("john@example.com");
    }

    @Test
    void registerUser_WithDuplicateEmail_ShouldThrowException() {
        when(userRepository.findByEmail(validUserRequest.getEmail()))
                .thenReturn(Optional.of(mockUser));

        assertThrows(EmailAlreadyExistsException.class, () ->
                userService.registerUser(validUserRequest)
        );

        verify(userRepository).findByEmail("john@example.com");
    }

    @Test
    void login_WithInvalidCredentials_ShouldThrowInvalidCredentialsException() {
        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenThrow(new BadCredentialsException("Invalid credentials"));

        assertThrows(InvalidCredentialsException.class, () ->
                userService.login(validUserRequest)
        );

        verify(jwtService, never()).generateToken(anyString());
    }

    @Test
    void login_WithNonExistentUser_ShouldThrowUserNotFoundException() {
        Authentication mockAuth = mock(Authentication.class);

        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenReturn(mockAuth);
        when(userRepository.findByEmail(validUserRequest.getEmail()))
                .thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () ->
                userService.login(validUserRequest)
        );

        verify(jwtService, never()).generateToken(anyString());
    }
}