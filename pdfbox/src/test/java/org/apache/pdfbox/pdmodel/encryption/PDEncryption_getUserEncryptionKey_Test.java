package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDEncryption_getUserEncryptionKey_Test {

    @Test
    void returnsNullWhenNoUserEncryptionKey() throws IOException {
        // Adhering to "Receiver construction" rule: PDEncryption instance = new PDEncryption();
        // Assuming new PDEncryption() initializes an internal dictionary that does not contain COSName.UE by default.
        PDEncryption instance = new PDEncryption();
        byte[] result = instance.getUserEncryptionKey();
        Assertions.assertNull(result);
    }
}