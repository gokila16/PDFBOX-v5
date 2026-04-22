package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;

class COSStream_createRawInputStream_Test {

    private COSStream cosStream;

    @BeforeEach
    void setUp() {
        cosStream = new COSStream();
    }

    @Test
    void testCreateRawInputStream_WhenNoDataWritten_ShouldThrowIOException() {
        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> {
            cosStream.createRawInputStream();
        });
        assertEquals("Create InputStream called without data being written before to stream.", exception.getMessage());
    }

    @Test
    void testCreateRawInputStream_WithData_ShouldReturnInputStream() throws IOException {
        // Arrange
        // Write some data to the COSStream
        byte[] data = new byte[]{1, 2, 3}; // Example data
        cosStream.write(data); // Assuming there's a method to write data to the stream

        // Act
        InputStream inputStream = cosStream.createRawInputStream();

        // Assert
        assertNotNull(inputStream, "InputStream should not be null");
        assertEquals(data.length, inputStream.available(), "InputStream should have the same number of bytes available as written");
    }
}