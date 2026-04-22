package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PDDocument_getVersion_Test {

    private PDDocument pdDocument;
    private PDDocument mockDocument;
    private PDDocumentCatalog mockDocumentCatalog;

    // Create a subclass of PDDocument to override the methods
    private class TestPDDocument extends PDDocument {
        @Override
        public PDDocument getDocument() {
            return mockDocument;
        }

        @Override
        public PDDocumentCatalog getDocumentCatalog() {
            return mockDocumentCatalog;
        }
    }

    @BeforeEach
    public void setUp() {
        // Create mocks for PDDocument and PDDocumentCatalog
        mockDocument = mock(PDDocument.class);
        mockDocumentCatalog = mock(PDDocumentCatalog.class);
        
        // Create an instance of the subclass
        pdDocument = new TestPDDocument();
    }

    @Test
    public void testGetVersion_withHeaderVersionLessThan1_4() {
        // Arrange
        when(mockDocument.getVersion()).thenReturn(1.3f);
        
        // Act
        float version = pdDocument.getVersion();
        
        // Assert
        assertEquals(1.3f, version, "The version should be 1.3f when header version is less than 1.4f.");
    }

    @Test
    public void testGetVersion_withHeaderVersionGreaterThanOrEqualTo1_4_andCatalogVersionValid() {
        // Arrange
        when(mockDocument.getVersion()).thenReturn(1.5f);
        when(mockDocumentCatalog.getVersion()).thenReturn("1.6");
        
        // Act
        float version = pdDocument.getVersion();
        
        // Assert
        assertEquals(1.6f, version, "The version should be 1.6f when header version is 1.5f and catalog version is 1.6.");
    }

    @Test
    public void testGetVersion_withHeaderVersionGreaterThanOrEqualTo1_4_andCatalogVersionInvalid() {
        // Arrange
        when(mockDocument.getVersion()).thenReturn(1.5f);
        when(mockDocumentCatalog.getVersion()).thenReturn("invalid_version");
        
        // Act
        float version = pdDocument.getVersion();
        
        // Assert
        assertEquals(1.5f, version, "The version should be 1.5f when header version is 1.5f and catalog version is invalid.");
    }

    @Test
    public void testGetVersion_withHeaderVersionGreaterThanOrEqualTo1_4_andCatalogVersionNull() {
        // Arrange
        when(mockDocument.getVersion()).thenReturn(1.5f);
        when(mockDocumentCatalog.getVersion()).thenReturn(null);
        
        // Act
        float version = pdDocument.getVersion();
        
        // Assert
        assertEquals(1.5f, version, "The version should be 1.5f when header version is 1.5f and catalog version is null.");
    }
}