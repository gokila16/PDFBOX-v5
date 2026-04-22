package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class RC4Cipher_setKey_Test {

    @Test
    void setKeyThrowsIllegalArgumentExceptionForInvalidKeyLength() throws Exception {
        // Setup:
        RC4Cipher instance = new RC4Cipher();
        byte[] keyTooShort = new byte[0];
        byte[] keyTooLong = new byte[33];

        // Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setKey(keyTooShort));
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setKey(keyTooLong));
    }

    @Test
    void setKeySuccessfullySetsKeyForValidLength() throws Exception {
        // Setup:
        RC4Cipher instance = new RC4Cipher();
        byte[] keyMinLength = new byte[1];
        byte[] keyMaxLength = new byte[32];
        byte[] keyMidLength = new byte[16];

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.setKey(keyMinLength));
        Assertions.assertDoesNotThrow(() -> instance.setKey(keyMaxLength));
        Assertions.assertDoesNotThrow(() -> instance.setKey(keyMidLength));
    }
}