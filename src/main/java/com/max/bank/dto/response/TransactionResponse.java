package com.max.bank.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NonNull;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class TransactionResponse {
    private Long id;
    private Double amount;
    private Double newBalance;
    private LocalDateTime transactionTime;
    private String transactionType;
}
