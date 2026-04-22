package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class RC4Cipher_write_2_Test { // Renamed class as per constraint 1

    @Test
    void write_readsAllDataAndWritesToOutput() throws IOException { // Removed URISyntaxException
        RC4Cipher instance = new RC4Cipher();
        // Create a ByteArrayInputStream with known data to avoid resource loading issues
        byte[] testData = new byte[100]; 
        for (int i = 0; i < testData.length; i++) {
            testData[i] = (byte) i; // Fill with some arbitrary data
        }
        InputStream data = new ByteArrayInputStream(testData);
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        long expectedInputLength = testData.length; // Get the expected length from the test data

        instance.write(data, output);

        Assertions.assertEquals(expectedInputLength, output.size(), "Output stream size should match input stream size for RC4 encryption");
        Assertions.assertTrue(output.size() > 0, "Output stream should not be empty");
        
        data.close();
        output.close();
    }

    @Test
    void write_emptyInputStream_writesNothing() throws IOException {
        RC4Cipher instance = new RC4Cipher();
        InputStream data = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        instance.write(data, output);

        Assertions.assertEquals(0, output.size(), "Output stream should be empty for an empty input stream");
        
        data.close();
        output.close();
    }

    @Test
    void write_inputStreamThrowsIOException_propagatesException() throws Exception {
        RC4Cipher instance = new RC4Cipher();
        InputStream data = new InputStream() {
            private boolean firstRead = true;
            @Override
            public int read() throws IOException {
                if (firstRead) {
                    firstRead = false;
                    return 1; // Read one byte successfully to enter loop
                }
                throw new IOException("Simulated read error");
            }
            @Override
            public int read(byte[] b, int off, int len) throws IOException {
                if (firstRead) {
                    firstRead = false;
                    if (len > 0) {
                        b[off] = 0x01; // Write one byte
                        return 1;
                    }
                    return 0;
                }
                throw new IOException("Simulated read error");
            }
        };
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        Assertions.assertThrows(IOException.class, () -> instance.write(data, output), "IOException from InputStream.read() should be propagated");
        
        // No need to close 'data' as it's a mock and the exception prevents normal flow.
        // output.close() is also not strictly necessary for ByteArrayOutputStream.
    }

    @Test
    void write_outputStreamThrowsIOException_propagatesException() throws IOException {
        RC4Cipher instance = new RC4Cipher();
        // Provide a non-empty input stream to ensure RC4Cipher.write tries to read from it
        InputStream data = new ByteArrayInputStream(new byte[]{1, 2, 3, 4, 5}); // Fixed: Use ByteArrayInputStream with data
        OutputStream output = new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                throw new IOException("Simulated write error");
            }
            @Override
            public void write(byte[] b, int off, int len) throws IOException {
                throw new IOException("Simulated write error");
            }
        };

        Assertions.assertThrows(IOException.class, () -> instance.write(data, output), "IOException from OutputStream.write() should be propagated");
        
        data.close();
        // No need to close 'output' as it's a mock and the exception prevents normal flow.
    }
}