package com.max.bank.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SignUpRequest {
    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Email must be a valid email address")
    @Size(min = 10, max = 40, message = "Email must be between 10 and 40 characters")
    private String email;

    @NotBlank(message = "Password cannot be blank")
    @Size(min = 8, max = 99, message = "Password must be between 8 and 99 characters")
    private String password;

    @NotBlank(message = "Username cannot be blank")
    @Size(min = 3, max = 15, message = "Username must be between 3 and 15 characters")
    private String userName;

    @NotBlank(message = "Name cannot be blank")
    @Size(min = 8, max = 50, message = "Name must be between 8 and 50 characters")
    @Pattern(regexp = "^[A-Za-z ]*$", message = "No special and numerical characters allowed")
    private String fullName;

    @NotBlank(message = "Address cannot be blank")
    @Size(min = 10, max = 90, message = "Address must be between 10 and 90 characters")
    @Pattern(regexp = "^[A-Za-z0-9 ]*$", message = "No special characters allowed")
    private String address;

    @NotBlank(message = "Contact number cannot be blank")
    @Size(min = 11, max = 11, message = "Invalid contact number")
    @Pattern(regexp = "^[0-9]*$", message = "Numerical characters only")
    private String contactNumber;
}
