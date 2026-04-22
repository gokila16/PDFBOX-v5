package org.apache.pdfbox.filter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CCITTFaxDecoderStream_skip_Test {

    private CCITTFaxDecoderStream decoderStream;

    @BeforeEach
    void setUp() {
        // Create a dummy InputStream for testing
        InputStream inputStream = new ByteArrayInputStream(new byte[100]); // 100 bytes of dummy data
        // Initialize the decoder stream with valid parameters
        // Assuming the constructor requires a valid width and height, we can set them to 1
        decoderStream = new CCITTFaxDecoderStream(inputStream, 0, 100, 1L, false);
    }

    @Test
    void testSkip_WithValidInput_ShouldSkipCorrectly() throws IOException {
        long bytesToSkip = 30;

        long skippedBytes = decoderStream.skip(bytesToSkip);

        // Verify that the number of bytes skipped is correct
        assertEquals(30, skippedBytes);
    }

    @Test
    void testSkip_WhenAtEndOfStream_ShouldReturnNegativeOne() throws IOException {
        // Move to the end of the stream by skipping all available bytes
        decoderStream.skip(100); // Skip to the end

        long skippedBytes = decoderStream.skip(10);

        // Verify that no bytes can be skipped
        assertEquals(-1, skippedBytes);
    }

    @Test
    void testSkip_WhenSkippingMoreThanAvailable_ShouldSkipOnlyAvailableBytes() throws IOException {
        long bytesToSkip = 150; // Attempt to skip more than available

        long skippedBytes = decoderStream.skip(bytesToSkip);

        // Verify that only the available bytes are skipped
        assertEquals(100, skippedBytes);
    }
}