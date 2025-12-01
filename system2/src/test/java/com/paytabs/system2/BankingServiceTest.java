package com.paytabs.system2;

import com.paytabs.system2.dto.TransactionRequest;
import com.paytabs.system2.dto.TransactionResponse;
import com.paytabs.system2.entity.Card;
import com.paytabs.system2.repository.CardRepository;
import com.paytabs.system2.repository.TransactionRepository;
import com.paytabs.system2.service.BankingService;
import com.paytabs.system2.util.PinHasher;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class BankingServiceTest {

    @Autowired
    private BankingService bankingService;

    @Autowired
    private CardRepository cardRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @BeforeEach
    void setUp() {
        transactionRepository.deleteAll();
        cardRepository.deleteAll();

        // Create test card
        Card card = new Card();
        card.setCardNumber("4123456789012345");
        card.setPinHash(PinHasher.hashPin("1234"));
        card.setBalance(5000.0);
        cardRepository.save(card);
    }

    @Test
    void testValidWithdrawal() {
        TransactionRequest request = new TransactionRequest();
        request.setCardNumber("4123456789012345");
        request.setPin("1234");
        request.setAmount(100.0);
        request.setType("withdraw");

        TransactionResponse response = bankingService.processTransaction(request);

        assertEquals("success", response.getStatus());
        assertEquals(4900.0, response.getBalance());
        
        Optional<Card> card = cardRepository.findByCardNumber("4123456789012345");
        assertTrue(card.isPresent());
        assertEquals(4900.0, card.get().getBalance());
    }

    @Test
    void testValidTopup() {
        TransactionRequest request = new TransactionRequest();
        request.setCardNumber("4123456789012345");
        request.setPin("1234");
        request.setAmount(500.0);
        request.setType("topup");

        TransactionResponse response = bankingService.processTransaction(request);

        assertEquals("success", response.getStatus());
        assertEquals(5500.0, response.getBalance());
    }

    @Test
    void testInvalidPIN() {
        TransactionRequest request = new TransactionRequest();
        request.setCardNumber("4123456789012345");
        request.setPin("9999");
        request.setAmount(100.0);
        request.setType("withdraw");

        TransactionResponse response = bankingService.processTransaction(request);

        assertEquals("declined", response.getStatus());
        assertEquals("Invalid PIN", response.getReason());
        assertEquals(5000.0, response.getBalance());
    }

    @Test
    void testInvalidCard() {
        TransactionRequest request = new TransactionRequest();
        request.setCardNumber("9999999999999999");
        request.setPin("1234");
        request.setAmount(100.0);
        request.setType("withdraw");

        TransactionResponse response = bankingService.processTransaction(request);

        assertEquals("declined", response.getStatus());
        assertEquals("Card not found", response.getReason());
    }

    @Test
    void testInsufficientBalance() {
        TransactionRequest request = new TransactionRequest();
        request.setCardNumber("4123456789012345");
        request.setPin("1234");
        request.setAmount(10000.0);
        request.setType("withdraw");

        TransactionResponse response = bankingService.processTransaction(request);

        assertEquals("declined", response.getStatus());
        assertEquals("Insufficient balance", response.getReason());
        assertEquals(5000.0, response.getBalance());
    }
}



