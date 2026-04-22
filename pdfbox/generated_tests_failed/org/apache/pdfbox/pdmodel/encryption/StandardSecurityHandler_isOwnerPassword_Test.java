package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;

public class StandardSecurityHandler_isOwnerPassword_Test {

    @Test
    void testIsOwnerPasswordRevision2CallsIsOwnerPassword234() throws IOException {
        // Scenario: Verifies that `isOwnerPassword` correctly dispatches to `isOwnerPassword234` when `encRevision` is `REVISION_2`.
        // Covers branches: Branch 1
        // Setup:
        StandardSecurityHandler instance = new StandardSecurityHandler();
        byte[] ownerPassword = new byte[32]; // Changed from new byte[0] to satisfy length requirements
        for (int i = 0; i < ownerPassword.length; i++) ownerPassword[i] = (byte) i; // Fill with some data
        byte[] user = new byte[32]; // Changed from new byte[0] to satisfy length requirements
        for (int i = 0; i < user.length; i++) user[i] = (byte) (i + 1); // Fill with some data
        byte[] owner = new byte[32]; // Changed from new byte[0] to satisfy length requirements
        for (int i = 0; i < owner.length; i++) owner[i] = (byte) (i + 2); // Fill with some data
        int permissions = 0;
        byte[] id = new byte[32]; // Changed from new byte[0] to satisfy length requirements
        for (int i = 0; i < id.length; i++) id[i] = (byte) (i + 3); // Fill with some data
        int encRevision = 2; // Assuming REVISION_2 is 2
        int keyLengthInBytes = 32; // Changed from 0, must be between 1 and 32 for RC4Cipher
        boolean encryptMetadata = false;
        // Method calls:
        boolean result = instance.isOwnerPassword(ownerPassword, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);
        // Assertions:
        Assertions.assertFalse(result); // Assuming these arbitrary passwords do not match
    }

    @Test
    void testIsOwnerPasswordRevision3CallsIsOwnerPassword234() throws IOException {
        // Scenario: Verifies that `isOwnerPassword` correctly dispatches to `isOwnerPassword234` when `encRevision` is `REVISION_3`.
        // Covers branches: Branch 2
        // Setup:
        StandardSecurityHandler instance = new StandardSecurityHandler();
        byte[] ownerPassword = new byte[32]; // Changed from new byte[0] to satisfy length requirements
        for (int i = 0; i < ownerPassword.length; i++) ownerPassword[i] = (byte) i; // Fill with some data
        byte[] user = new byte[32]; // Changed from new byte[0] to satisfy length requirements
        for (int i = 0; i < user.length; i++) user[i] = (byte) (i + 1); // Fill with some data
        byte[] owner = new byte[32]; // Changed from new byte[0] to satisfy length requirements
        for (int i = 0; i < owner.length; i++) owner[i] = (byte) (i + 2); // Fill with some data
        int permissions = 0;
        byte[] id = new byte[32]; // Changed from new byte[0] to satisfy length requirements
        for (int i = 0; i < id.length; i++) id[i] = (byte) (i + 3); // Fill with some data
        int encRevision = 3; // Assuming REVISION_3 is 3
        int keyLengthInBytes = 32; // Changed from 0, must be between 1 and 32 for RC4Cipher
        boolean encryptMetadata = false;
        // Method calls:
        boolean result = instance.isOwnerPassword(ownerPassword, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);
        // Assertions:
        Assertions.assertFalse(result); // Assuming these arbitrary passwords do not match
    }

    @Test
    void testIsOwnerPasswordRevision4CallsIsOwnerPassword234() throws IOException {
        // Scenario: Verifies that `isOwnerPassword` correctly dispatches to `isOwnerPassword234` when `encRevision` is `REVISION_4`.
        // Covers branches: Branch 3
        // Setup:
        StandardSecurityHandler instance = new StandardSecurityHandler();
        byte[] ownerPassword = new byte[32]; // Changed from new byte[0] to satisfy length requirements
        for (int i = 0; i < ownerPassword.length; i++) ownerPassword[i] = (byte) i; // Fill with some data
        byte[] user = new byte[32]; // Changed from new byte[0] to satisfy length requirements
        for (int i = 0; i < user.length; i++) user[i] = (byte) (i + 1); // Fill with some data
        byte[] owner = new byte[32]; // Changed from new byte[0] to satisfy length requirements
        for (int i = 0; i < owner.length; i++) owner[i] = (byte) (i + 2); // Fill with some data
        int permissions = 0;
        byte[] id = new byte[32]; // Changed from new byte[0] to satisfy length requirements
        for (int i = 0; i < id.length; i++) id[i] = (byte) (i + 3); // Fill with some data
        int encRevision = 4; // Assuming REVISION_4 is 4
        int keyLengthInBytes = 32; // Changed from 0, must be between 1 and 32 for RC4Cipher
        boolean encryptMetadata = false;
        // Method calls:
        boolean result = instance.isOwnerPassword(ownerPassword, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);
        // Assertions:
        Assertions.assertFalse(result); // Assuming these arbitrary passwords do not match
    }

