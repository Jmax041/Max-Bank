package com.max.bank.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NonNull;

@Data
@AllArgsConstructor
public class UserInformation {
    @NonNull private Long id;
    @NonNull private String userName;
    @NonNull private String fullName;
    @NonNull private String address;
    @NonNull private String contactNumber;
    @NonNull private Double balance;
}
