package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StandardSecurityHandler_computeEncryptedKey_Test {

    private final byte[] password = "password".getBytes(StandardCharsets.UTF_8);
    private final byte[] o = new byte[]{};
    private final byte[] u = new byte[]{};
    private final byte[] oe = new byte[]{};
    private final byte[] ue = new byte[]{};
    private final int permissions = 0;
    private final byte[] id = new byte[]{};
    private final int encRevision = 5;
    private final int keyLengthInBytes = 16;
    private final boolean encryptMetadata = true;
    private final boolean isOwnerPassword = true;

    @Test
    public void computeEncryptedKey_happyPath() throws IOException {
        StandardSecurityHandler instance = new StandardSecurityHandler();
        byte[] result = instance.computeEncryptedKey(password, o, u, oe, ue, permissions, id, encRevision, keyLengthInBytes, encryptMetadata, isOwnerPassword);
        Assertions.assertNotNull(result);
    }

    @Test
    public void computeEncryptedKey_invalidEncRevision() throws Exception {
        StandardSecurityHandler instance = new StandardSecurityHandler();
        Assertions.assertThrows(IOException.class, () -> {
            byte[] result = instance.computeEncryptedKey(password, o, u, oe, ue, permissions, id, 99, keyLengthInBytes, encryptMetadata, isOwnerPassword);
        });
    }

    @Test
    public void computeEncryptedKey_nullPassword() throws Exception {
        StandardSecurityHandler instance = new StandardSecurityHandler();
        Assertions.assertThrows(NullPointerException.class, () -> {
            byte[] result = instance.computeEncryptedKey((byte[]) null, o, u, oe, ue, permissions, id, encRevision, keyLengthInBytes, encryptMetadata, isOwnerPassword);
        });
    }
}