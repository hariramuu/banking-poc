package com.paytabs.system2.controller;

import com.paytabs.system2.dto.TransactionDTO;
import com.paytabs.system2.dto.TransactionRequest;
import com.paytabs.system2.dto.TransactionResponse;
import com.paytabs.system2.service.BankingService;
import com.paytabs.system2.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class BankingController {

    @Autowired
    private BankingService bankingService;

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/process")
    public ResponseEntity<TransactionResponse> processTransaction(
            @RequestBody TransactionRequest request) {
        TransactionResponse response = bankingService.processTransaction(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/transactions")
    public ResponseEntity<List<TransactionDTO>> getAllTransactions() {
        return ResponseEntity.ok(transactionService.getAllTransactions());
    }

    @GetMapping("/transactions/{cardNumber}")
    public ResponseEntity<List<TransactionDTO>> getTransactionsByCard(
            @PathVariable String cardNumber) {
        return ResponseEntity.ok(transactionService.getTransactionsByCard(cardNumber));
    }
}