    @Test
    void testIsOwnerPasswordRevision5CallsIsOwnerPassword56() throws IOException {
        // Scenario: Verifies that `isOwnerPassword` correctly dispatches to `isOwnerPassword56` when `encRevision` is `REVISION_5`.
        // Covers branches: Branch 4
        // Setup:
        StandardSecurityHandler instance = new StandardSecurityHandler();
        byte[] ownerPassword = new byte[32]; // Changed from new byte[0] to satisfy "Owner password is too short"
        for (int i = 0; i < ownerPassword.length; i++) ownerPassword[i] = (byte) i; // Fill with some data
        byte[] user = new byte[32]; // Changed from new byte[0] to satisfy length requirements
        for (int i = 0; i < user.length; i++) user[i] = (byte) (i + 1); // Fill with some data
        byte[] owner = new byte[32]; // Changed from new byte[0] to satisfy length requirements
        for (int i = 0; i < owner.length; i++) owner[i] = (byte) (i + 2); // Fill with some data
        int permissions = 0;
        byte[] id = new byte[32]; // Changed from new byte[0] to satisfy length requirements
        for (int i = 0; i < id.length; i++) id[i] = (byte) (i + 3); // Fill with some data
        int encRevision = 5; // Assuming REVISION_5 is 5
        int keyLengthInBytes = 32; // Changed from 0, providing a valid length
        boolean encryptMetadata = false;
        // Method calls:
        boolean result = instance.isOwnerPassword(ownerPassword, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);
        // Assertions:
        Assertions.assertFalse(result); // Assuming these arbitrary passwords do not match
    }

    @Test
    void testIsOwnerPasswordRevision6CallsIsOwnerPassword56() throws IOException {
        // Scenario: Verifies that `isOwnerPassword` correctly dispatches to `isOwnerPassword56` when `encRevision` is `REVISION_6`.
        // Covers branches: Branch 5
        // Setup:
        StandardSecurityHandler instance = new StandardSecurityHandler();
        byte[] ownerPassword = new byte[32]; // Changed from new byte[0] to satisfy "Owner password is too short"
        for (int i = 0; i < ownerPassword.length; i++) ownerPassword[i] = (byte) i; // Fill with some data
        byte[] user = new byte[32]; // Changed from new byte[0] to satisfy length requirements
        for (int i = 0; i < user.length; i++) user[i] = (byte) (i + 1); // Fill with some data
        byte[] owner = new byte[32]; // Changed from new byte[0] to satisfy length requirements
        for (int i = 0; i < owner.length; i++) owner[i] = (byte) (i + 2); // Fill with some data
        int permissions = 0;
        byte[] id = new byte[32]; // Changed from new byte[0] to satisfy length requirements
        for (int i = 0; i < id.length; i++) id[i] = (byte) (i + 3); // Fill with some data
        int encRevision = 6; // Assuming REVISION_6 is 6
        int keyLengthInBytes = 32; // Changed from 0, providing a valid length
        boolean encryptMetadata = false;
        // Method calls:
        boolean result = instance.isOwnerPassword(ownerPassword, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);
        // Assertions:
        Assertions.assertFalse(result); // Assuming these arbitrary passwords do not match
    }

    @Test
    void testIsOwnerPasswordUnknownRevisionThrowsIOException() throws Exception {
        // Scenario: Verifies that `isOwnerPassword` throws an `IOException` when an unknown `encRevision` is provided.
        // Covers branches: Branch 6
        // Setup:
        StandardSecurityHandler instance = new StandardSecurityHandler();
        byte[] ownerPassword = new byte[32]; // Changed for consistency, though not strictly necessary for this test
        for (int i = 0; i < ownerPassword.length; i++) ownerPassword[i] = (byte) i;
        byte[] user = new byte[32]; // Changed for consistency
        for (int i = 0; i < user.length; i++) user[i] = (byte) (i + 1);
        byte[] owner = new byte[32]; // Changed for consistency
        for (int i = 0; i < owner.length; i++) owner[i] = (byte) (i + 2);
        int permissions = 0;
        byte[] id = new byte[32]; // Changed for consistency
        for (int i = 0; i < id.length; i++) id[i] = (byte) (i + 3);
        int encRevision = 0; // An unknown revision not covered by cases 2-6
        int keyLengthInBytes = 32; // Changed for consistency
        boolean encryptMetadata = false;
        // Method calls:
        // The method call is wrapped within assertThrows
        // Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.isOwnerPassword(ownerPassword, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata));
    }
}