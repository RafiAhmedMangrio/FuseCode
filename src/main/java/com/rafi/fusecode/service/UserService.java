package com.rafi.fusecode.service;

import com.rafi.fusecode.dto.LoginResponseDTO;
import com.rafi.fusecode.dto.UserRequestDTO;
import com.rafi.fusecode.dto.UserResponseDTO;
import com.rafi.fusecode.exception.EmailAlreadyExistsException;
import com.rafi.fusecode.exception.InvalidCredentialsException;
import com.rafi.fusecode.exception.UserNotFoundException;
import com.rafi.fusecode.mapper.UserMapper;
import com.rafi.fusecode.model.Users;
import com.rafi.fusecode.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private UserRepository userRepository;

    private PasswordEncoder passwordEncoder;
    private AuthenticationManager authenticationManager;
    private JWTService jwtService;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JWTService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public UserResponseDTO registerUser(UserRequestDTO userRequestDTO) {

        if(userRepository.findByEmail(userRequestDTO.getEmail()).isPresent()) {
            throw new EmailAlreadyExistsException(userRequestDTO.getEmail());
        }
        Users newUser = UserMapper.toModel(userRequestDTO);
        newUser.setPassword(passwordEncoder.encode(newUser.getPassword()));
        Users savedUser = userRepository.save(newUser);
        return UserMapper.toDTO(savedUser);

    }

    public LoginResponseDTO login(UserRequestDTO userRequestDTO) {

        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            userRequestDTO.getEmail(),
                            userRequestDTO.getPassword()
                    )
            );

            Users user = userRepository.findByEmail(userRequestDTO.getEmail())
                    .orElseThrow(() -> new UserNotFoundException());

            String jwtToken = jwtService.generateToken(user.getEmail());
            UserResponseDTO userDTO = UserMapper.toDTO(user);
            return new LoginResponseDTO(jwtToken, userDTO);

        } catch (BadCredentialsException e) {
            throw new InvalidCredentialsException();
        }

    }
}
