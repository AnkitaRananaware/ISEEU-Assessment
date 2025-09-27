package com.example.library.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRegisterDTO {
    @NotBlank
    @Size(min=3, max=50)
    private String username;

    @NotBlank
        @Size(min=8, max=100)
    private String password;

    @NotBlank
    @Size(min=4, max=100)
    private String role;
}
