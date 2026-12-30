package com.example.user_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequestDto(
        @NotBlank(message = "Name is required")
        @Size(max = 100,message = "Name cannot exceed 100 character")
        String name,

        @NotBlank(message = "Email is required")
        @Email(message = "please provode a valid email")
        @Size(max = 150,message = "Email cannot exceed 150 character")
        String email,

        @Size(max = 20,message = "phone no cannot exceed 20 character")
        String phone
) {
}
