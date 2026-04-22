package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Assertions.assertTrue;
import java.io.IOException;

public class StandardSecurityHandler_computeEncryptedKey_Test {

    @Test
    public void computeEncryptedKey_revision5_callsRev56() throws IOException {
        // Setup:
        StandardSecurityHandler instance = new StandardSecurityHandler();
        byte[] password = new byte[0];
        byte[] o = new byte[0];
        byte[] u = new byte[0];
        byte[] oe = new byte[0];
        byte[] ue = new byte[0];
        int permissions = 0;
        byte[] id = new byte[0];
        int encRevision = 5; // Simulating REVISION_5
        int keyLengthInBytes = 0;
        boolean encryptMetadata = false;
        boolean isOwnerPassword = false;

        // Method calls:
        byte[] result = instance.computeEncryptedKey(password, o, u, oe, ue, permissions, id, encRevision, keyLengthInBytes, encryptMetadata, isOwnerPassword);

        // Assertions:
        assertNotNull(result);
        assertTrue(result.length > 0);
    }

    @Test
    public void computeEncryptedKey_revision6_callsRev56() throws IOException {
        // Setup:
        StandardSecurityHandler instance = new StandardSecurityHandler();
        byte[] password = new byte[0];
        byte[] o = new byte[0];
        byte[] u = new byte[0];
        byte[] oe = new byte[0];
        byte[] ue = new byte[0];
        int permissions = 0;
        byte[] id = new byte[0];
        int encRevision = 6; // Simulating REVISION_6
        int keyLengthInBytes = 0;
        boolean encryptMetadata = false;
        boolean isOwnerPassword = false;

        // Method calls:
        byte[] result = instance.computeEncryptedKey(password, o, u, oe, ue, permissions, id, encRevision, keyLengthInBytes, encryptMetadata, isOwnerPassword);

        // Assertions:
        assertNotNull(result);
        assertTrue(result.length > 0);
    }

    @Test
    public void computeEncryptedKey_revisionOther_callsRev234() throws IOException {
        // Setup:
        StandardSecurityHandler instance = new StandardSecurityHandler();
        byte[] password = new byte[0];
        byte[] o = new byte[0];
        byte[] u = new byte[0];
        byte[] oe = new byte[0];
        byte[] ue = new byte[0];
        int permissions = 0;
        byte[] id = new byte[0];
        int encRevision = 2; // Simulating a revision other than 5 or 6 (e.g., REVISION_2)
        int keyLengthInBytes = 0;
        boolean encryptMetadata = false;
        boolean isOwnerPassword = false;

        // Method calls:
        byte[] result = instance.computeEncryptedKey(password, o, u, oe, ue, permissions, id, encRevision, keyLengthInBytes, encryptMetadata, isOwnerPassword);

        // Assertions:
        assertNotNull(result);
        assertTrue(result.length > 0);
    }
}