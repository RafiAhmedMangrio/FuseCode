package com.rafi.fusecode.controller;

import com.rafi.fusecode.dto.LoginResponseDTO;
import com.rafi.fusecode.dto.UserRequestDTO;
import com.rafi.fusecode.dto.UserResponseDTO;
import com.rafi.fusecode.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/auth")
@Tag(name = "Authentication", description = "User registration and login endpoints")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    @Operation(
            summary = "Register a new user",
            description = "Create a new user account with email, password, and name"
    )
    public ResponseEntity<UserResponseDTO> registerUser(@Valid @RequestBody UserRequestDTO userRequestDTO){
        UserResponseDTO userResponseDTO = userService.registerUser(userRequestDTO);
        return ResponseEntity.ok().body(userResponseDTO);
    }

    @GetMapping
    public String test(){
        return "Dummy";
    }

    @PostMapping("/login")
    @Operation(
            summary = "User login",
            description = "Authenticate user and return JWT token"
    )
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody UserRequestDTO userRequestDTO) {
        LoginResponseDTO loginResponseDTO = userService.login(userRequestDTO);
        return ResponseEntity.ok().body(loginResponseDTO);
    }



}
