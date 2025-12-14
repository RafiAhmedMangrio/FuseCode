package com.rafi.fusecode.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;

public class UserRequestDTO {

    @NotBlank(message = "Name is required", groups = Registration.class)
    private String name;

    @NotBlank(message = "Email is required", groups = {Registration.class, Login.class})
    @Email(message = "Email should be valid", groups = {Registration.class, Login.class})
    private String email;

    @NotBlank(message = "Password is required", groups = {Registration.class, Login.class})
    private String password;



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
