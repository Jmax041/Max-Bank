package com.max.bank.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class GetUserNameContactResponse {
    private String recipientFullName;
    private String contactNumber;
}
