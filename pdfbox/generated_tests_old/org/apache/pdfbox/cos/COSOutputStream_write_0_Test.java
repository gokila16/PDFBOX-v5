package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class COSOutputStream_write_0_Test {

    private COSOutputStream cosOutputStream;
    private ByteArrayOutputStream buffer;

    @BeforeEach
    void setUp() {
        buffer = new ByteArrayOutputStream();
        // Assuming you have a valid COSDictionary and a mock or stub for RandomAccessStreamCache
        COSDictionary dictionary = new COSDictionary();
        // Replace RandomAccessStreamCache with a valid alternative or mock if necessary
        // For this example, we will assume it is not needed for the test
        cosOutputStream = new COSOutputStream(Collections.emptyList(), dictionary, buffer, null);
    }

    @Test
    void testWriteWithValidInput() throws IOException {
        // Arrange
        byte[] inputData = {1, 2, 3, 4, 5};
        int offset = 0;
        int length = inputData.length;

        // Act
        cosOutputStream.write(inputData, offset, length);
        
        // Assert
        byte[] expectedOutput = {1, 2, 3, 4, 5};
        assertArrayEquals(expectedOutput, buffer.toByteArray(), "The output data should match the input data.");
    }

    @Test
    void testWriteWithPartialInput() throws IOException {
        // Arrange
        byte[] inputData = {10, 20, 30, 40, 50};
        int offset = 1; // Start from the second element
        int length = 3; // Write 3 elements

        // Act
        cosOutputStream.write(inputData, offset, length);
        
        // Assert
        byte[] expectedOutput = {20, 30, 40}; // Only the elements from offset 1 to 3
        assertArrayEquals(expectedOutput, buffer.toByteArray(), "The output data should match the partial input data.");
    }

    @Test
    void testWriteWithZeroLength() throws IOException {
        // Arrange
        byte[] inputData = {100, 200, 300};
        int offset = 0;
        int length = 0; // No data to write

        // Act
        cosOutputStream.write(inputData, offset, length);
        
        // Assert
        assertArrayEquals(new byte[0], buffer.toByteArray(), "The output data should be empty when length is zero.");
    }

    @Test
    void testWriteWithInvalidOffset() {
        // Arrange
        byte[] inputData = {1, 2, 3};
        int invalidOffset = 5; // Offset is beyond the array length
        int length = 1;

        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> {
            cosOutputStream.write(inputData, invalidOffset, length);
        });
        assertArrayEquals("Offset is out of bounds".getBytes(), exception.getMessage().getBytes());
    }
}