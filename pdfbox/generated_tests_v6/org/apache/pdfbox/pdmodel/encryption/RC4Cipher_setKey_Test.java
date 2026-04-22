package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.encryption.RC4Cipher; // Added import for RC4Cipher

class RC4Cipher_setKey_Test {

    @Test
    void validKeyTest() throws Exception {
        RC4Cipher instance = new RC4Cipher();
        Assertions.assertDoesNotThrow(() -> instance.setKey(new byte[]{1}));
    }

    @Test
    void validKeyMaxLengthTest() throws Exception {
        RC4Cipher instance = new RC4Cipher();
        Assertions.assertDoesNotThrow(() -> instance.setKey(new byte[32]));
    }

    @Test
    void invalidKeyLengthTest() throws Exception {
        RC4Cipher instance = new RC4Cipher();
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setKey(new byte[0]));
    }

    @Test
    void invalidKeyLengthTooLongTest() throws Exception {
        RC4Cipher instance = new RC4Cipher();
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setKey(new byte[33]));
    }
}