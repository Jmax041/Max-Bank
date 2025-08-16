package com.max.bank.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ChangePasswordRequest {

    @NotBlank(message = "Current Password cannot be blank")
    private String oldPassword;

    @NotBlank(message = "New Password cannot be blank")
    @Size(min = 8, max = 99, message = "Password must be between 8 and 99 characters")
    private String newPassword;
}
