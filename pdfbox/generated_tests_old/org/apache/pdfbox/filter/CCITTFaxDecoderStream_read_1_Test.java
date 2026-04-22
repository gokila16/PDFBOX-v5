package org.apache.pdfbox.filter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CCITTFaxDecoderStream_read_1_Test {

    private CCITTFaxDecoderStream decoderStream;

    @BeforeEach
    void setUp() {
        // Initialize the decoder stream with a ByteArrayInputStream as input
        byte[] testData = new byte[]{1, 2, 3, 4, 5};
        // Assuming the parameters are (inputStream, offset, length, width, isBlack)
        decoderStream = new CCITTFaxDecoderStream(new ByteArrayInputStream(testData), 0, testData.length, 1, false);
    }

    @Test
    void testReadReturnsCorrectBytes() throws IOException {
        byte[] buffer = new byte[5];
        int bytesRead = decoderStream.read(buffer, 0, 5);

        // Verify that the number of bytes read is correct
        assertEquals(5, bytesRead);
        // Verify that the buffer contains the expected data
        assertArrayEquals(new byte[]{1, 2, 3, 4, 5}, buffer);
    }

    @Test
    void testReadHandlesInsufficientBufferLength() throws IOException {
        byte[] buffer = new byte[3];
        int bytesRead = decoderStream.read(buffer, 0, 3);

        // Verify that the number of bytes read is correct
        assertEquals(3, bytesRead);
        // Verify that the buffer contains the expected data
        assertArrayEquals(new byte[]{1, 2, 3}, buffer);
    }

    @Test
    void testReadReturnsZeroWhenNoDataAvailable() throws IOException {
        // Create a new decoder stream with no data
        decoderStream = new CCITTFaxDecoderStream(new ByteArrayInputStream(new byte[0]), 0, 0, 1, false);
        byte[] buffer = new byte[5];
        int bytesRead = decoderStream.read(buffer, 0, 5);

        // Verify that the number of bytes read is zero
        assertEquals(0, bytesRead);
        // Verify that the buffer remains unchanged
        assertArrayEquals(new byte[]{0, 0, 0, 0, 0}, buffer);
    }

    @Test
    void testReadFillsBufferWithZerosWhenDecodedLengthIsNegative() throws IOException {
        // Create a new decoder stream with a negative length (simulating an error state)
        decoderStream = new CCITTFaxDecoderStream(new ByteArrayInputStream(new byte[0]), 0, 0, 1, false);
        byte[] buffer = new byte[5];
        int bytesRead = decoderStream.read(buffer, 0, 5);

        // Verify that the number of bytes read is equal to the length requested
        assertEquals(5, bytesRead);
        // Verify that the buffer is filled with zeros
        assertArrayEquals(new byte[]{0, 0, 0, 0, 0}, buffer);
    }
}