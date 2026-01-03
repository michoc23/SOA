package com.market.market.Dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
    @NotBlank(message = "fullname is required")
    @Size(min = 5, max = 50)
    String fullname,
    @NotBlank(message = "email is required")
    @Email(message = "email should be valid")
    String email,
    @NotBlank(message = "phone number is required")
    @Size(min = 6, max = 15)
    String phone_number,
    @NotBlank(message = "password is required")
    @Size(min = 8)
    String password
) {
}
