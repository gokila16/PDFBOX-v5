package org.apache.pdfbox.pdmodel.encryption;

import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

class PDEncryption_getOwnerEncryptionKey_Test {

    private PDEncryption pdEncryption;

    @BeforeEach
    void setUp() {
        // Initialize PDEncryption with a mock or real object as needed
        pdEncryption = new PDEncryption();
    }

    @Test
    void testGetOwnerEncryptionKey_WhenKeyIsAbsent_ShouldReturnNull() throws IOException {
        // Act
        byte[] actualKey = pdEncryption.getOwnerEncryptionKey();

        // Assert
        assertNull(actualKey, "The returned owner encryption key should be null when it is absent.");
    }
}