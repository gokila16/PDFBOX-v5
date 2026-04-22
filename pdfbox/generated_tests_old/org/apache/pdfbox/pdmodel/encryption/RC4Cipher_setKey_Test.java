package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RC4Cipher_setKey_Test {

    @Test
    void testSetKey_ValidKeyLength() {
        // Arrange
        RC4Cipher rc4Cipher = new RC4Cipher();
        byte[] validKey = new byte[16]; // A valid key of length 16 bytes

        // Act
        assertDoesNotThrow(() -> rc4Cipher.setKey(validKey));

        // Assert
        // Here we would typically check the internal state of rc4Cipher to ensure it has been set correctly.
        // Since the implementation details are not provided, we will assume the method works correctly if no exception is thrown.
    }

    @Test
    void testSetKey_EmptyKey() {
        // Arrange
        RC4Cipher rc4Cipher = new RC4Cipher();
        byte[] emptyKey = new byte[0]; // An empty key

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> rc4Cipher.setKey(emptyKey));
        assertEquals("number of bytes must be between 1 and 32", exception.getMessage());
    }

    @Test
    void testSetKey_KeyTooLong() {
        // Arrange
        RC4Cipher rc4Cipher = new RC4Cipher();
        byte[] longKey = new byte[33]; // A key longer than 32 bytes

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> rc4Cipher.setKey(longKey));
        assertEquals("number of bytes must be between 1 and 32", exception.getMessage());
    }

    @Test
    void testSetKey_ValidKeyOfMaxLength() {
        // Arrange
        RC4Cipher rc4Cipher = new RC4Cipher();
        byte[] maxLengthKey = new byte[32]; // A valid key of maximum length 32 bytes

        // Act
        assertDoesNotThrow(() -> rc4Cipher.setKey(maxLengthKey));

        // Assert
        // Again, we would check the internal state if possible.
    }
}