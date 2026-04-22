package org.apache.pdfbox.filter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FlateFilterDecoderStream_read_0_Test {

    private FlateFilterDecoderStream flateFilterDecoderStream;

    @BeforeEach
    void setUp() {
        // Initialize the FlateFilterDecoderStream with some test data
        byte[] testData = {10, 20, 30, 40, 50}; // Sample byte data
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(testData);
        flateFilterDecoderStream = new FlateFilterDecoderStream(byteArrayInputStream);
    }

    @Test
    void testReadReturnsNextByte() throws IOException {
        // Read the first byte
        int firstByte = flateFilterDecoderStream.read();
        assertEquals(10, firstByte, "The first byte read should be 10");

        // Read the second byte
        int secondByte = flateFilterDecoderStream.read();
        assertEquals(20, secondByte, "The second byte read should be 20");

        // Read the third byte
        int thirdByte = flateFilterDecoderStream.read();
        assertEquals(30, thirdByte, "The third byte read should be 30");
    }

    @Test
    void testReadReturnsNegativeOneAtEndOfStream() throws IOException {
        // Read all bytes in the stream
        flateFilterDecoderStream.read(); // 10
        flateFilterDecoderStream.read(); // 20
        flateFilterDecoderStream.read(); // 30
        flateFilterDecoderStream.read(); // 40
        flateFilterDecoderStream.read(); // 50

        // Now the stream should be at the end
        int endOfStream = flateFilterDecoderStream.read();
        assertEquals(-1, endOfStream, "Reading past the end of the stream should return -1");
    }

    @Test
    void testReadThrowsIOExceptionWhenStreamIsClosed() throws IOException {
        // Close the stream
        flateFilterDecoderStream.close();

        // Attempt to read from a closed stream and expect an IOException
        assertThrows(IOException.class, () -> flateFilterDecoderStream.read(), "Reading from a closed stream should throw IOException");
    }
}