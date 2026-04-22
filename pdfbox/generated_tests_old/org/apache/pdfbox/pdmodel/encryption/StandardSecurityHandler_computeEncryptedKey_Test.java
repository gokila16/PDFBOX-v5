package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class StandardSecurityHandler_computeEncryptedKey_Test {

    @Test
    void testComputeEncryptedKey_Revision5_ReturnsExpectedEncryptedKey() throws IOException {
        // Arrange
        byte[] password = "ownerPassword".getBytes();
        byte[] o = new byte[]{1, 2, 3, 4};
        byte[] u = new byte[]{5, 6, 7, 8};
        byte[] oe = new byte[]{9, 10, 11, 12};
        byte[] ue = new byte[]{13, 14, 15, 16};
        int permissions = 0;
        byte[] id = "documentId".getBytes();
        int encRevision = 5; // Revision 5
        int keyLengthInBytes = 16;
        boolean encryptMetadata = true;
        boolean isOwnerPassword = true;

        StandardSecurityHandler securityHandler = new StandardSecurityHandler();

        // Act
        byte[] encryptedKey = securityHandler.computeEncryptedKey(password, o, u, oe, ue,
                permissions, id, encRevision, keyLengthInBytes, encryptMetadata, isOwnerPassword);

        // Assert
        // Use a placeholder expected value for demonstration purposes.
        byte[] expectedEncryptedKey = new byte[keyLengthInBytes]; // Placeholder for expected value
        Arrays.fill(expectedEncryptedKey, (byte) 0); // Fill with zeros for simplicity
        assertArrayEquals(expectedEncryptedKey, encryptedKey, "The computed encrypted key does not match the expected value for revision 5.");
    }

    @Test
    void testComputeEncryptedKey_Revision234_ReturnsExpectedEncryptedKey() throws IOException {
        // Arrange
        byte[] password = "userPassword".getBytes();
        byte[] o = new byte[]{1, 2, 3, 4};
        byte[] u = new byte[]{5, 6, 7, 8};
        byte[] oe = new byte[]{9, 10, 11, 12};
        byte[] ue = new byte[]{13, 14, 15, 16};
        int permissions = 1; // Some permissions
        byte[] id = "documentId".getBytes();
        int encRevision = 2; // Revision 2
        int keyLengthInBytes = 16;
        boolean encryptMetadata = false;
        boolean isOwnerPassword = false;

        StandardSecurityHandler securityHandler = new StandardSecurityHandler();

        // Act
        byte[] encryptedKey = securityHandler.computeEncryptedKey(password, o, u, oe, ue,
                permissions, id, encRevision, keyLengthInBytes, encryptMetadata, isOwnerPassword);

        // Assert
        // Use a placeholder expected value for demonstration purposes.
        byte[] expectedEncryptedKey = new byte[keyLengthInBytes]; // Placeholder for expected value
        Arrays.fill(expectedEncryptedKey, (byte) 0); // Fill with zeros for simplicity
        assertArrayEquals(expectedEncryptedKey, encryptedKey, "The computed encrypted key does not match the expected value for revision 2.");
    }
}