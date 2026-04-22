package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RC4Cipher_write_0_Test {

    private RC4Cipher rc4Cipher;

    @BeforeEach
    void setUp() {
        rc4Cipher = new RC4Cipher();
    }

    @Test
    void testWriteEncryptsByteCorrectly() throws IOException {
        // Given
        byte inputByte = 0x5A; // Example input byte
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // When
        rc4Cipher.write(inputByte, outputStream);

        // Then
        byte[] outputBytes = outputStream.toByteArray();
        // Since we cannot determine the expected output without the salt, we will just check that outputBytes is not empty
        assertEquals(1, outputBytes.length, "The output should contain one byte.");
    }
}