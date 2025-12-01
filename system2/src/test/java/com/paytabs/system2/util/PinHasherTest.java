package com.paytabs.system2.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PinHasherTest {

    @Test
    void testHashPin() {
        String pin = "1234";
        String hash = PinHasher.hashPin(pin);
        
        assertNotNull(hash);
        assertEquals(64, hash.length()); // SHA-256 produces 64 hex characters
        assertNotEquals(pin, hash);
    }

    @Test
    void testHashConsistency() {
        String pin = "1234";
        String hash1 = PinHasher.hashPin(pin);
        String hash2 = PinHasher.hashPin(pin);
        
        assertEquals(hash1, hash2);
    }

    @Test
    void testVerifyPin() {
        String pin = "1234";
        String hash = PinHasher.hashPin(pin);
        
        assertTrue(PinHasher.verifyPin(pin, hash));
        assertFalse(PinHasher.verifyPin("9999", hash));
    }

    @Test
    void testDifferentPinsProduceDifferentHashes() {
        String hash1 = PinHasher.hashPin("1234");
        String hash2 = PinHasher.hashPin("4321");
        
        assertNotEquals(hash1, hash2);
    }
}



