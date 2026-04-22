package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class StandardSecurityHandler_isUserPassword_0_Test {

    private final StandardSecurityHandler securityHandler = new StandardSecurityHandler();

    @Test
    void testIsUserPasswordWithValidUserPasswordForRevision2() throws IOException {
        // Given
        byte[] plaintextPassword = "userPassword".getBytes();
        byte[] userEntry = "userPassword".getBytes();
        byte[] ownerEntry = "ownerPassword".getBytes();
        int permissions = 0; // No permissions
        byte[] documentId = "documentId".getBytes();
        int encryptionRevision = 2; // Revision 2
        int keyLength = 16; // 128-bit key (16 bytes)
        boolean encryptMetadata = true;

        // When
        boolean result = securityHandler.isUserPassword(plaintextPassword, userEntry, ownerEntry, permissions, documentId, encryptionRevision, keyLength, encryptMetadata);

        // Then
        assertTrue(result, "The plaintext password should match the user password for revision 2.");
    }

    @Test
    void testIsUserPasswordWithInvalidUserPasswordForRevision2() throws IOException {
        // Given
        byte[] plaintextPassword = "wrongPassword".getBytes();
        byte[] userEntry = "userPassword".getBytes();
        byte[] ownerEntry = "ownerPassword".getBytes();
        int permissions = 0; // No permissions
        byte[] documentId = "documentId".getBytes();
        int encryptionRevision = 2; // Revision 2
        int keyLength = 16; // 128-bit key (16 bytes)
        boolean encryptMetadata = true;

        // When
        boolean result = securityHandler.isUserPassword(plaintextPassword, userEntry, ownerEntry, permissions, documentId, encryptionRevision, keyLength, encryptMetadata);

        // Then
        assertFalse(result, "The plaintext password should not match the user password for revision 2.");
    }

    @Test
    void testIsUserPasswordWithValidUserPasswordForRevision5() throws IOException {
        // Given
        byte[] plaintextPassword = "userPassword".getBytes();
        byte[] userEntry = "userPassword".getBytes();
        byte[] ownerEntry = "ownerPassword".getBytes();
        int permissions = 0; // No permissions
        byte[] documentId = "documentId".getBytes();
        int encryptionRevision = 5; // Revision 5
        int keyLength = 32; // 256-bit key (32 bytes)
        boolean encryptMetadata = true;

        // When
        boolean result = securityHandler.isUserPassword(plaintextPassword, userEntry, ownerEntry, permissions, documentId, encryptionRevision, keyLength, encryptMetadata);

        // Then
        assertTrue(result, "The plaintext password should match the user password for revision 5.");
    }

    @Test
    void testIsUserPasswordWithInvalidUserPasswordForRevision5() throws IOException {
        // Given
        byte[] plaintextPassword = "wrongPassword".getBytes();
        byte[] userEntry = "userPassword".getBytes();
        byte[] ownerEntry = "ownerPassword".getBytes();
        int permissions = 0; // No permissions
        byte[] documentId = "documentId".getBytes();
        int encryptionRevision = 5; // Revision 5
        int keyLength = 32; // 256-bit key (32 bytes)
        boolean encryptMetadata = true;

        // When
        boolean result = securityHandler.isUserPassword(plaintextPassword, userEntry, ownerEntry, permissions, documentId, encryptionRevision, keyLength, encryptMetadata);

        // Then
        assertFalse(result, "The plaintext password should not match the user password for revision 5.");
    }

    @Test
    void testIsUserPasswordWithUnknownEncryptionRevision() {
        // Given
        byte[] plaintextPassword = "userPassword".getBytes();
        byte[] userEntry = "userPassword".getBytes();
        byte[] ownerEntry = "ownerPassword".getBytes();
        int permissions = 0; // No permissions
        byte[] documentId = "documentId".getBytes();
        int encryptionRevision = 99; // Unknown revision
        int keyLength = 16; // 128-bit key (16 bytes)
        boolean encryptMetadata = true;

        // When & Then
        IOException exception = org.junit.jupiter.api.Assertions.assertThrows(IOException.class, () -> {
            securityHandler.isUserPassword(plaintextPassword, userEntry, ownerEntry, permissions, documentId, encryptionRevision, keyLength, encryptMetadata);
        });
        assertTrue(exception.getMessage().contains("Unknown Encryption Revision"), "Expected IOException for unknown encryption revision.");
    }
}