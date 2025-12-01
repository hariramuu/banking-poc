package com.paytabs.system1.controller;

import com.paytabs.system1.dto.TransactionRequest;
import com.paytabs.system1.dto.TransactionResponse;
import com.paytabs.system1.service.System2Client;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@Validated
@CrossOrigin(origins = "*")
public class TransactionController {

    @Autowired
    private System2Client system2Client;

    @PostMapping("/transaction")
    public ResponseEntity<TransactionResponse> processTransaction(
            @Valid @RequestBody TransactionRequest request) {

        // Validate card number starts with "4"
        if (!request.getCardNumber().startsWith("4")) {
            TransactionResponse response = new TransactionResponse(
                    "declined",
                    "Card range not supported",
                    null
            );
            return ResponseEntity.ok(response);
        }

        // Route to System 2
        TransactionResponse response = system2Client.processTransaction(request);
        return ResponseEntity.ok(response);
    }
}



