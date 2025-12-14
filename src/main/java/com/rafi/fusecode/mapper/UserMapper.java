package com.rafi.fusecode.mapper;

import com.rafi.fusecode.dto.UserRequestDTO;
import com.rafi.fusecode.dto.UserResponseDTO;
import com.rafi.fusecode.model.Users;

public class UserMapper {

    public static UserResponseDTO toDTO(Users user){
        UserResponseDTO userDTO = new UserResponseDTO();
        userDTO.setId(user.getId().toString());
        userDTO.setName(user.getName());
        userDTO.setEmail(user.getEmail());
        userDTO.setCreatedAt(user.getCreatedAt().toString());
        return  userDTO;
    }

    public static Users toModel(UserRequestDTO userRequestDTO){
        Users user = new Users();
        user.setName(userRequestDTO.getName());
        user.setEmail(userRequestDTO.getEmail());
        user.setPassword(userRequestDTO.getPassword());
        return user;
    }
}
