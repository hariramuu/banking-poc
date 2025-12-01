package com.paytabs.system2.service;

import com.paytabs.system2.dto.TransactionRequest;
import com.paytabs.system2.dto.TransactionResponse;
import com.paytabs.system2.entity.Card;
import com.paytabs.system2.entity.Transaction;
import com.paytabs.system2.repository.CardRepository;
import com.paytabs.system2.repository.TransactionRepository;
import com.paytabs.system2.util.PinHasher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class BankingService {

    @Autowired
    private CardRepository cardRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Transactional
    public TransactionResponse processTransaction(TransactionRequest request) {
        // Find card
        Optional<Card> cardOpt = cardRepository.findByCardNumber(request.getCardNumber());
        if (cardOpt.isEmpty()) {
            saveTransaction(request, "declined", "Card not found");
            return new TransactionResponse("declined", "Card not found", null);
        }

        Card card = cardOpt.get();

        // Validate PIN
        if (!PinHasher.verifyPin(request.getPin(), card.getPinHash())) {
            saveTransaction(request, "declined", "Invalid PIN");
            return new TransactionResponse("declined", "Invalid PIN", card.getBalance());
        }

        // Process transaction
        if ("withdraw".equals(request.getType())) {
            return processWithdrawal(card, request);
        } else if ("topup".equals(request.getType())) {
            return processTopup(card, request);
        } else {
            saveTransaction(request, "declined", "Invalid transaction type");
            return new TransactionResponse("declined", "Invalid transaction type", card.getBalance());
        }
    }

    private TransactionResponse processWithdrawal(Card card, TransactionRequest request) {
        if (card.getBalance() < request.getAmount()) {
            saveTransaction(request, "declined", "Insufficient balance");
            return new TransactionResponse("declined", "Insufficient balance", card.getBalance());
        }

        card.setBalance(card.getBalance() - request.getAmount());
        cardRepository.save(card);
        saveTransaction(request, "success", "Withdrawal successful");
        return new TransactionResponse("success", "Withdrawal successful", card.getBalance());
    }

    private TransactionResponse processTopup(Card card, TransactionRequest request) {
        card.setBalance(card.getBalance() + request.getAmount());
        cardRepository.save(card);
        saveTransaction(request, "success", "Top-up successful");
        return new TransactionResponse("success", "Top-up successful", card.getBalance());
    }

    private void saveTransaction(TransactionRequest request, String status, String reason) {
        Transaction transaction = new Transaction();
        transaction.setCardNumber(request.getCardNumber());
        transaction.setAmount(request.getAmount());
        transaction.setType(request.getType());
        transaction.setTimestamp(LocalDateTime.now());
        transaction.setStatus(status);
        transactionRepository.save(transaction);
    }
}



