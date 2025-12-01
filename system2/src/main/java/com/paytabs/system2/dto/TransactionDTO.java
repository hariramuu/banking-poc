package com.paytabs.system2.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionDTO {
    private Long id;
    private String cardNumber;
    private Double amount;
    private String type;
    private LocalDateTime timestamp;
    private String status;
}



