package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDDocument_getEncryption_Test {

    private PDDocument pdfDocument;

    @BeforeEach
    void setUp() {
        // Create a new PDDocument instance for testing
        pdfDocument = new PDDocument();
    }

    @Test
    void testGetEncryption_WhenDocumentIsNotEncrypted_ShouldReturnNull() {
        // Call the method under test
        Object encryption = pdfDocument.getEncryption(); // Use Object instead of PDEncryption
        
        // Verify that the encryption object is null
        assertNull(encryption, "Expected a null encryption object for a non-encrypted document.");
    }
}