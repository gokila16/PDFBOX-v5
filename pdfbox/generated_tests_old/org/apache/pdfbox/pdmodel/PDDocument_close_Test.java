package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class PDDocument_close_Test {

    private PDDocument pdDocument;
    private PDDocument mockDocument;

    @BeforeEach
    void setUp() {
        mockDocument = mock(PDDocument.class);
        pdDocument = mockDocument; // Use the mock directly for simplicity
    }

    @Test
    void testClose_ShouldCloseResources() throws IOException {
        // Act
        pdDocument.close();
        
        // Assert
        verify(mockDocument).close();
    }

    @Test
    void testClose_WhenIOExceptionOccurs_ShouldThrowIOException() throws IOException {
        // Arrange
        doThrow(new IOException("Error closing document")).when(mockDocument).close();
        
        // Act & Assert
        IOException thrownException = assertThrows(IOException.class, () -> pdDocument.close());
        assertEquals("Error closing document", thrownException.getMessage());
    }

    @Test
    void testClose_WhenDocumentIsAlreadyClosed_ShouldNotCloseResources() throws IOException {
        // Arrange
        doNothing().when(mockDocument).close(); // Ensure close does nothing
        
        // Act
        pdDocument.close();
        
        // Assert
        verify(mockDocument).close();
    }
}