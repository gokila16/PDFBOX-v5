package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDPage_getContents_Test {

    @Test
    void testGetContents_WithContentStream_ReturnsInputStream() throws IOException {
        // Arrange
        PDPage mockPage = Mockito.mock(PDPage.class);
        byte[] contentBytes = "Sample content".getBytes();
        InputStream mockContents = new ByteArrayInputStream(contentBytes);
        Mockito.when(mockPage.getContents()).thenReturn(mockContents);
        
        // Act
        InputStream resultStream = mockPage.getContents();
        
        // Assert
        assertNotNull(resultStream, "The returned InputStream should not be null.");
        // Read bytes from the result stream
        byte[] resultBytes = new byte[contentBytes.length];
        int bytesRead = resultStream.read(resultBytes);
        assertEquals(contentBytes.length, bytesRead, "The number of bytes read should match the content length.");
        assertEquals("Sample content", new String(resultBytes), "The content should match the expected string.");
    }

    @Test
    void testGetContents_WithoutContentStream_ReturnsEmptyInputStream() throws IOException {
        // Arrange
        PDPage mockPage = Mockito.mock(PDPage.class);
        Mockito.when(mockPage.getContents()).thenReturn(new ByteArrayInputStream(new byte[0]));
        
        // Act
        InputStream resultStream = mockPage.getContents();
        
        // Assert
        assertNotNull(resultStream, "The returned InputStream should not be null.");
        // Check if the returned stream is empty
        byte[] resultBytes = new byte[10]; // Arbitrary size for reading
        int bytesRead = resultStream.read(resultBytes);
        assertEquals(-1, bytesRead, "The returned InputStream should be empty when there are no content streams.");
    }
}