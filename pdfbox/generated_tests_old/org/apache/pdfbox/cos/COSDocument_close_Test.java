package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class COSDocument_close_Test {

    private COSDocument cosDocument;
    private Map<Integer, COSObject> mockObjectPool;
    private COSStream mockStream;

    @BeforeEach
    void setUp() {
        mockObjectPool = new HashMap<>();
        mockStream = mock(COSStream.class);
        // Assuming the constructor requires a StreamCacheCreateFunction, we can pass a mock or a simple implementation
        cosDocument = new COSDocument(mockObjectPool, (key) -> mockStream); // Mocking the StreamCacheCreateFunction
    }

    @Test
    void testCloseSuccessfully() throws IOException {
        // Arrange
        COSObject mockCOSObject = mock(COSObject.class);
        when(mockCOSObject.isObjectNull()).thenReturn(false);
        when(mockCOSObject.getObject()).thenReturn(mockStream);
        mockObjectPool.put(1, mockCOSObject);

        // Act
        cosDocument.close();

        // Assert
        verify(mockStream, times(1)).close();
    }

    @Test
    void testCloseHandlesIOException() throws IOException {
        // Arrange
        IOException mockIOException = new IOException("Stream close error");
        COSObject mockCOSObject = mock(COSObject.class);
        when(mockCOSObject.isObjectNull()).thenReturn(false);
        when(mockCOSObject.getObject()).thenReturn(mockStream);
        doThrow(mockIOException).when(mockStream).close(); // Use doThrow for void methods
        mockObjectPool.put(1, mockCOSObject);

        // Act & Assert
        IOException thrownException = assertThrows(IOException.class, () -> {
            cosDocument.close();
        });

        // Verify that the exception message is as expected
        assertEquals("Stream close error", thrownException.getMessage());
        verify(mockStream, times(1)).close();
    }

    @Test
    void testCloseDoesNotCloseAlreadyClosedDocument() throws IOException {
        // Arrange
        cosDocument.close(); // Close once

        // Act
        cosDocument.close(); // Close again

        // Assert
        // No exception should be thrown, and close should not be called again
        verify(mockStream, never()).close();
    }
}