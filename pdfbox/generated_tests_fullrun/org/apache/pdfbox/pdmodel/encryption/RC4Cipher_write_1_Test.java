package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class RC4Cipher_write_1_Test
{
    // Assuming RC4Cipher class exists with a constructor RC4Cipher(byte[] key)
    // and a method public void write(byte[] data, OutputStream output) throws IOException

    @Test
    void writeEmptyByteArray() throws IOException
    {
        // Setup:
        RC4Cipher instance = new RC4Cipher();
        byte[] data = new byte[0];
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        // Method calls:
        instance.write(data, output);

        // Assertions:
        Assertions.assertEquals(0, output.size());
    }

    @Test
    void writeSmallByteArray() throws IOException
    {
        // Setup:
        RC4Cipher instance = new RC4Cipher();
        byte[] data = new byte[] { 0x01, 0x02, 0x03, 0x04, 0x05 };
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        // Method calls:
        instance.write(data, output);

        // Assertions:
        Assertions.assertEquals(data.length, output.size());
    }

    @Test
    void writeLargeByteArray() throws IOException
    {
        // Setup:
        RC4Cipher instance = new RC4Cipher();
        byte[] data = new byte[1024];
        for (int i = 0; i < data.length; i++) { data[i] = (byte) (i % 256); }
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        // Method calls:
        instance.write(data, output);

        // Assertions:
        Assertions.assertEquals(data.length, output.size());
    }

    @Test
    void writeNullByteArrayThrowsNPE() throws Exception
    {
        // Setup:
        RC4Cipher instance = new RC4Cipher();
        byte[] data = null;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> instance.write(data, output));

        // Assertions:
        Assertions.assertEquals(0, output.size());
    }

    @Test
    void writeOutputStreamThrowsIOException() throws Exception
    {
        // Setup:
        RC4Cipher instance = new RC4Cipher();
        byte[] data = new byte[] { 0x01, 0x02, 0x03 };
        OutputStream throwingOutput = new OutputStream() {
            private int bytesWrittenCount = 0;
            @Override
            public void write(int b) throws IOException {
                bytesWrittenCount++;
                if (bytesWrittenCount > 1) {
                    throw new IOException("Simulated write error");
                }
            }
            @Override
            public void write(byte[] b) throws IOException {
                for (byte value : b) { write(value); }
            }
            @Override
            public void write(byte[] b, int off, int len) throws IOException {
                for (int i = 0; i < len; i++) { write(b[off + i]); }
            }
        };

        // Method calls:
        Assertions.assertThrows(IOException.class, () -> instance.write(data, throwingOutput));

        // Assertions:
        // The primary assertion is that the IOException is thrown. No further output assertions are meaningful.
    }
}