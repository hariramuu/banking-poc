package com.paytabs.system1.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionRequest {
    @NotBlank(message = "Card number is required")
    @Pattern(regexp = "^\\d+$", message = "Card number must contain only digits")
    private String cardNumber;

    @NotBlank(message = "PIN is required")
    @Pattern(regexp = "^\\d+$", message = "PIN must contain only digits")
    private String pin;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
    private Double amount;

    @NotBlank(message = "Type is required")
    @Pattern(regexp = "^(withdraw|topup)$", message = "Type must be either 'withdraw' or 'topup'")
    private String type;
}



