package org.apache.pdfbox.filter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ASCII85InputStream_read_0_Test {

    private ASCII85InputStream ascii85InputStream;

    @BeforeEach
    void setUp() {
        // Initialize the ASCII85InputStream with a sample input
        String input = "<~9jqo^BlbD-BleB~>"; // Example ASCII85 encoded string
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(input.getBytes());
        ascii85InputStream = new ASCII85InputStream(byteArrayInputStream);
    }

    @Test
    void testReadReturnsCorrectBytes() throws IOException {
        // Read the first byte
        int firstByte = ascii85InputStream.read();
        // Read the second byte
        int secondByte = ascii85InputStream.read();
        
        // Assert that the bytes read are as expected
        assertEquals(105, firstByte, "The first byte read should be 105.");
        assertEquals(106, secondByte, "The second byte read should be 106.");
    }

    @Test
    void testReadHandlesEndOfStream() throws IOException {
        // Read until the end of the stream
        while (ascii85InputStream.read() != -1) {
            // Continue reading
        }
        
        // After reading the entire stream, the next read should return -1
        int endOfStream = ascii85InputStream.read();
        assertEquals(-1, endOfStream, "Reading after the end of the stream should return -1.");
    }

    @Test
    void testReadThrowsIOExceptionOnInvalidData() {
        // Initialize with invalid ASCII85 data
        String invalidInput = "<~invalid~>";
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(invalidInput.getBytes());
        ascii85InputStream = new ASCII85InputStream(byteArrayInputStream);
        
        // Assert that an IOException is thrown when reading invalid data
        assertThrows(IOException.class, () -> {
            while (ascii85InputStream.read() != -1) {
                // Continue reading
            }
        }, "Reading from an ASCII85 stream with invalid data should throw IOException.");
    }
}