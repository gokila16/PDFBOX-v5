package org.apache.pdfbox.pdmodel.common;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDMetadata;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDStream_getMetadata_Test {

    private PDStream pdStream;
    private COSStream mockCOSStream;
    private PDDocument mockDocument;

    @BeforeEach
    void setUp() {
        // Create a mock PDDocument to pass to the PDStream constructor
        mockDocument = mock(PDDocument.class);
        pdStream = new PDStream(mockDocument); // Use the constructor that takes PDDocument
        mockCOSStream = mock(COSStream.class);
    }

    @Test
    void testGetMetadata_ReturnsPDMetadata_WhenMetadataIsCOSStream() {
        // Arrange
        when(pdStream.getCOSObject().getDictionaryObject(COSName.METADATA)).thenReturn(mockCOSStream);
        when(mockCOSStream.getCOSObject()).thenReturn(mockCOSStream); // Mocking COSStream behavior

        // Act
        PDMetadata metadata = pdStream.getMetadata();

        // Assert
        assertNotNull(metadata, "Expected PDMetadata to be returned when metadata is a COSStream.");
    }

    @Test
    void testGetMetadata_ReturnsNull_WhenMetadataIsCOSNull() {
        // Arrange
        when(pdStream.getCOSObject().getDictionaryObject(COSName.METADATA)).thenReturn(COSNull.INSTANCE);

        // Act
        PDMetadata metadata = pdStream.getMetadata();

        // Assert
        assertNull(metadata, "Expected null to be returned when metadata is COSNull.");
    }

    @Test
    void testGetMetadata_ThrowsIllegalStateException_WhenMetadataIsUnexpectedType() {
        // Arrange
        COSBase unexpectedType = mock(COSBase.class);
        when(pdStream.getCOSObject().getDictionaryObject(COSName.METADATA)).thenReturn(unexpectedType);

        // Act & Assert
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            pdStream.getMetadata();
        });
        assertEquals("Expected a COSStream but was a " + unexpectedType.getClass().getSimpleName(), exception.getMessage());
    }
}