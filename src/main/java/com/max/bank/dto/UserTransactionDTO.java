package com.max.bank.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class UserTransactionDTO {
    private Long id;
    private Double currentBalance;
    private Double amount;
    private Double newBalance;
    private LocalDateTime transactionTime;
    private String transactionType;
    private String remarks;
}
