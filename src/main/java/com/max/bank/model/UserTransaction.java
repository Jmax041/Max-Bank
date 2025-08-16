package com.max.bank.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class UserTransaction {
    private Long id;
    @NonNull
    private Long userId;
    @NonNull
    private Double currentBalance;
    @NonNull
    private Double amount;
    @NonNull
    private Double newBalance;
    @NonNull
    private LocalDateTime transactionTime;
    @NonNull
    private String transactionType;
    @NonNull
    private String remarks;
}

