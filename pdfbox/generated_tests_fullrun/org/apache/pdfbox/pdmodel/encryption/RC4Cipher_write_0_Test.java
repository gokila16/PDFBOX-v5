package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class RC4Cipher_write_0_Test
{
    // Assuming RC4Cipher class exists with the specified constructor and method.
    // For the purpose of this test, a minimal RC4Cipher class is assumed to be available
    // in the same package or imported, with a constructor RC4Cipher()
    // and a method public void write(byte aByte, OutputStream output) throws IOException.
    // The internal logic of RC4Cipher (e.g., saltIndex, actual encryption) is not
    // directly tested here, only its interaction with the OutputStream.

    @Test
    void writeByteSuccessfully() throws IOException
    {
        // Setup:
        RC4Cipher instance = new RC4Cipher();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        byte aByte = (byte) 0;

        // Method calls:
        instance.write(aByte, outputStream);

        // Assertions:
        Assertions.assertEquals(1, outputStream.size());
    }

    @Test
    void writeMultipleBytesSuccessfully() throws IOException
    {
        // Setup:
        RC4Cipher instance = new RC4Cipher();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        byte aByte1 = (byte) 0;
        byte aByte2 = (byte) 1;
        byte aByte3 = (byte) -1;

        // Method calls:
        instance.write(aByte1, outputStream);
        instance.write(aByte2, outputStream);
        instance.write(aByte3, outputStream);

        // Assertions:
        Assertions.assertEquals(3, outputStream.size());
    }

    @Test
    void writeThrowsIOException() throws Exception
    {
        // Setup:
        RC4Cipher instance = new RC4Cipher();
        IOException expectedException = new IOException("Simulated write error");
        OutputStream throwingOutputStream = new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                throw expectedException;
            }
            // Override other write methods if necessary, but write(int b) is typically called for single byte.
        };
        byte aByte = (byte) 0;

        // Method calls:
        Assertions.assertThrows(IOException.class, () -> instance.write(aByte, throwingOutputStream));
        // The assertThrows itself verifies that the IOException was thrown.
    }
}