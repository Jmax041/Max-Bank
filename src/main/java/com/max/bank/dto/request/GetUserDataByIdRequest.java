package com.max.bank.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class GetUserDataByIdRequest {
    @NotNull(message = "userId cannot be null")
    public Long id;
}
