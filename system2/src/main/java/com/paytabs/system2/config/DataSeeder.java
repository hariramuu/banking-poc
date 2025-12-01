package com.paytabs.system2.config;

import com.paytabs.system2.entity.Card;
import com.paytabs.system2.repository.CardRepository;
import com.paytabs.system2.util.PinHasher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private CardRepository cardRepository;

    @Override
    public void run(String... args) {
        // Seed Card 1: 4123456789012345, PIN: 1234, Balance: 5000
        if (cardRepository.findByCardNumber("4123456789012345").isEmpty()) {
            Card card1 = new Card();
            card1.setCardNumber("4123456789012345");
            card1.setPinHash(PinHasher.hashPin("1234"));
            card1.setBalance(5000.0);
            cardRepository.save(card1);
        }

        // Seed Card 2: 4234567890123456, PIN: 4321, Balance: 2000
        if (cardRepository.findByCardNumber("4234567890123456").isEmpty()) {
            Card card2 = new Card();
            card2.setCardNumber("4234567890123456");
            card2.setPinHash(PinHasher.hashPin("4321"));
            card2.setBalance(2000.0);
            cardRepository.save(card2);
        }
    }
}



