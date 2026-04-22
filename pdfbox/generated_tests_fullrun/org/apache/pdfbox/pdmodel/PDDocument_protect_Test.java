package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.PDEncryption;
import org.apache.pdfbox.pdmodel.encryption.ProtectionPolicy;
import org.apache.pdfbox.pdmodel.encryption.SecurityHandler;
import org.apache.pdfbox.pdmodel.encryption.SecurityHandlerFactory;

public class PDDocument_protect_Test {

    @Test
    void protectWithAnonymousPolicyAndExpectIOException() throws IOException {
        // Scenario: Verifies that an IOException is thrown when `SecurityHandlerFactory.INSTANCE.newSecurityHandlerForPolicy`
        // returns null for a custom anonymous policy, as StandardProtectionPolicy and AccessPermission are not allowed by constraints.
        // Covers branches: Branch 1 (false), Branch 2 (true), Branch 3 (true)
        // Setup:
        PDDocument document = new PDDocument();
        ProtectionPolicy policy = new ProtectionPolicy() {
            @Override
            public void setEncryptionKeyLength(int l) {
                // Anonymous implementation designed to not be recognized by SecurityHandlerFactory
                // thus leading to newSecurityHandlerForPolicy returning null.
            }
        };
        // Method calls:
        IOException thrown = Assertions.assertThrows(IOException.class, () -> document.protect(policy));
        // Assertions:
        Assertions.assertEquals("No security handler for policy " + policy, thrown.getMessage());
        PDEncryption encryption = document.getEncryption();
        Assertions.assertNotNull(encryption); // Encryption object should have been initialized
        // The PDEncryption.getSecurityHandler() method throws an IOException if no handler is set
        Assertions.assertThrows(IOException.class, () -> encryption.getSecurityHandler());
    }

    @Test
    void protectWhenAllSecurityToBeRemovedIsTrueAndExpectIOException() throws IOException {
        // Scenario: Verifies that `setAllSecurityToBeRemoved(false)` is called and an IOException is thrown
        // when a custom anonymous policy is used, as StandardProtectionPolicy and AccessPermission are not allowed by constraints.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 3 (true)
        // Setup:
        PDDocument document = new PDDocument();
        document.setAllSecurityToBeRemoved(true);
        ProtectionPolicy policy = new ProtectionPolicy() {
            @Override
            public void setEncryptionKeyLength(int l) {
                // Anonymous implementation designed to not be recognized by SecurityHandlerFactory
            }
        };
        // Method calls:
        IOException thrown = Assertions.assertThrows(IOException.class, () -> document.protect(policy));
        // Assertions:
        Assertions.assertEquals("No security handler for policy " + policy, thrown.getMessage());
        Assertions.assertFalse(document.isAllSecurityToBeRemoved()); // This should still be set to false
        PDEncryption encryption = document.getEncryption();
        Assertions.assertNotNull(encryption);
        Assertions.assertThrows(IOException.class, () -> encryption.getSecurityHandler());
    }

    @Test
    void protectWhenAlreadyEncryptedAndExpectIOException() throws IOException {
        // Scenario: Verifies that an IOException is thrown on subsequent calls to protect with an anonymous policy,
        // and that a new PDEncryption object is created each time because isEncrypted() remains false.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (true)
        // Setup:
        PDDocument document = new PDDocument();
        ProtectionPolicy policy1 = new ProtectionPolicy() {
            @Override
            public void setEncryptionKeyLength(int l) { /* no-op */ }
        };
        // First call to protect, expects IOException
        Assertions.assertThrows(IOException.class, () -> document.protect(policy1));
        PDEncryption initialEncryption = document.getEncryption();

        ProtectionPolicy policy2 = new ProtectionPolicy() {
            @Override
            public void setEncryptionKeyLength(int l) { /* no-op */ }
        };
        // Second call to protect, also expects IOException
        Assertions.assertThrows(IOException.class, () -> document.protect(policy2));
        // Assertions:
        PDEncryption currentEncryption = document.getEncryption();
        // The 'protect' method creates a new PDEncryption object on each call because 'isEncrypted()'
        // (which checks the COS document's encryption dictionary) will always return false for a newly created document
        // that has only had 'protect()' called on it without saving or explicit dictionary setting.
        // Thus, initialEncryption and currentEncryption will be different objects.
        Assertions.assertNotSame(initialEncryption, currentEncryption);
        Assertions.assertThrows(IOException.class, () -> currentEncryption.getSecurityHandler());
    }

    @Test
    void protectWithNullSecurityHandlerAndUnencryptedDocument() throws Exception {
        // Scenario: Verifies that an IOException is thrown when `SecurityHandlerFactory.INSTANCE.newSecurityHandlerForPolicy` returns null for the given policy.
        // Covers branches: Branch 1 (false), Branch 2 (true), Branch 3 (true)
        // Setup:
        PDDocument document = new PDDocument();
        ProtectionPolicy policy = new ProtectionPolicy() {
            @Override
            public void setEncryptionKeyLength(int l) {
                // Anonymous implementation to trigger null security handler
                // This anonymous class is designed to not be recognized by SecurityHandlerFactory
                // thus leading to newSecurityHandlerForPolicy returning null.
            }
        };
        // Method calls:
        IOException thrown = Assertions.assertThrows(IOException.class, () -> document.protect(policy));
        // Assertions:
        Assertions.assertEquals("No security handler for policy " + policy, thrown.getMessage());
        PDEncryption encryption = document.getEncryption();
        Assertions.assertNotNull(encryption); // Encryption object should have been initialized
        // The PDEncryption.getSecurityHandler() method throws an IOException if no handler is set
        Assertions.assertThrows(IOException.class, () -> encryption.getSecurityHandler());
    }
}