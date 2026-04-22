package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class StandardSecurityHandler_getUserPassword_Test {

    private final StandardSecurityHandler securityHandler = new StandardSecurityHandler();

    @Test
    void testGetUserPassword_WithRevision5_ReturnsNotNull() throws IOException {
        // Arrange
        byte[] ownerPassword = "ownerPassword".getBytes();
        byte[] owner = "owner".getBytes();
        int encryptionRevision = 5; // Revision 5
        int keyLength = 128; // Example key length

        // Act
        byte[] result = securityHandler.getUserPassword(ownerPassword, owner, encryptionRevision, keyLength);

        // Assert
        assertNotNull(result, "Expected result should not be null for encryption revision 5");
    }

    @Test
    void testGetUserPassword_WithRevision6_ReturnsNotNull() throws IOException {
        // Arrange
        byte[] ownerPassword = "ownerPassword".getBytes();
        byte[] owner = "owner".getBytes();
        int encryptionRevision = 6; // Revision 6
        int keyLength = 128; // Example key length

        // Act
        byte[] result = securityHandler.getUserPassword(ownerPassword, owner, encryptionRevision, keyLength);

        // Assert
        assertNotNull(result, "Expected result should not be null for encryption revision 6");
    }

    @Test
    void testGetUserPassword_WithRevision234_ReturnsNotNull() throws IOException {
        // Arrange
        byte[] ownerPassword = "ownerPassword".getBytes();
        byte[] owner = "owner".getBytes();
        int encryptionRevision = 2; // Revision 2
        int keyLength = 40; // Use a valid key length for revision 2

        // Act
        byte[] result = securityHandler.getUserPassword(ownerPassword, owner, encryptionRevision, keyLength);

        // Assert
        assertNotNull(result, "Expected result should not be null for encryption revision 2");
    }
}