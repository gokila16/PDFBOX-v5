package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.*;

class COSStream_createOutputStream_Test {

    private COSStream cosStream;

    @BeforeEach
    void setUp() {
        cosStream = new COSStream();
    }

    @Test
    void testCreateOutputStreamWithFilters() throws IOException {
        // Given
        COSBase filters = new COSArray(); // Assuming COSArray is a valid filter
        // When
        try (OutputStream outputStream = cosStream.createOutputStream(filters)) {
            // Then
            assertNotNull(outputStream, "OutputStream should not be null");
            assertTrue(outputStream instanceof OutputStream, "OutputStream should be an instance of OutputStream");
            
            // Write some data to the stream
            String testData = "Hello, PDF!";
            outputStream.write(testData.getBytes());
        }
        
        // Verify that the length is set correctly
        assertEquals("Hello, PDF!".length(), cosStream.getInt(COSName.LENGTH), "Length should match the number of bytes written");
    }

    @Test
    void testCreateOutputStreamWithoutFilters() throws IOException {
        // When
        try (OutputStream outputStream = cosStream.createOutputStream(null)) {
            // Then
            assertNotNull(outputStream, "OutputStream should not be null");
            assertTrue(outputStream instanceof OutputStream, "OutputStream should be an instance of OutputStream");
            
            // Write some data to the stream
            String testData = "Hello, PDF without filters!";
            outputStream.write(testData.getBytes());
        }
        
        // Verify that the length is set correctly
        assertEquals("Hello, PDF without filters!".length(), cosStream.getInt(COSName.LENGTH), "Length should match the number of bytes written");
    }

    @Test
    void testCreateOutputStreamThrowsExceptionWhenAlreadyWriting() throws IOException {
        // Given
        try (OutputStream outputStream = cosStream.createOutputStream(null)) {
            // Create the first stream
        }
        
        // When & Then
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            cosStream.createOutputStream(null); // Attempt to create a second stream
        });
        assertEquals("Cannot have more than one open stream writer.", exception.getMessage());
    }
}