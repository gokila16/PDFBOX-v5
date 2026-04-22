package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class StandardSecurityHandler_isOwnerPassword_Test {

    private final StandardSecurityHandler securityHandler = new StandardSecurityHandler();

    @Test
    public void testIsOwnerPasswordWithValidOwnerPasswordForRevision2() throws IOException {
        // Assuming the correct owner password for revision 2 is "ownerPassword"
        byte[] ownerPassword = "ownerPassword".getBytes();
        byte[] user = "userPassword".getBytes(); // Use a different user password
        byte[] owner = "ownerPassword".getBytes(); // Use the same password for owner
        int permissions = 0; // No permissions
        byte[] id = "documentId".getBytes();
        int encRevision = 2; // Revision 2
        int keyLengthInBytes = 16; // Example key length
        boolean encryptMetadata = true;

        // Call the method to test
        boolean result = securityHandler.isOwnerPassword(ownerPassword, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);

        // Assert that the result is true for valid owner password
        assertTrue(result, "Expected true for valid owner password with revision 2");
    }

    @Test
    public void testIsOwnerPasswordWithInvalidOwnerPasswordForRevision2() throws IOException {
        byte[] ownerPassword = "wrongPassword".getBytes();
        byte[] user = "userPassword".getBytes(); // Use a different user password
        byte[] owner = "ownerPassword".getBytes(); // Use the correct owner password
        int permissions = 0; // No permissions
        byte[] id = "documentId".getBytes();
        int encRevision = 2; // Revision 2
        int keyLengthInBytes = 16; // Example key length
        boolean encryptMetadata = true;

        // Call the method to test
        boolean result = securityHandler.isOwnerPassword(ownerPassword, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);

        // Assert that the result is false for invalid owner password
        assertFalse(result, "Expected false for invalid owner password with revision 2");
    }

    @Test
    public void testIsOwnerPasswordThrowsIOExceptionForUnknownRevision() {
        byte[] ownerPassword = "ownerPassword".getBytes();
        byte[] user = "userPassword".getBytes(); // Use a different user password
        byte[] owner = "ownerPassword".getBytes(); // Use the correct owner password
        int permissions = 0; // No permissions
        byte[] id = "documentId".getBytes();
        int encRevision = 99; // Unknown revision
        int keyLengthInBytes = 16; // Example key length
        boolean encryptMetadata = true;

        // Assert that an IOException is thrown for unknown encryption revision
        IOException exception = assertThrows(IOException.class, () -> {
            securityHandler.isOwnerPassword(ownerPassword, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);
        });

        // Assert that the exception message contains the expected text
        assertTrue(exception.getMessage().contains("Unknown Encryption Revision"), "Expected IOException for unknown encryption revision");
    }
}