package com.max.bank.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class GetUserNameBalanceResponse {
    private String userName;
    private String fullName;
    private Double balance;
}
