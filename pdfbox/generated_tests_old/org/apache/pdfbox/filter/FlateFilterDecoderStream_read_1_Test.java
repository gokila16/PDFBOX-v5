package org.apache.pdfbox.filter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FlateFilterDecoderStream_read_1_Test {

    private FlateFilterDecoderStream flateFilterDecoderStream;

    @BeforeEach
    void setUp() {
        // Initialize the FlateFilterDecoderStream with a ByteArrayInputStream
        byte[] testData = new byte[]{1, 2, 3, 4, 5};
        flateFilterDecoderStream = new FlateFilterDecoderStream(new ByteArrayInputStream(testData));
    }

    @Test
    void testReadReturnsCorrectNumberOfBytes() {
        byte[] buffer = new byte[10];
        int offset = 0;
        int length = 5;

        try {
            int bytesRead = flateFilterDecoderStream.read(buffer, offset, length);

            // Assert that the number of bytes read is correct
            assertEquals(5, bytesRead, "The number of bytes read should be 5.");
            // Assert that the data read is correct
            assertEquals(1, buffer[0], "The first byte should be 1.");
            assertEquals(2, buffer[1], "The second byte should be 2.");
            assertEquals(3, buffer[2], "The third byte should be 3.");
            assertEquals(4, buffer[3], "The fourth byte should be 4.");
            assertEquals(5, buffer[4], "The fifth byte should be 5.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    void testReadHandlesEOF() {
        // Read all data to simulate end of stream
        byte[] buffer = new byte[10];
        try {
            flateFilterDecoderStream.read(buffer, 0, 5); // Read all available data

            int bytesRead = flateFilterDecoderStream.read(buffer, 0, 5); // Attempt to read again

            // Assert that the read returns -1 indicating EOF
            assertEquals(-1, bytesRead, "Reading from EOF should return -1.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    void testReadWithInsufficientBuffer() {
        byte[] buffer = new byte[3]; // Smaller buffer than the data
        int offset = 0;
        int length = 5;

        try {
            int bytesRead = flateFilterDecoderStream.read(buffer, offset, length);

            // Assert that the number of bytes read is equal to the buffer size
            assertEquals(3, bytesRead, "The number of bytes read should be equal to the buffer size.");
            // Assert that the data read is correct
            assertEquals(1, buffer[0], "The first byte should be 1.");
            assertEquals(2, buffer[1], "The second byte should be 2.");
            assertEquals(3, buffer[2], "The third byte should be 3.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}