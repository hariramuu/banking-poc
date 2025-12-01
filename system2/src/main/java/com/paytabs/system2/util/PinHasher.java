package com.paytabs.system2.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class PinHasher {
    private static final String ALGORITHM = "SHA-256";

    /**
     * Hash a PIN using SHA-256
     * @param pin Plain text PIN
     * @return SHA-256 hash as hexadecimal string
     */
    public static String hashPin(String pin) {
        try {
            MessageDigest digest = MessageDigest.getInstance(ALGORITHM);
            byte[] hash = digest.digest(pin.getBytes(StandardCharsets.UTF_8));
            return bytesToHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 algorithm not available", e);
        }
    }

    /**
     * Verify if a plain PIN matches a stored hash
     * @param plainPin Plain text PIN
     * @param storedHash Stored hash
     * @return true if PIN matches hash
     */
    public static boolean verifyPin(String plainPin, String storedHash) {
        String computedHash = hashPin(plainPin);
        return computedHash.equals(storedHash);
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder result = new StringBuilder();
        for (byte b : bytes) {
            result.append(String.format("%02x", b));
        }
        return result.toString();
    }
}



