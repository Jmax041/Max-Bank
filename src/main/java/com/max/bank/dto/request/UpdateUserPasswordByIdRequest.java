package com.max.bank.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UpdateUserPasswordByIdRequest {

    @NotNull(message = "userId cannot be null")
    public Long id;

    @NotBlank(message = "Password cannot be blank")
    @Size(min = 8, max = 99, message = "Password must be between 8 and 99 characters")
    private String password;
}
