package org.apache.pdfbox.filter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals; // Importing assertEquals from JUnit 5

class CCITTFaxEncoderStream_write_Test {

    private CCITTFaxEncoderStream encoderStream;
    private static final int BUFFER_LENGTH = 10;
    private ByteArrayOutputStream outputStream;

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        // Assuming the constructor takes an OutputStream and three integers
        encoderStream = new CCITTFaxEncoderStream(outputStream, BUFFER_LENGTH, 0, 0);
    }

    @Test
    void testWrite_FillsBufferAndEncodesRow() throws IOException {
        // Fill the buffer to its capacity
        for (int i = 0; i < BUFFER_LENGTH; i++) {
            encoderStream.write(i);
        }

        // Since we cannot verify encodeRow directly, we can check the output stream
        // Here we can just check if the output stream has the expected number of bytes
        assertEquals(BUFFER_LENGTH, outputStream.size());
    }

    @Test
    void testWrite_PartialBuffer() throws IOException {
        // Write only a few bytes
        encoderStream.write(1);
        encoderStream.write(2);
        encoderStream.write(3);

        // Verify that the output stream has the expected number of bytes
        assertEquals(3, outputStream.size());
    }

    @Test
    void testWrite_HandlesMultipleFullBuffers() throws IOException {
        // Write enough bytes to fill the buffer multiple times
        for (int i = 0; i < BUFFER_LENGTH * 2; i++) {
            encoderStream.write(i);
        }

        // Check the output stream size
        assertEquals(BUFFER_LENGTH * 2, outputStream.size());
    }
}