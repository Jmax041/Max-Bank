package com.max.bank.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class SendMoneyResponse {
    Long id;
    String recipientFullName;
    String recipientContactNumber;
    Double amount;
    LocalDateTime transactionTime;
    String transactionType;
}
