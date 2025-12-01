package com.paytabs.system2.controller;

import com.paytabs.system2.dto.AuthRequest;
import com.paytabs.system2.dto.AuthResponse;
import com.paytabs.system2.entity.Card;
import com.paytabs.system2.repository.CardRepository;
import com.paytabs.system2.util.PinHasher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private CardRepository cardRepository;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        Optional<Card> cardOpt = cardRepository.findByCardNumber(request.getCardNumber());
        
        if (cardOpt.isEmpty()) {
            return ResponseEntity.ok(new AuthResponse(false, "Card not found", null));
        }

        Card card = cardOpt.get();
        if (!PinHasher.verifyPin(request.getPin(), card.getPinHash())) {
            return ResponseEntity.ok(new AuthResponse(false, "Invalid PIN", null));
        }

        return ResponseEntity.ok(new AuthResponse(true, "Login successful", card.getBalance()));
    }
}



