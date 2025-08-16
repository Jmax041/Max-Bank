package com.max.bank.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class TransactionRequest {
    @NotNull(message = "amount cannot be null")
    //@Pattern(regexp = "^[0-9]+(\\.[0-9]+)?$", message = "Invalid amount format")
    @DecimalMin(value = "0.01", message = "Amount cannot be zero")
    private Double amount;

}
