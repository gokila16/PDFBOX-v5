package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StandardSecurityHandler_isUserPassword_0_Test {

    @Test
    public void isUserPasswordHappyPath() throws IOException {
        StandardSecurityHandler instance = new StandardSecurityHandler();
        byte[] password = "validPassword".getBytes();
        byte[] user = "user".getBytes();
        byte[] owner = "owner".getBytes();
        int permissions = 0;
        byte[] id = "id".getBytes();
        int encRevision = 2; // Assuming a valid revision
        int keyLengthInBytes = 128;
        boolean encryptMetadata = true;

        boolean result = instance.isUserPassword(password, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);
        Assertions.assertTrue(result);
    }

    @Test
    public void isUserPasswordUnknownEncryptionRevision() throws Exception {
        StandardSecurityHandler instance = new StandardSecurityHandler();
        byte[] password = "validPassword".getBytes();
        byte[] user = "user".getBytes();
        byte[] owner = "owner".getBytes();
        int permissions = 0;
        byte[] id = "id".getBytes();
        int encRevision = 99; // Unknown revision
        int keyLengthInBytes = 128;
        boolean encryptMetadata = true;

        Assertions.assertThrows(IOException.class, () -> {
            instance.isUserPassword(password, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);
        });
    }

    @Test
    public void isUserPasswordNullPassword() throws Exception {
        StandardSecurityHandler instance = new StandardSecurityHandler();
        byte[] user = "user".getBytes();
        byte[] owner = "owner".getBytes();
        int permissions = 0;
        byte[] id = "id".getBytes();
        int encRevision = 2; // Assuming a valid revision
        int keyLengthInBytes = 128;
        boolean encryptMetadata = true;

        Assertions.assertThrows(NullPointerException.class, () -> {
            instance.isUserPassword((byte[]) null, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);
        });
    }
}