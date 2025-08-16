package com.max.bank.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UpdateUserBalanceRequest {
    @NotNull(message = "userId cannot be null")
    public Long id;
    @NotNull(message = "balance cannot be null")
    private Double newBalance;
}
