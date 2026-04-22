package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StandardSecurityHandler_isOwnerPassword_Test {

    private final byte[] ownerPassword = "ownerPassword".getBytes(StandardCharsets.UTF_8);
    private final byte[] user = "user".getBytes(StandardCharsets.UTF_8);
    private final byte[] owner = "owner".getBytes(StandardCharsets.UTF_8);
    private final int permissions = 0;
    private final byte[] id = new byte[16];
    private final int encRevision = 4;
    private final int keyLengthInBytes = 16;
    private final boolean encryptMetadata = true;

    @Test
    public void isOwnerPasswordHappyPath() throws IOException {
        StandardSecurityHandler instance = new StandardSecurityHandler();
        boolean result = instance.isOwnerPassword(ownerPassword, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);
        Assertions.assertTrue(result);
    }

    @Test
    public void isOwnerPasswordUnknownEncryptionRevision() throws Exception {
        StandardSecurityHandler instance = new StandardSecurityHandler();
        Assertions.assertThrows(IOException.class, () -> instance.isOwnerPassword(ownerPassword, user, owner, permissions, id, 999, keyLengthInBytes, encryptMetadata));
    }

    @Test
    public void isOwnerPasswordNullOwnerPassword() throws Exception {
        StandardSecurityHandler instance = new StandardSecurityHandler();
        Assertions.assertThrows(NullPointerException.class, () -> instance.isOwnerPassword((byte[]) null, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata));
    }
}