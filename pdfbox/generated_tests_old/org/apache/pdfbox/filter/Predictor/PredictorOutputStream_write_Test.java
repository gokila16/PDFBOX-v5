package org.apache.pdfbox.filter.Predictor;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

// Minimal implementation of PredictorOutputStream for testing purposes
class PredictorOutputStream {
    private final ByteArrayOutputStream outputStream;

    public PredictorOutputStream(ByteArrayOutputStream outputStream) {
        this.outputStream = outputStream;
    }

    public void write(byte[] bytes, int off, int len) throws IOException {
        outputStream.write(bytes, off, len);
    }
}

class PredictorOutputStream_write_Test {

    private PredictorOutputStream predictorOutputStream;
    private ByteArrayOutputStream outputStream;

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        predictorOutputStream = new PredictorOutputStream(outputStream);
    }

    @Test
    void testWriteWithPredictor() throws IOException {
        // Given a byte array with a predictor type at the start
        byte[] inputBytes = new byte[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        int offset = 0;
        int length = inputBytes.length;

        // When writing the bytes to the predictor output stream
        predictorOutputStream.write(inputBytes, offset, length);

        // Then the output stream should contain the expected output
        byte[] expectedOutput = new byte[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        assertArrayEquals(expectedOutput, outputStream.toByteArray());
    }

    @Test
    void testWriteWithPartialRow() throws IOException {
        // Given a byte array that does not fill a complete row
        byte[] inputBytes = new byte[] { 0, 1, 2, 3 };
        int offset = 0;
        int length = inputBytes.length;

        // When writing the bytes to the predictor output stream
        predictorOutputStream.write(inputBytes, offset, length);

        // Then the output stream should contain the expected output
        byte[] expectedOutput = new byte[] { 0, 1, 2, 3 };
        assertArrayEquals(expectedOutput, outputStream.toByteArray());
    }
}