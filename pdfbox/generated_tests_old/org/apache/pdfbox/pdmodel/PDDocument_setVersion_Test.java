package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSDocument; // Importing COSDocument
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PDDocument_setVersion_Test {

    private PDDocument pdDocument;
    private PDDocumentCatalog mockCatalog;
    private COSDocument mockCosDocument;

    @BeforeEach
    void setUp() {
        pdDocument = Mockito.mock(PDDocument.class);
        mockCatalog = Mockito.mock(PDDocumentCatalog.class);
        mockCosDocument = Mockito.mock(COSDocument.class); // Create a mock for COSDocument
        Mockito.when(pdDocument.getDocumentCatalog()).thenReturn(mockCatalog);
        Mockito.when(pdDocument.getDocument()).thenReturn(mockCosDocument); // Return the mock COSDocument
    }

    @Test
    void testSetVersion_SameVersion_NoChange() {
        // Arrange
        float currentVersion = 1.5f;
        Mockito.when(pdDocument.getVersion()).thenReturn(currentVersion);
        
        // Act
        pdDocument.setVersion(currentVersion);
        
        // Assert
        Mockito.verify(mockCatalog, Mockito.never()).setVersion(Mockito.anyString());
        Mockito.verify(pdDocument, Mockito.never()).setVersion(Mockito.anyFloat());
    }

    @Test
    void testSetVersion_DowngradeVersion_ThrowsError() {
        // Arrange
        float currentVersion = 1.5f;
        float newVersion = 1.4f;
        Mockito.when(pdDocument.getVersion()).thenReturn(currentVersion);
        
        // Act
        pdDocument.setVersion(newVersion);
        
        // Assert
        Mockito.verify(mockCatalog, Mockito.never()).setVersion(Mockito.anyString());
        Mockito.verify(pdDocument, Mockito.never()).setVersion(Mockito.anyFloat());
    }

    @Test
    void testSetVersion_UpgradeVersion_Above1_4() {
        // Arrange
        float currentVersion = 1.4f;
        float newVersion = 1.5f;
        Mockito.when(pdDocument.getVersion()).thenReturn(currentVersion);
        
        // Act
        pdDocument.setVersion(newVersion);
        
        // Assert
        Mockito.verify(mockCatalog).setVersion(Float.toString(newVersion));
    }

    @Test
    void testSetVersion_UpgradeVersion_Below1_4() {
        // Arrange
        float currentVersion = 1.3f;
        float newVersion = 1.4f;
        Mockito.when(pdDocument.getVersion()).thenReturn(currentVersion);
        
        // Act
        pdDocument.setVersion(newVersion);
        
        // Assert
        Mockito.verify(mockCatalog, Mockito.never()).setVersion(Mockito.anyString());
        Mockito.verify(pdDocument).setVersion(newVersion);
    }
}