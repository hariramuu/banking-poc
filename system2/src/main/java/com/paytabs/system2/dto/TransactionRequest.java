package com.paytabs.system2.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionRequest {
    private String cardNumber;
    private String pin;
    private Double amount;
    private String type;
}



