package com.max.bank.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class GetUserIdByNameContactRequest {
    @NotBlank(message = "Name cannot be blank")
    @Size(min = 8, max = 50, message = "Name must be between 8 and 50 characters")
    @Pattern(regexp = "^[A-Za-z ]*$", message = "No special and numerical characters allowed")
    private String fullName;
    @NotBlank(message = "Contact number cannot be blank")
    @Size(min = 11, max = 11, message = "Invalid contact number")
    @Pattern(regexp = "^[0-9]*$", message = "Numerical characters only")
    private String contactNumber;
}
