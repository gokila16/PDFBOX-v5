package org.apache.pdfbox.pdmodel.encryption;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PDEncryption_getPerms_Test {

    private PDEncryption pdEncryption;

    @BeforeEach
    void setUp() {
        // Initialize the PDEncryption object
        pdEncryption = new PDEncryption();
    }

    @Test
    void testGetPerms_WithPermsEntry_ReturnsCorrectBytes() throws IOException {
        // Arrange
        byte[] expectedPerms = new byte[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16};
        // Assuming there is a way to set permissions directly in PDEncryption
        pdEncryption.setPerms(expectedPerms); // Hypothetical method to set permissions

        // Act
        byte[] actualPerms = pdEncryption.getPerms();

        // Assert
        assertArrayEquals(expectedPerms, actualPerms, "The returned perms byte array should match the expected value.");
    }

    @Test
    void testGetPerms_WithoutPermsEntry_ReturnsNull() throws IOException {
        // Arrange
        // No perms entry is set in the dictionary

        // Act
        byte[] actualPerms = pdEncryption.getPerms();

        // Assert
        assertNull(actualPerms, "The returned perms byte array should be null when no perms entry is present.");
    }
}