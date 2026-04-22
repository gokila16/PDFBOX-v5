package org.apache.pdfbox.pdfwriter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class COSStandardOutputStream_write_0_Test {

    private ByteArrayOutputStream outputStream;
    private COSStandardOutputStream cosStandardOutputStream;

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        cosStandardOutputStream = new COSStandardOutputStream(outputStream);
    }

    @Test
    void testWrite_ShouldWriteBytesToOutputStream() throws IOException {
        // Arrange
        byte[] inputBytes = {65, 66, 67, 68, 69}; // ASCII for 'A', 'B', 'C', 'D', 'E'
        int offset = 1; // Start writing from the second byte ('B')
        int length = 3; // Write 3 bytes ('B', 'C', 'D')

        // Act
        cosStandardOutputStream.write(inputBytes, offset, length);

        // Assert
        byte[] expectedOutput = {66, 67, 68}; // Expected output should be 'B', 'C', 'D'
        byte[] actualOutput = outputStream.toByteArray();
        assertArrayEquals(expectedOutput, actualOutput, "The output stream should contain the correct bytes.");
    }
}