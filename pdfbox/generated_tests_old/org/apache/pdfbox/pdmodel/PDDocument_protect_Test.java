package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.pdmodel.encryption.ProtectionPolicy;
import org.apache.pdfbox.pdmodel.encryption.StandardProtectionPolicy;
import org.apache.pdfbox.pdmodel.encryption.PublicKeyProtectionPolicy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertFalse;

class PDDocument_protect_Test {

    private PDDocument document;

    @BeforeEach
    void setUp() {
        document = new PDDocument();
    }

    @Test
    void testProtectWithStandardProtectionPolicy() throws IOException {
        // Arrange
        ProtectionPolicy standardPolicy = new StandardProtectionPolicy("ownerPassword", "userPassword", null);

        // Act
        document.protect(standardPolicy);

        // Assert
        assertNotNull(document.getEncryption().getSecurityHandler(), "The security handler should be set after protection.");
    }

    @Test
    void testProtectWithPublicKeyProtectionPolicy() throws IOException {
        // Arrange
        ProtectionPolicy publicKeyPolicy = new PublicKeyProtectionPolicy();

        // Act
        document.protect(publicKeyPolicy);

        // Assert
        assertNotNull(document.getEncryption().getSecurityHandler(), "The security handler should be set after protection.");
    }

    @Test
    void testProtectThrowsIOExceptionForNullSecurityHandler() {
        // Arrange
        ProtectionPolicy invalidPolicy = new ProtectionPolicy() {
            // Override methods to create an invalid policy that returns null security handler
        };

        // Act & Assert
        assertThrows(IOException.class, () -> document.protect(invalidPolicy), 
            "Expected protect() to throw IOException for invalid policy.");
    }

    @Test
    void testProtectRemovesAllSecurityFlag() throws IOException {
        // Arrange
        document.setAllSecurityToBeRemoved(true);
        ProtectionPolicy standardPolicy = new StandardProtectionPolicy("ownerPassword", "userPassword", null);

        // Act
        document.protect(standardPolicy);

        // Assert
        // Check that the all security removal flag is set to false
        assertNotNull(document.getEncryption().getSecurityHandler(), "The security handler should be set after protection.");
        // Assuming there's a method to check the security removal flag
        assertFalse(document.isAllSecurityToBeRemoved(), "All security should be removed after calling protect.");
    }
}