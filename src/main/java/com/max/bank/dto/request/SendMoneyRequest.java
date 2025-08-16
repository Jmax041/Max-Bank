package com.max.bank.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class SendMoneyRequest {
    @NotBlank(message = "Contact number cannot be blank")
    @Size(min = 11, max = 11, message = "Invalid contact number")
    @Pattern(regexp = "^[0-9]*$", message = "Numerical characters only")
    private String recipientContactNumber;
    @NotNull(message = "Amount cannot be null")
    //@Pattern(regexp = "^[0-9]+(\\.[0-9]+)?$", message = "Invalid amount format")
    @DecimalMin(value = "0.01", message = "Amount cannot be equal to or less than zero")
    private Double amount;
}
