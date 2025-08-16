package com.max.bank.dto.response;

import com.max.bank.model.Role;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LogInResponse {
    private String token;
}
