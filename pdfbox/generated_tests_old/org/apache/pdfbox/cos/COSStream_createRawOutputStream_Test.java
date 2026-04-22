package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.*;

class COSStream_createRawOutputStream_Test {

    private COSStream cosStream;

    @BeforeEach
    void setUp() {
        cosStream = new COSStream(); // Assuming COSStream has a default constructor
    }

    @Test
    void testCreateRawOutputStream_WhenCalled_ReturnsOutputStream() throws IOException {
        // Act
        OutputStream outputStream = cosStream.createRawOutputStream();

        // Assert
        assertNotNull(outputStream, "The output stream should not be null.");
        
        // Clean up
        outputStream.close();
    }

    @Test
    void testCreateRawOutputStream_WhenCalledTwice_ThrowsIllegalStateException() throws IOException {
        // Arrange
        cosStream.createRawOutputStream(); // First call

        // Act & Assert
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            cosStream.createRawOutputStream(); // Second call
        });
        assertEquals("Cannot have more than one open stream writer.", exception.getMessage());
    }

    @Test
    void testCreateRawOutputStream_WhenClosed_ThrowsIOException() throws IOException {
        // Arrange
        cosStream.close(); // Assuming there's a close method that sets the stream to closed state

        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> {
            cosStream.createRawOutputStream();
        });
        assertEquals("Stream is closed.", exception.getMessage()); // Assuming this is the expected message
    }
}