package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProtectionPolicy_setEncryptionKeyLength_Test {

    @Test
    void testSetEncryptionKeyLength_ValidKeyLengths() {
        // Create a real instance of ProtectionPolicy
        ProtectionPolicy protectionPolicy = new ProtectionPolicy();
        
        // Test setting the key length to 40
        protectionPolicy.setEncryptionKeyLength(40);
        assertEquals(40, protectionPolicy.getEncryptionKeyLength(), "Expected encryption key length to be 40 bits.");

        // Test setting the key length to 128
        protectionPolicy.setEncryptionKeyLength(128);
        assertEquals(128, protectionPolicy.getEncryptionKeyLength(), "Expected encryption key length to be 128 bits.");

        // Test setting the key length to 256
        protectionPolicy.setEncryptionKeyLength(256);
        assertEquals(256, protectionPolicy.getEncryptionKeyLength(), "Expected encryption key length to be 256 bits.");
    }

    @Test
    void testSetEncryptionKeyLength_InvalidKeyLength_ThrowsException() {
        // Create a real instance of ProtectionPolicy
        ProtectionPolicy protectionPolicy = new ProtectionPolicy();

        // Test setting an invalid key length
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            protectionPolicy.setEncryptionKeyLength(64);
        });
        assertEquals("Invalid key length '64' value must be 40, 128 or 256!", exception.getMessage());

        // Test setting another invalid key length
        exception = assertThrows(IllegalArgumentException.class, () -> {
            protectionPolicy.setEncryptionKeyLength(0);
        });
        assertEquals("Invalid key length '0' value must be 40, 128 or 256!", exception.getMessage());
    }
}