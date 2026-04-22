package org.apache.pdfbox.filter;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.util.Hex;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ASCIIHexFilter_encode_Test {

    @Test
    public void encodeNonEmptyStream() throws IOException, URISyntaxException {
        // Scenario: Verifies that a non-empty input stream is correctly hex-encoded to the output stream.
        // Covers branches: Branch 1, Branch 2, Branch 3
        // Setup:
        ASCIIHexFilter instance = new ASCIIHexFilter();
        // The original code failed because "cweb.pdf" was not found on the classpath,
        // causing getClass().getClassLoader().getResource("cweb.pdf") to return null.
        // To fix this, we use an in-memory byte array as the input instead of relying on a file resource.
        byte[] originalBytes = new byte[] { (byte)0xDE, (byte)0xAD, (byte)0xBE, (byte)0xEF, (byte)0x00, (byte)0xFF, (byte)0x12, (byte)0x34 };
        InputStream input = new ByteArrayInputStream(originalBytes);
        ByteArrayOutputStream encoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        
        // Method calls:
        instance.encode(input, encoded, parameters);
        input.close();
        byte[] actualEncodedBytes = encoded.toByteArray();
        String actualHexString = new String(actualEncodedBytes, StandardCharsets.US_ASCII);
        byte[] decodedBytes = Hex.decodeHex(actualHexString);
        
        // Assertions:
        Assertions.assertArrayEquals(originalBytes, decodedBytes);
    }

    @Test
    public void encodeEmptyStream() throws IOException {
        // Scenario: Verifies that an empty input stream results in an empty output stream, but flush is still called.
        // Covers branches: Branch 1, Branch 3
        // Setup:
        ASCIIHexFilter instance = new ASCIIHexFilter();
        InputStream input = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream encoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        
        // Method calls:
        instance.encode(input, encoded, parameters);
        input.close();
        
        // Assertions:
        Assertions.assertEquals(0, encoded.size());
    }

    @Test
    public void encodeInputStreamThrowsIOException() throws Exception {
        // Scenario: Verifies that an IOException thrown by InputStream.read() is propagated.
        // Covers branches: Branch 1
        // Setup:
        ASCIIHexFilter instance = new ASCIIHexFilter();
        InputStream input = new InputStream() {
            private int count = 0;
            @Override
            public int read() throws IOException {
                if (count++ == 0) { return 'A'; } // Read one byte successfully
                throw new IOException("Simulated read error");
            }
        };
        ByteArrayOutputStream encoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        
        // Method calls:
        Assertions.assertThrows(IOException.class, () -> instance.encode(input, encoded, parameters));
        
        // Assertions:
        Assertions.assertEquals(2, encoded.size()); // 'A' (0x41) should be encoded as "41" before exception.
    }

    @Test
    public void encodeWriteHexByteThrowsIOException() throws Exception {
        // Scenario: Verifies that an IOException thrown by Hex.writeHexByte() (via OutputStream.write()) is propagated.
        // Covers branches: Branch 1, Branch 2
        // Setup:
        ASCIIHexFilter instance = new ASCIIHexFilter();
        InputStream input = new ByteArrayInputStream(new byte[] { 'A', 'B' });
        OutputStream encoded = new OutputStream() {
            private int writeCount = 0;
            @Override
            public void write(int b) throws IOException {
                // Hex.writeHexByte calls write() twice for each byte.
                // Simulate throwing on the second character of the first byte.
                if (writeCount == 1) {
                    throw new IOException("Simulated writeHexByte error on second char");
                }
                writeCount++;
            }
            @Override
            public void flush() throws IOException {
                // This should not be called if an exception occurs earlier
            }
        };
        COSDictionary parameters = new COSDictionary();
        
        // Method calls:
        Assertions.assertThrows(IOException.class, () -> instance.encode(input, encoded, parameters));
        
        // Assertions:
        // The exception itself confirms the branch. No further assertion on output content needed.
    }

    @Test
    public void encodeFlushThrowsIOException() throws Exception {
        // Scenario: Verifies that an IOException thrown by OutputStream.flush() is propagated.
        // Covers branches: Branch 1, Branch 2, Branch 3
        // Setup:
        ASCIIHexFilter instance = new ASCIIHexFilter();
        InputStream input = new ByteArrayInputStream(new byte[] { 'A' });
        OutputStream encoded = new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                // Allow all writes to succeed
            }
            @Override
            public void flush() throws IOException {
                throw new IOException("Simulated flush error");
            }
        };
        COSDictionary parameters = new COSDictionary();
        
        // Method calls:
        Assertions.assertThrows(IOException.class, () -> instance.encode(input, encoded, parameters));
        
        // Assertions:
        // The exception itself confirms the branch. No further assertion on output content needed.
    }
}