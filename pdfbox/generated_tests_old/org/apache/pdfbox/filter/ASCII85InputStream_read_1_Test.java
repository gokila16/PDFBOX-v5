package org.apache.pdfbox.filter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ASCII85InputStream_read_1_Test {

    private ASCII85InputStream ascii85InputStream;

    @BeforeEach
    void setUp() {
        // Initialize the ASCII85InputStream with some test data
        // The ASCII85 encoding for the bytes {65, 66, 67, 68, 69} (which are 'A', 'B', 'C', 'D', 'E')
        // would be different. For simplicity, let's use a valid ASCII85 encoded string.
        byte[] testData = "<~87cURD]j~>".getBytes(); // Example ASCII85 encoded data
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(testData);
        ascii85InputStream = new ASCII85InputStream(byteArrayInputStream);
    }

    @Test
    void testRead_FullBuffer() throws IOException {
        byte[] buffer = new byte[5];
        int bytesRead = ascii85InputStream.read(buffer, 0, 5);

        assertEquals(5, bytesRead, "Expected to read 5 bytes");
        assertArrayEquals(new byte[]{65, 66, 67, 68, 69}, buffer, "Buffer should match the input data");
    }

    @Test
    void testRead_PartialBuffer() throws IOException {
        byte[] buffer = new byte[3];
        int bytesRead = ascii85InputStream.read(buffer, 0, 3);

        assertEquals(3, bytesRead, "Expected to read 3 bytes");
        assertArrayEquals(new byte[]{65, 66, 67}, buffer, "Buffer should match the first 3 bytes of input data");
    }

    @Test
    void testRead_EmptyBuffer() throws IOException {
        byte[] buffer = new byte[0];
        int bytesRead = ascii85InputStream.read(buffer, 0, 0);

        assertEquals(0, bytesRead, "Expected to read 0 bytes for an empty buffer");
    }

    @Test
    void testRead_AfterEndOfStream() throws IOException {
        byte[] buffer = new byte[5];
        ascii85InputStream.read(buffer, 0, 5); // Read all available data
        int bytesRead = ascii85InputStream.read(buffer, 0, 5); // Attempt to read again

        assertEquals(-1, bytesRead, "Expected to return -1 when reading after end of stream");
    }
}