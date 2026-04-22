package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class PDEncryption_setRecipients_Test {

    private PDEncryption pdEncryption;

    @BeforeEach
    void setUp() {
        pdEncryption = new PDEncryption();
    }

    @Test
    void testSetRecipients_withValidRecipients_shouldNotThrowException() {
        // Arrange
        byte[][] recipients = {
            "recipient1@example.com".getBytes(),
            "recipient2@example.com".getBytes()
        };

        // Act & Assert
        assertDoesNotThrow(() -> pdEncryption.setRecipients(recipients), "Setting valid recipients should not throw an exception.");
    }

    @Test
    void testSetRecipients_withEmptyRecipients_shouldNotThrowException() {
        // Arrange
        byte[][] recipients = new byte[0][];

        // Act & Assert
        assertDoesNotThrow(() -> pdEncryption.setRecipients(recipients), "Setting empty recipients should not throw an exception.");
    }

    @Test
    void testSetRecipients_withNull_shouldThrowIOException() {
        // Arrange
        byte[][] recipients = null;

        // Act & Assert
        assertThrows(IOException.class, () -> pdEncryption.setRecipients(recipients), "Setting null recipients should throw IOException.");
    }
}